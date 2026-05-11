package com.bank.app.accounts;
import com.bank.app.cards.KrediKarti;// farklı pakketteki KrediKartı sınıfını kullanabilmek için impot edildi

public class VadesizHesap extends BankaHesabi{
private String hesapTuru;
private double bakiye;
	
	public VadesizHesap(double bakiye) {
		super(bakiye);// üstteki sınıfın constructoru çağırılıyor
		this.hesapTuru="vadesiz hesap";
	}
	
	public String getHesapTuru() {
		return hesapTuru;
	}
	public void setHesapTuru(String hesapTuru) {
		this.hesapTuru=hesapTuru;
	}
	
	
	public void paraTransferi(BankaHesabi aliciHesap, BankaHesabi gonderenHesap, double miktar) {
		System.out.println("\nalıcı hesap:"+aliciHesap);
		System.out.println("\ngonderen hesap:"+gonderenHesap);
		System.out.println("\ngonderilen miktar:" +miktar);
		if(gonderenHesap.getBakiye()>=miktar) {// gönderen hesabın bakiyesi kontrol ediliyor
			double yeniGonderenHesapBakiye=gonderenHesap.getBakiye()-miktar;// bakiye güncelleniyor
			gonderenHesap.setBakiye(yeniGonderenHesapBakiye);
		
			double yeniAliciHesapBakiye=aliciHesap.getBakiye() + miktar;// alıcı hesabın bakiyesi güncelleniyor
			aliciHesap.setBakiye(yeniAliciHesapBakiye);
			System.out.println("\npara aktarıldı...");
	
	}else
		System.out.println("yetersiz bakiye");
}
	
	
	public void krediKartiBorcOdeme(KrediKarti kart,double miktar) {
		System.out.println("kredi karti:"+kart);
		System.out.println("odenen borc miktari:" +miktar);
		
		if(getBakiye()>=miktar) {//bakiye kontrolü
			setBakiye(getBakiye()-miktar);
			kart.setGuncelBorc(kart.getGuncelBorc()-miktar);//borc bakkiyeden düşülüyor
			System.out.println("\nkredi borcu odendi");
		}
		
		
	}
	
	public String toString() {
		return hesapTuru +"\n"+super.toString();
	}
	

}
