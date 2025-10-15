package com.example.mobileshop.ProductAdminSys.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mobileshop.ProductAdminSys.Entities.Product;

public interface MobileRepo extends JpaRepository <Product,Integer>{
	
	
	    List<Product> findByBrand(String brand);
	}

