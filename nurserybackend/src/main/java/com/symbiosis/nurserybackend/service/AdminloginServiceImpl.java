package com.symbiosis.nurserybackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.symbiosis.nurserybackend.exception.ResourceNotFoundException;
import com.symbiosis.nurserybackend.model.Adminlogin;
import com.symbiosis.nurserybackend.model.Register;
import com.symbiosis.nurserybackend.repository.AdminloginRepository;
@Service
public class AdminloginServiceImpl implements AdminloginService {

	@Autowired
    @Qualifier("admlogRepo")
    private AdminloginRepository admlogRepo;
    @Override
    public Adminlogin insert(Adminlogin r) {
        // TODO Auto-generated method stub
        return admlogRepo.save(r);
    }
    @Override
    public void delete(int id) {
    	Adminlogin r=admlogRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Adminlogin not found with id "+id));
    	admlogRepo.deleteById(id);
    }
    @Override
    public Adminlogin search(int id) {
    	Adminlogin r=admlogRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Adminlogin not found with id "+id));
        return r;
    }
    @Override
    public Adminlogin update(int id, Adminlogin r) {
        Adminlogin rold = admlogRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Adminlogin not found with id " + id));
        rold.setEmailid(r.getEmailid());
        rold.setPassword(r.getPassword());

        return admlogRepo.save(rold);
    }
    @Override
    public List<Adminlogin> getAll() {
       return admlogRepo.findAll();
}
	@Override
	public List<Adminlogin> Login(String emailid, String password) {
		// TODO Auto-generated method stub
		return admlogRepo.findAllByEmailidAndPassword(emailid, password);
	}
	
}
