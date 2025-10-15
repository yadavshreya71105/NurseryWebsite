package com.symbiosis.nurserybackend.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.symbiosis.nurserybackend.model.Product;

@Repository
@Qualifier("prodRepo")
public interface ProductRepository extends JpaRepository<Product, Integer> {
	List<Product> findAllByCategory(String category);
}
