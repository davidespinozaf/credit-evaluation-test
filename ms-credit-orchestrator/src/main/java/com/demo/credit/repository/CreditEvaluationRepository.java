package com.demo.credit.repository;
import com.demo.credit.entity.CreditEvaluation; import io.quarkus.hibernate.orm.panache.PanacheRepository; import jakarta.enterprise.context.ApplicationScoped;
@ApplicationScoped public class CreditEvaluationRepository implements PanacheRepository<CreditEvaluation> {}
