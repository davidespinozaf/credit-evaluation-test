package com.demo.credit.service;
import jakarta.enterprise.context.ApplicationScoped;
@ApplicationScoped
public class CedulaValidator {
 public boolean isValid(String cedula){
  if(cedula==null||!cedula.matches("\\d{10}")) return false;
  int province=Integer.parseInt(cedula.substring(0,2)); if(province<1||province>24) return false;
  int third=Character.getNumericValue(cedula.charAt(2)); if(third>=6) return false;
  int sum=0; for(int i=0;i<9;i++){ int d=Character.getNumericValue(cedula.charAt(i)); if(i%2==0){ d*=2; if(d>9)d-=9;} sum+=d; }
  int verifier=(10-(sum%10))%10; return verifier==Character.getNumericValue(cedula.charAt(9));
 }
}
