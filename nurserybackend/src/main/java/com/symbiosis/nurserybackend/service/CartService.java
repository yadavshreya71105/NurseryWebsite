package com.symbiosis.nurserybackend.service;

import java.util.List;

import com.symbiosis.nurserybackend.model.Cart;

public interface CartService {
	Cart insert(Cart r);
	void delete(int id);
	Cart search(int id);
	Cart update(int id,Cart r);
	List<Cart> getAll();
	List<Cart>  findAllByEmailid(String emailid);
}
