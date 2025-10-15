package com.symbiosis.nurserybackend.service;

import java.util.List;

import com.symbiosis.nurserybackend.model.Feedback;
import com.symbiosis.nurserybackend.model.Orderdetails;

public interface FeedbackService {
	Feedback insert(Feedback r);
	void delete(int id);
	Feedback search(int id);
	Feedback update(int id,Feedback r);
	List<Feedback> getAll();
	List<Feedback>  findAllByEmailid(String emailid);
	

}
