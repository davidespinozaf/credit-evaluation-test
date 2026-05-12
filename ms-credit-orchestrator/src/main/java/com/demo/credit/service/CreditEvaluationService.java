package com.demo.credit.service;
import com.demo.credit.client.RiskClient; import com.demo.credit.dto.*; import com.demo.credit.entity.CreditEvaluation; import com.demo.credit.repository.CreditEvaluationRepository;
import jakarta.enterprise.context.ApplicationScoped; import jakarta.inject.Inject; import jakarta.transaction.Transactional; import jakarta.ws.rs.*; import org.eclipse.microprofile.rest.client.inject.RestClient;
import java.math.*; import java.time.LocalDateTime; import java.util.List;
@ApplicationScoped
public class CreditEvaluationService {
 private static final BigDecimal LIMIT=new BigDecimal("0.40");
 @Inject CreditEvaluationRepository repository; @Inject CedulaValidator cedulaValidator; @Inject @RestClient RiskClient riskClient;
 @Transactional public CreditEvaluationResponse evaluate(CreditEvaluationRequest r){
  validate(r); ScoreResponse score=riskClient.getScore(r.cedula); List<DebtResponse> debts=riskClient.getDebts(r.cedula);
  BigDecimal totalDebt=debts.stream().map(d->d.monthlyPayment==null?BigDecimal.ZERO:d.monthlyPayment).reduce(BigDecimal.ZERO,BigDecimal::add).setScale(2,RoundingMode.HALF_UP);
  BigDecimal installment=r.monto.divide(BigDecimal.valueOf(r.plazoAnios*12L),2,RoundingMode.HALF_UP);
  BigDecimal capacity=r.salario.multiply(LIMIT).setScale(2,RoundingMode.HALF_UP);
  boolean approved=score.score!=null && score.score>70 && totalDebt.add(installment).compareTo(capacity)<0;
  CreditEvaluation e=new CreditEvaluation(); e.cedula=r.cedula; e.monto=r.monto.setScale(2,RoundingMode.HALF_UP); e.plazoAnios=r.plazoAnios; e.salario=r.salario.setScale(2,RoundingMode.HALF_UP); e.score=score.score; e.deudaMensual=totalDebt; e.cuotaMensual=installment; e.aprobado=approved; e.motivo=approved?"Crédito aprobado":reason(score.score,totalDebt,installment,capacity); e.createdAt=LocalDateTime.now(); repository.persist(e); return toResponse(e);
 }
 public List<CreditEvaluationResponse> findAll(){ return repository.list("ORDER BY createdAt DESC").stream().map(this::toResponse).toList(); }
 public CreditEvaluationResponse findById(Long id){ CreditEvaluation e=repository.findById(id); if(e==null) throw new NotFoundException("Evaluación no encontrada"); return toResponse(e); }
 private void validate(CreditEvaluationRequest r){ if(r==null) throw new BadRequestException("Request requerido"); if(!cedulaValidator.isValid(r.cedula)) throw new BadRequestException("La cédula no es válida según módulo 10"); if(r.monto==null||r.monto.compareTo(BigDecimal.ZERO)<=0) throw new BadRequestException("El monto debe ser mayor a cero"); if(r.plazoAnios==null||r.plazoAnios<=0) throw new BadRequestException("El plazo debe ser mayor a cero"); if(r.salario==null||r.salario.compareTo(BigDecimal.ZERO)<=0) throw new BadRequestException("El salario debe ser mayor a cero"); }
 private String reason(Integer score,BigDecimal debt,BigDecimal cuota,BigDecimal capacity){ if(score==null||score<=70) return "Crédito rechazado: score menor o igual a 70"; if(debt.add(cuota).compareTo(capacity)>=0) return "Crédito rechazado: deuda mensual más cuota supera el 40% del salario"; return "Crédito rechazado"; }
 private CreditEvaluationResponse toResponse(CreditEvaluation e){ return new CreditEvaluationResponse(e.id,e.cedula,e.monto,e.plazoAnios,e.salario,e.score,e.deudaMensual,e.cuotaMensual,e.aprobado,e.motivo,e.createdAt); }
}
