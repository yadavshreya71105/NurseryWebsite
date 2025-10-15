package com.symbiosis.nurserybackend.service;

import java.util.List;

import com.symbiosis.nurserybackend.model.Product;
import com.symbiosis.nurserybackend.model.Register;

public interface ProductService {
	Product insert(Product p);
	void delete(int id);
	Product search(int id);
	Product update(int id,Product np);
	List<Product> getAll();
	List<Product> findAllByCategory(String category);
	

}
