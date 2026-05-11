package com.bank.app.people;

	public  class Kisi {
		 private String ad;
		 private String soyad;
		 private String email;
		 private String telefonNumarasi;
		
		
		public Kisi (String ad, String soyad, String email,String telefonNumarasi) {
			this.ad=ad;
			this.soyad=soyad;
			this.email=email;
			this.telefonNumarasi=telefonNumarasi;
		}
		
		
		public Kisi() {
			
		}
		
		// getter -setter metotları
		public  String getAd() {
			return ad;
		}
		public String getSoyad() {
			return soyad;
		}
		public String getEmail() {
			return email;
		}
		public String  getTelefonNumarasi() {
			return telefonNumarasi;
		}
		public void setAd(String ad) {
			this.ad=ad;;
		}
		public void setSoyad(String soyad) {
			this.soyad=soyad;
		}
		public void setEmail(String email) {
			this.email=email;
		}
		public void setTelefonNumarasi(String  telefonNumarasi) {
			this.telefonNumarasi=telefonNumarasi;
		}
		
		@Override
		public String toString() {
			return "Ad:" + ad + "\nSoyad:" +soyad + "\nEmail:" + email +"\nTelefon Numarası:" +telefonNumarasi;
		
		}

}
	
	
	
	