package com.symbiosis.nurserybackend.service;

import java.util.List;

import com.symbiosis.nurserybackend.model.Adminlogin;
import com.symbiosis.nurserybackend.model.Register;

public interface AdminloginService {
	Adminlogin insert(Adminlogin r);
	void delete(int id);
	Adminlogin search(int id);
	Adminlogin update(int id,Adminlogin r);
	List<Adminlogin> getAll();
	List<Adminlogin> Login(String emailid,String password);
	
}
