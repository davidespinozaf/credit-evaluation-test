package com.demo.risk.dto;
import java.math.BigDecimal;
public record DebtResponse(String institution, BigDecimal monthlyPayment) {}
