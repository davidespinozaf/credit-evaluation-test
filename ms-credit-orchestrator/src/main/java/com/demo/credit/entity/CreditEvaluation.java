package com.demo.credit.entity;
import io.quarkus.hibernate.orm.panache.PanacheEntity; import jakarta.persistence.*; import java.math.BigDecimal; import java.time.LocalDateTime;
@Entity @Table(name="credit_evaluations")
public class CreditEvaluation extends PanacheEntity {
 @Column(nullable=false,length=10) public String cedula;
 @Column(nullable=false,precision=18,scale=2) public BigDecimal monto;
 @Column(nullable=false) public Integer plazoAnios;
 @Column(nullable=false,precision=18,scale=2) public BigDecimal salario;
 @Column(nullable=false) public Integer score;
 @Column(nullable=false,precision=18,scale=2) public BigDecimal deudaMensual;
 @Column(nullable=false,precision=18,scale=2) public BigDecimal cuotaMensual;
 @Column(nullable=false) public Boolean aprobado;
 @Column(nullable=false,length=250) public String motivo;
 @Column(nullable=false) public LocalDateTime createdAt;
}
