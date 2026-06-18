package com.ProductApi.productApi.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ProductApi.productApi.Entity.ProductCategory;
@Repository
public interface CategoryRepository extends JpaRepository<ProductCategory, Long> {

}
