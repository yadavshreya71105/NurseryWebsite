package com.symbiosis.nurserybackend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Register {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Name can not be blank")
    @Pattern(regexp = "^[a-zA-Z\s]+$", message = "Name can contain only alphabets")
    private String name;
    @NotBlank(message = "Address can not be blank")
    @Pattern(regexp = "^[a-zA-Z\s]+$", message = "Address can contain only alphabets")
    private String address;
    @NotBlank(message = "City can not be blank")
    private String city;
    @NotBlank(message = "Gender can not be blank")
    private String gender;
    @NotBlank(message = "Mobile No can not be blank")
    @Pattern(regexp = "^[6-9][0-9]{9}+$", message = "Invalid Mobile number")
    private String mobile;
    @Email(message ="Invalid Emailid")
    @NotBlank(message = "Email Id can not be blank")
    private String emailid;
    @NotBlank(message = "Password can not be blank")
    @Pattern(regexp = "^[a-zA-Z0-9_@#$%!]{8,15}$", message = "Enter strong password")
    private String password;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		 this.city= city;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
    
	
  }
