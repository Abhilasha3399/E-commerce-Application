package com.ProductApi.productApi.Repository;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ProductApi.productApi.Entity.Product;
import com.ProductApi.productApi.dto.CategoryDto;

@Repository
public interface Productrepository extends JpaRepository<Product, Long> {

	

//	List<Product> findByCategoryCategoryid(Long categoryId);

	List<Product>findByNameContaining(String name);

	
	List<Product> findByCategoryCategoryid(Long categoryId);




}
