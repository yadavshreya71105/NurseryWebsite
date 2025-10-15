package com.symbiosis.nurserybackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.symbiosis.nurserybackend.exception.ResourceNotFoundException;
import com.symbiosis.nurserybackend.model.Orderdetails;
import com.symbiosis.nurserybackend.repository.OrderdetailsRepository;
@Service
public class OrderdetailsServiceImpl implements OrderdetailsService{
	@Autowired
	@Qualifier("ordetailsRepo")
    private OrderdetailsRepository ordetailsRepo;
	
	@Override
	public Orderdetails insert(Orderdetails r) {
		// TODO Auto-generated method stub
		return ordetailsRepo.save(r);
	}

	@Override
    public void delete(int id) {
    	Orderdetails r=ordetailsRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Orderdetails not found with id "+id));
    	ordetailsRepo.deleteById(id);
    }
    @Override
    public Orderdetails search(int id) {
    	Orderdetails r=ordetailsRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Orderdetails not found with id "+id));
        return r;
    }
    @Override
    public Orderdetails update(int id, Orderdetails r) {
        Orderdetails rold = ordetailsRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Orderdetails not found with id " + id));

        rold.setEmailid(r.getEmailid());
        rold.setOrderdate(r.getOrderdate());
        rold.setOrdertime(r.getOrdertime());
        rold.setPname(r.getPname());
        rold.setPrice(r.getPrice());
        rold.setQuantity(r.getQuantity());
        rold.setAmount(r.getAmount());
        rold.setOrderstatus(r.getOrderstatus());

        return ordetailsRepo.save(rold);
    }
    @Override
    public List<Orderdetails> getAll() {
       return ordetailsRepo.findAll();
}

	@Override
	public List<Orderdetails> findAllByEmailid(String emailid) {
		// TODO Auto-generated method stub
		return ordetailsRepo.findAllByEmailid(emailid);
	}


}


