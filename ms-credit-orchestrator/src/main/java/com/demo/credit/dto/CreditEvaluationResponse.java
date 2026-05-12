package com.demo.credit.dto;
import java.math.BigDecimal; import java.time.LocalDateTime;
public class CreditEvaluationResponse {
 public Long id; public String cedula; public BigDecimal monto; public Integer plazoAnios; public BigDecimal salario; public Integer score; public BigDecimal deudaMensual; public BigDecimal cuotaMensual; public Boolean aprobado; public String motivo; public LocalDateTime createdAt;
 public CreditEvaluationResponse() {}
 public CreditEvaluationResponse(Long id,String cedula,BigDecimal monto,Integer plazoAnios,BigDecimal salario,Integer score,BigDecimal deudaMensual,BigDecimal cuotaMensual,Boolean aprobado,String motivo,LocalDateTime createdAt){this.id=id;this.cedula=cedula;this.monto=monto;this.plazoAnios=plazoAnios;this.salario=salario;this.score=score;this.deudaMensual=deudaMensual;this.cuotaMensual=cuotaMensual;this.aprobado=aprobado;this.motivo=motivo;this.createdAt=createdAt;}
}
