package com.bank.app.accounts;
import com.bank.app.cards.KrediKarti;

public class BankaHesabi{
	private String iban;
	private double bakiye;
	
	 public BankaHesabi( double bakiye) {
		 this.bakiye=bakiye; 
		 this.iban=String.valueOf((int)(Math.random()*40000));//random iban belirleniyor
		 
	 }
	
	 public double getBakiye() {
		 return bakiye;
	 }
	 public void setBakiye(double bakiye) {
		 
		 this.bakiye=bakiye;
	 }
	
	 public String toString() {
		 return "iban:" + iban + "\nbakiye:" +bakiye;
	}
	
}



















