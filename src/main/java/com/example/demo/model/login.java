package com.example.demo.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

@Entity
public class login {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@Email
private String email;
@Size(min = 4,max=15)
private String password;
private Boolean items;
@OneToOne(cascade = CascadeType.ALL)
@JoinColumn(name = "address_id")
private address address;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public Boolean getItems() {
	return items;
}
public void setItems(Boolean items) {
	this.items = items;
}
public address getAddress() {
	return address;
}
public void setAddress(address address) {
	this.address = address;
}
public login(Long id, @Email String email, @Size(min = 4, max = 15) String password, Boolean items,
		com.example.demo.model.address address) {
	super();
	this.id = id;
	this.email = email;
	this.password = password;
	this.items = items;
	this.address = address;
}
public login() {
	super();
	// TODO Auto-generated constructor stub
}


}