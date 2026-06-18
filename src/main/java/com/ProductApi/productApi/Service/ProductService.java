package com.ProductApi.productApi.Service;

import java.util.List;

import com.ProductApi.productApi.dto.CategoryDto;
import com.ProductApi.productApi.dto.ProductDto;

public interface ProductService {
 
	public List<CategoryDto>findAllCategory();
	public List<ProductDto> findProductBycategoryId(Long categoryId);
	public List<ProductDto> findproductByname(String name);
	public ProductDto findproductId(long productId);
}
