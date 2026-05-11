package com.bank.app.service;

import com.bank.app.accounts.BankaHesabi;
import com.bank.app.people.Kisi;
import com.bank.app.people.Musteri;
import com.bank.app.cards.KrediKarti;



public class BankaService {
	public void musteriBilgiGoster(Musteri musteri) {
		//musteri bilgilerini gosteriyor
		System.out.println("\nMUSTERİ BİLGİLERİ");
		System.out.println(musteri);
	}
	
	public void hesapBilgiGoster(BankaHesabi hesap) {
		//hesap biligleri gosteriliyor
		System.out.println("HESAP BİLGİLERİ");
		System.out.println(hesap);
		
	}
	
	public void krediKartiBilgiGoster(KrediKarti kart) {
		// kredi karti bilgileri gosteriliyor
		System.out.println("KREDİ KART BİLGİLERİ");
		System.out.println(kart);
	}
	// banka sistemi calısıyor bilgisini ekrana yazdırıyor
	public void sistemAktif() {
		System.out.println("Banka sistemi calsıyor...");
		
	}
	
}
