package com.symbiosis.nurserybackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.symbiosis.nurserybackend.exception.ResourceNotFoundException;
import com.symbiosis.nurserybackend.model.Cart;
import com.symbiosis.nurserybackend.repository.CartRepository;
@Service
public class CartServiceImpl implements CartService {
	@Autowired
    @Qualifier("cartRepo")
    private CartRepository cartRepo;
    @Override
    public Cart insert(Cart r) {
        // TODO Auto-generated method stub
        return cartRepo.save(r);
    }
    @Override
    public void delete(int id) {
    	Cart r=cartRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Cart not found with id "+id));
    	cartRepo.deleteById(id);
    }
    @Override
    public Cart search(int id) {
    	Cart r=cartRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Cart not found with id "+id));
        return r;
    }
    @Override
    public Cart update(int id, Cart r) {
    	Cart rold=cartRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Cart not found with id "+id));
      
       rold.setEmailid(r.getEmailid());
       rold.setPname(r.getPname());
       rold.setCategory(r.getCategory());
       rold.setPrice(r.getPrice());
       rold.setQuantity(r.getQuantity());
       rold.setAmount(r.getAmount());
       return cartRepo.save(rold);
    }
    @Override
    public List<Cart> getAll() {
       return cartRepo.findAll();
     }
	@Override
	public List<Cart>  findAllByEmailid(String emailid) {
		// TODO Auto-generated method stub
		return cartRepo.findAllByEmailid(emailid);
	}
	

}
