package com.symbiosis.nurserybackend.service;

import java.util.List;

import com.symbiosis.nurserybackend.model.Orderdetails;

public interface OrderdetailsService {
	Orderdetails insert(Orderdetails r);
	void delete(int id);
	Orderdetails search(int id);
	Orderdetails update(int id,Orderdetails r);
	List<Orderdetails> getAll();
	List<Orderdetails> findAllByEmailid(String emailid);

}
