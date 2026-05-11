package com.bank.app.main;
import com.bank.app.people.Musteri;
import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;
import com.bank.app.service.BankaService;


public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankaService servis=new BankaService();// BankaServices sınıfından servis nesnesi oluşturuluyor.
		
		// sistemin aktif oldugu bilgisini veriyor
		servis.sistemAktif();
		
		
		
		// musteri olusturma
		Musteri musteri1=new Musteri("Meryem","Bayraktar","@gmail.com","05401234567");
		
		// ekrana yazdırma
		servis.musteriBilgiGoster(musteri1);
		
		//(hesap ekleme)
		System.out.println("\nVadesiz hesap ekelniyor...");
		musteri1.hesapEkle("VadesizHesap");
		//hesap arraylist icine alınıyor
		BankaHesabi hesap1 =musteri1.getHesaplar().get(0);//arrayList 'den hesap alındı
		servis.hesapBilgiGoster(hesap1);//Hesap bigileri gosteriliyor
		
		
		
		System.out.println("\nyatırım hesabı ekleniyor...");
		musteri1.hesapEkle("YatirimHesabi");
		//hesap arraylist icine alınıyor
		BankaHesabi hesap2=musteri1.getHesaplar().get(1);
		servis.hesapBilgiGoster(hesap2);
		
		
		//para yatırma- cekme (yatırım hesabi icin)
		//para yatırma
		System.out.println("\nyatırım hesabna para ekleniyor...");
		YatirimHesabi yatirimhesabi=(YatirimHesabi)hesap2; // casting yapıldı
		yatirimhesabi.paraEkleme(hesap2,5000);// yatırım hesabına para yatırma
		servis.hesapBilgiGoster(hesap2);// hesap bilgilerini gosterme
		
		//para cekme
		System.out.println("\nyatırım hesabından para cekiliyor...");
		yatirimhesabi.paraCekme(hesap2,2000);// yatırım hesabından para cekildi
		servis.hesapBilgiGoster(hesap2);// guncel hesap bilgisi
		
		
		System.out.println("\nvadesiz hesaba para yatırılıyor...");
		hesap1.setBakiye(6000);// vadesiz hesaba para yatırma
		servis.hesapBilgiGoster(hesap1);
		
		//para transferi
		System.out.println("\n\nvadesiz hesaptan yatırım hesabına para trensferi yapılıyor...");
		VadesizHesap vadesizhesap=(VadesizHesap)hesap1;// casting yapıldı
		
		vadesizhesap.paraTransferi(hesap2, hesap1, 1000); // vadesizden yatırıma para transferi
		
		System.out.println("\ntransferden sonra guncel hesap bilgileri;");
		servis.hesapBilgiGoster(hesap1);
		servis.hesapBilgiGoster(hesap2);
		
		
		//kredi kartı ekleme
		System.out.println("\n\nkredi kartı ekleniyor...");
		musteri1.krediKartıEkle(10000);// musteriye kredi kartı tanımlanmasi
		KrediKarti kart1=musteri1.getKrediKartlari().get(0);// arraylist den kredi kartı alındı
		kart1.setGuncelBorc(2500);//kredi kartına  ornek borc tanımladık
		System.out.println("\nkartın ilk bilgileri;");
		servis.krediKartiBilgiGoster(kart1);//kredi karti bilgileri gosteriliyor
		
		//kredi karti bırcu odeme
		System.out.println("\nkredi borcu odeniyor...");
		vadesizhesap.krediKartiBorcOdeme(kart1, 1250);// vadesiz hesaptan borc odendi
		System.out.println("\nkartın guncel bilgileri;");
		servis.krediKartiBilgiGoster(kart1);// guncel kredi karti borcu gosterme
		
		
		
		//hesap silme
		System.out.println("\nhesap siliniyor...");
		musteri1.hesapSil(hesap1);  // hesapta para oldugu icin silinemez
		System.out.println("hesabın bakiyesi sıfırlanıyor...");
		hesap1.setBakiye(0);// hesapın baiyesini sıfırladık
		servis.hesapBilgiGoster(hesap1);
		musteri1.hesapSil(hesap1);
		
		
		//kredi karti silme
		System.out.println("\n\nkredi kartı siliniyor...");
		musteri1.krediKartiSil(kart1);// borc olduğu icin kart silinemiyor
		System.out.println("kartın borcu sıfırlanoyor...");
		kart1.setGuncelBorc(0);// borcu sıfırladık
		servis.krediKartiBilgiGoster(kart1);
		musteri1.krediKartiSil(kart1);// borc artık sıfır oldugu icin silinebilir
		
		System.out.println("\n\nBANKA PROGRAMI TAMAMLANDI ");
		
		
		
	}

}
