package com.zidioconnection.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmailRequestDTO {
 private String to;
 private String subjects;
 private String body;
public String getTo() {
	return to;
}
public void setTo(String to) {
	this.to = to;
}
public String getSubjects() {
	return subjects;
}
public void setSubjects(String subjects) {
	this.subjects = subjects;
}
public String getBody() {
	return body;
}
public void setBody(String body) {
	this.body = body;
}
 
 
 
 
 
}
