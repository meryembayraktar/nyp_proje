package com.bank.app.accounts;


public class YatirimHesabi extends BankaHesabi {
private String hesapTuru;
	
	public YatirimHesabi(double bakiye) {
		super(bakiye);// üst sınıfın constructoru cağırılıyor
		this.hesapTuru="yatırım hesabı";
	}
	
	public void paraEkleme( BankaHesabi eklenenHesap, double miktar) {
		double yeniBakiye=getBakiye() +miktar;
		setBakiye(yeniBakiye);// bakiye güncelleniyor
		System.out.println(miktar + " miktarında para yatırım hesabına eklendi");
		
		
	}
	
	public void paraCekme( BankaHesabi cekilenHesap, double miktar) {
		if(getBakiye()>=miktar) {// cekilen hesabın bakiyesi kontrol ediliyor
			double yeniBakiye=getBakiye()-miktar;// bakiye güncelleniyor
			setBakiye(yeniBakiye);
			System.out.println(miktar + " miktarında para yatırım hesabından cekildi");
		}
	}
	//getter setter metotları
	public String getHesapTuru() {
		return hesapTuru;
	}
	
	public void setHesapTuru(String hesapTuru) {
		this.hesapTuru=hesapTuru;
	}
	public String toString() {
		return hesapTuru +"\n"+super.toString();
	}

}
