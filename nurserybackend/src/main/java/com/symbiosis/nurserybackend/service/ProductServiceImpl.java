package com.symbiosis.nurserybackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.symbiosis.nurserybackend.exception.ResourceNotFoundException;
import com.symbiosis.nurserybackend.model.Product;
import com.symbiosis.nurserybackend.repository.ProductRepository;
@Service
public class ProductServiceImpl implements ProductService{
	@Autowired
    @Qualifier("prodRepo")
    private ProductRepository prodRepo;
    @Override
    public Product insert(Product p) {
        // TODO Auto-generated method stub
        return prodRepo.save(p);
    }
    @Override
    public void delete(int id) {
    	Product p=prodRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Product not found with id "+id));
    	prodRepo.deleteById(id);
    }
    @Override
    public Product search(int id) {
    	Product p=prodRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Product not found with id "+id));
        return p;
    }
    @Override
    public Product update(int id, Product np) {
    	Product p=prodRepo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Product not found with id "+id));
      
       p.setCategory(np.getCategory());
       p.setPname(np.getPname());
       p.setDescription(np.getDescription());
       p.setPrice(np.getPrice());
       p.setQuantity(np.getQuantity());
       p.setImage(np.getImage());
       return prodRepo.save(p);
    }
    @Override
    public List<Product> getAll() {
       return prodRepo.findAll();
}
	@Override
	public List<Product> findAllByCategory(String category) {
		// TODO Auto-generated method stub
		return prodRepo.findAllByCategory(category);
	}
	
}
