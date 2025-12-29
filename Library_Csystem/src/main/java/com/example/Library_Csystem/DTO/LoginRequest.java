package com.example.Library_Csystem.DTO;




public class LoginRequest {

	
	 private String emailOrPhone;
	    private String password;
		public String getEmailOrPhone() {
			return emailOrPhone;
		}
		
		public String getIdentifier1() {
		    return emailOrPhone;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public void setEmailOrPhone(String emailOrPhone) {
			this.emailOrPhone = emailOrPhone;
		}

		public String getIdentifier() {
			// TODO Auto-generated method stub
			return null;
		}

		public LoginRequest() {
			super();
			// TODO Auto-generated constructor stub
		}
		
		
		
		
}
