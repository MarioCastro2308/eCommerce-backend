package com.caem.ecommerce.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.caem.ecommerce.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{
	
	
}
