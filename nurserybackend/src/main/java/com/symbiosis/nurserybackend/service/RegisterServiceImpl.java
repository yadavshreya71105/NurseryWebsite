package com.symbiosis.nurserybackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.symbiosis.nurserybackend.exception.ResourceNotFoundException;
import com.symbiosis.nurserybackend.model.Register;
import com.symbiosis.nurserybackend.repository.RegisterRepository;
@Service
public class RegisterServiceImpl implements RegisterService {
	
	@Autowired
    @Qualifier("regRepo")
    private RegisterRepository regRepo;
    @Override
    public Register insert(Register r) {
        // TODO Auto-generated method stub
        return regRepo.save(r);
    }
    @Override
    public void delete(int id) {
    	Register r=regRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Register not found with id "+id));
    	regRepo.deleteById(id);
    }
    @Override
    public Register search(int id) {
    	Register r=regRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Register not found with id "+id));
        return r;
    }
    
    @Override
    public Register update(int id, Register r) {
        Register rold = regRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Register not found with id " + id));

       rold.setName(r.getName());
       rold.setAddress(r.getAddress());
       rold.setCity(r.getCity());
       rold.setGender(r.getGender());
       rold.setMobile(r.getMobile());
       rold.setEmailid(r.getEmailid());
       rold.setPassword(r.getPassword());
       return regRepo.save(rold);
    }
    @Override
    public List<Register> getAll() {
       return regRepo.findAll();
}
	@Override
	public List<Register> Login(String emailid, String password) {
		// TODO Auto-generated method stub
		return regRepo.findAllByEmailidAndPassword(emailid, password);
	}
	@Override
	public Register searchbyemail(String emailid) {
		// TODO Auto-generated method stub
		return regRepo.findByEmailid(emailid);
	}
}
