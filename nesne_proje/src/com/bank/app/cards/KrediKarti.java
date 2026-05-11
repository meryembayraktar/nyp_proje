package com.bank.app.cards;


 public class KrediKarti{
	private String kartNumarasi;
	private double limit;
	private double guncelBorc;
	private double kullanilabilirLimit;
	
	
	
	public KrediKarti(double limit, double guncelBorc) {
		this.kartNumarasi=String.valueOf((int)(Math.random()*50000));//random kart numarasi belirleniyor
		this.limit=limit;
		this.guncelBorc=guncelBorc;
		this.kullanilabilirLimit=limit-guncelBorc;
		
	}
	//getter setter metotları
	 public double getGuncelBorc() {
		 return guncelBorc;
	 }
	 public void setGuncelBorc( double guncelBorc) {
		 this.guncelBorc=guncelBorc;
		 this.kullanilabilirLimit=limit-guncelBorc;// limitten guncel borc düşülüp kullanılabilir limit hesaplanıyor
	 }
	 public String getKartNumarasi() {
	     return kartNumarasi;
	 }
	 public double getLimit() {
	     return limit;
	 }
	 public void setLimit(double limit) {
	        this.limit = limit;
	 }
	 public void setKullanilabilirLimit(double kullanilabilirLimit) {
	        this.kullanilabilirLimit = kullanilabilirLimit;
	 }
	 public double getKullanilabilirLimit() {
		 return kullanilabilirLimit;
	 }

	public String toString(){
		return "\nKart Numarasi:" + kartNumarasi + "\nLimit:" +limit + "\nGuncel Borc:" +guncelBorc+ "\nKullanılabilir Limit:" + kullanilabilirLimit;
		
	}
	
}