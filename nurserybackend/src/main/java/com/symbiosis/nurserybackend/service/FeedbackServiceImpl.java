package com.symbiosis.nurserybackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.symbiosis.nurserybackend.exception.ResourceNotFoundException;
import com.symbiosis.nurserybackend.model.Feedback;
import com.symbiosis.nurserybackend.model.Orderdetails;
import com.symbiosis.nurserybackend.repository.FeedbackRepository;
@Service
public class FeedbackServiceImpl implements FeedbackService {
	@Autowired
    @Qualifier("feedbackRepo")
    private FeedbackRepository feedbackRepo;
	@Override
    public Feedback insert(Feedback r) {
        // TODO Auto-generated method stub
        return feedbackRepo.save(r);
    }
    @Override
    public void delete(int id) {
    	Feedback r=feedbackRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Feedback not found with id "+id));
    	feedbackRepo.deleteById(id);
    }
    @Override
    public Feedback search(int id) {
    	Feedback r=feedbackRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Feedback not found with id "+id));
        return r;
    }
    @Override
    public Feedback update(int id, Feedback r) {
    	Feedback rold=feedbackRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Feedback not found with id "+id));
       
       rold.setName(r.getName());
       rold.setEmailid(r.getEmailid());
       rold.setRating(r.getRating());
       rold.setMsg(r.getMsg());
       return feedbackRepo.save(rold);
    }
    @Override
    public List<Feedback> getAll() {
       return feedbackRepo.findAll();
}
    @Override
	public List<Feedback>  findAllByEmailid(String emailid) {
		// TODO Auto-generated method stub
		return feedbackRepo.findAllByEmailid(emailid);
	}
	
	
	}


