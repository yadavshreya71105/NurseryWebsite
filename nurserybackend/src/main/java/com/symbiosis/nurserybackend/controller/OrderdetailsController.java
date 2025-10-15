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
import com.symbiosis.nurserybackend.model.Orderdetails;
import com.symbiosis.nurserybackend.service.OrderdetailsService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins="http://localhost:4200")
@RequestMapping("/api/")
public class OrderdetailsController {
	@Autowired
	private OrderdetailsService es;
	 @GetMapping("/orderdetails")
	    public List<Orderdetails> getallemps() {
	        List<Orderdetails> ls=es.getAll();
	        return ls;
	    }
	    @PostMapping("/orderdetails")
	    public ResponseEntity<Orderdetails> addem(@Valid @RequestBody Orderdetails e) {
	        Orderdetails em=es.insert(e);
	        return new ResponseEntity<Orderdetails>(em,HttpStatus.CREATED);
	    }   
	    @DeleteMapping("/orderdetails/{id}")
	    public ResponseEntity<Void> del(@PathVariable("id") int id){
	    	es.delete(id);
	        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	    }
	    @PutMapping("/orderdetails/{id}")
	    public ResponseEntity<Orderdetails> update(@PathVariable("id") int id, @Valid @RequestBody Orderdetails emp) {
	    	Orderdetails em = es.update(id, emp);
	        return new ResponseEntity<Orderdetails>(em, HttpStatus.OK);
	    }
	    @GetMapping("/orderdetails/{id}")
	    public ResponseEntity<Orderdetails> search(@PathVariable("id") int id) {
	    	Orderdetails em = es.search(id);
	        return new ResponseEntity<Orderdetails>(em, HttpStatus.OK);
	    }

	    @GetMapping("/orderdetails/{emailid}")
	    public ResponseEntity<List<Orderdetails>> findAllByEmailid(@PathVariable("emailid") String emailid) {
	        List<Orderdetails> em = es.findAllByEmailid(emailid);
	        return new ResponseEntity<>(em, HttpStatus.OK);
	    }
	    
}
	