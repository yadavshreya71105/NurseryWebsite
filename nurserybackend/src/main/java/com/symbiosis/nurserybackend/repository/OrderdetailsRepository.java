package com.symbiosis.nurserybackend.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.symbiosis.nurserybackend.model.Orderdetails;

	@Repository
	@Qualifier("ordetailsRepo")
	public interface OrderdetailsRepository extends JpaRepository<Orderdetails, Integer>{
		List<Orderdetails> findAllByEmailid(String emailid);

	}


