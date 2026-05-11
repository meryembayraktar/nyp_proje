package com.bank.app.people;
import java.util.ArrayList;
import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;

public class Musteri extends Kisi{
	
	 private  String musteriNumarasi;
	 //ArrayList olusturup nesneleri tutuyoruz
	 private ArrayList<BankaHesabi>Hesaplar=new ArrayList<>();
	 private ArrayList<KrediKarti>KrediKartlari= new ArrayList<>();
	 
	 // parametreli contstuctor 
	 public Musteri(String ad, String soyad, String email, String telefonNumarasi){
		super(ad, soyad , email , telefonNumarasi);
		this.musteriNumarasi= String.valueOf((int)(Math.random() * 20000));
	}
		 	
		
	 public void hesapEkle(String hesapTuru) {
		  if(hesapTuru.equals("VadesizHesap")) {// equals ile hesap türü karşılaştırması
			  BankaHesabi hesap=new VadesizHesap(0.0);//hesap nesnesi oluşturuyıruz(actual class vadesizHesap,declared class BankaHesabi)
			  Hesaplar.add(hesap);//olusturduğumuz hesabı listeye ekliyoruz
			  System.out.println("\nEklenen hesap:" +hesapTuru);
		  }
		  
		  else if(hesapTuru.equals("YatirimHesabi")) {
			  BankaHesabi hesap= new YatirimHesabi(0.0);
			  Hesaplar.add(hesap);	 
			  System.out.println("\nEklenen hesap:" +hesapTuru);	  
		  }
		  else {
			  System.out.println("gecersiz hesap");
		  }
		  
	 }
	 
	 
	 public void krediKartıEkle(double limit) {
		 	KrediKarti kart= new KrediKarti(limit,0.0);// kart nesnesi oluşturuyoruz
		 	KrediKartlari.add(kart);// oluşturduğumuz kartı KrediKartlari listesine atıyoruz
			System.out.println("\nkredi kartı eklendi ");
		 } 
	 
	 
	 public void hesapSil(BankaHesabi hesap) {
		 
		 if(hesap.getBakiye()>0) {// bakiye konrolü( 0'dan büyükse hesap silinemez) 
				 System.out.println("HESABI SİLEMEZSİNİZ. Lütfen once bakiyeyi başka hesaba aktarınız. Bakiyeniz:" + hesap.getBakiye()); 
		}
		 else if  (hesap.getBakiye()==0) {
			 if(Hesaplar.remove(hesap)) {//listede hesabı bulup siliyoruz
				 System.out.println("hesap başarıyla silindi");
			 }else
			 System.out.println("hesap bulunamadi!");
	    }  
	}
		  
		  public ArrayList<BankaHesabi> getHesaplar(){return Hesaplar;}
		  public ArrayList<KrediKarti> getKrediKartlari(){return KrediKartlari;}
	 
	 
	 public void krediKartiSil(KrediKarti kart) {
		 if(kart.getGuncelBorc()>0) {//borc kontrolü(borc varsa kredi kartı silinemez)
			 System.out.println("KARTI SİLEMEZSİNİZ. Lütfen once borcunuzu odeyin. Güncel borcunuz:" +kart.getGuncelBorc());
		 }else if(kart.getGuncelBorc()==0) {
			 if(KrediKartlari.remove(kart)) {//listeden kartı bulup siliyoruz
				 System.out.println("kart başarıyla silindi");
			 }else
				 System.out.println("kart bulunamadi");
		 }
		  
	 }
	 
	 //getter ve toString metotları
	 public String getMusteriNumarasi() {
		 return musteriNumarasi;
	 }
	 
	 @Override
	 public String toString() {
		 return  super.toString()+"\nmuşteri numarasi:" + musteriNumarasi;
	}
}


