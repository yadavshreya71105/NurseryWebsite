package com.symbiosis.nurserybackend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.symbiosis.nurserybackend.model.Cart;
import com.symbiosis.nurserybackend.service.CartService;

import jakarta.validation.Valid;
@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class CartController {
	
		@Autowired
		private CartService es;
		 @GetMapping("/cart")
		    public List<Cart> getallemps() {
		        List<Cart> ls=es.getAll();
		        return ls;
		    }
		    @PostMapping("/cart")
		    public ResponseEntity<Cart> addem(@Valid @RequestBody Cart e) {
		        Cart em=es.insert(e);
		        return new ResponseEntity<Cart>(em,HttpStatus.CREATED);
		    }   
		    @DeleteMapping("/cart/{id}")
		    public ResponseEntity<Void> del(@PathVariable("id") int id){
		    	es.delete(id);
		        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
		    }
		    @PutMapping("/cart/{id}")
		    public ResponseEntity<Cart> update(@PathVariable("id") int id, @Valid @RequestBody Cart emp) {
		    	Cart em = es.update(id, emp);
		        return new ResponseEntity<Cart>(em, HttpStatus.OK);
		    }
		    @GetMapping("/cart/{id}")
		    public ResponseEntity<Cart> search(@PathVariable("id") int id) {
		        Cart em = es.search(id);
		        return new ResponseEntity<>(em, HttpStatus.OK);
		    }

		 
		    @GetMapping("/cartem/{emailid}")
		    public ResponseEntity<List<Cart>> findAllByEmailid(@PathVariable("emailid") String emailid) {
		        List<Cart> em = es.findAllByEmailid(emailid);
		        return new ResponseEntity<>(em, HttpStatus.OK);
		    }
}
