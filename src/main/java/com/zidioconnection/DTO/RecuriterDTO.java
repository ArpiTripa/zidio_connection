package com.zidioconnection.DTO;

public class RecuriterDTO {
  public String email;
  public String companyName;
  public String contactNumber;
  public String website;
  
  //constructor
  
  public RecuriterDTO() {
	  
  };
  public RecuriterDTO(String email,String companyName,String contactNumber, String websit) {
	  this.email=email;
	  this.companyName=companyName;
	  this.contactNumber=contactNumber;
	  this.website=website;
  };
  
  }
