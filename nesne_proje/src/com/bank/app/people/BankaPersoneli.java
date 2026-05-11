package com.bank.app.people;
import java.util.ArrayList;

public class BankaPersoneli extends Kisi {
	private int personelID;
	 private ArrayList<Musteri>musteriler=new ArrayList<>();
	 
	 //parametreli constuctor
	public  BankaPersoneli(String ad, String soyad, String email,String  telefonNumarasi){
		 super(ad,soyad,email,telefonNumarasi);	 	
		 //random personelID belirleniyor
		 this.personelID=(int)(Math.random()*30000);
	 }
	
	
	public void mussteriEkle(Musteri musteri) {
		musteriler.add(musteri);//ekelnen müşteriler listeye atılıyor
		System.out.println("musteri personele ekelndi");
	}
	
	public int getPersonelID() {
		return personelID;
	}
	public ArrayList<Musteri>getMusteriler(){return musteriler;}  
	
	public String toString() {
		return "persınel ID:" +personelID;
	}
}


