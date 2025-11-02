package com.zidioconnection.DTO;

public class loginRequestDTO {
   public String userEmail;
   public String password;
   
   public loginRequestDTO() {}
   
   public loginRequestDTO(String userEmail,String password) {
	   this.userEmail=userEmail;
	   this.password=password;
   }
}
