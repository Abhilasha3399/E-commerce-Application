package com.ProductApi.productApi.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ProductApi.productApi.Entity.Product;
import com.ProductApi.productApi.Repository.CategoryRepository;
import com.ProductApi.productApi.Repository.Productrepository;
import com.ProductApi.productApi.dto.CategoryDto;
import com.ProductApi.productApi.dto.ProductDto;

@Service
public class ProductServiceImpl implements ProductService {
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private Productrepository productrepo;
	
	@Autowired
	private CategoryRepository categoryrepo;

	@Override
	public List<CategoryDto> findAllCategory() {
		List<CategoryDto> findAllcategory = categoryrepo.findAll()
				                    .stream()
				                    .map(category->mapper.map(category, CategoryDto.class))
				                    .collect(Collectors.toList());
		return findAllcategory;
	}

	@Override
	public List<ProductDto> findProductBycategoryId(Long categoryId) {
		return productrepo.findByCategoryCategoryid(categoryId)
		.stream()
		.map(product->mapper.map(product,ProductDto.class ))
		.collect(Collectors.toList());
	
	}
	@Override
	public List<ProductDto> findproductByname(String name) {
		return productrepo.findByNameContaining(name)
			.stream()
			.map(product->mapper.map(product,ProductDto.class))
			.collect(Collectors.toList());
	}

	@Override
	public ProductDto findproductId(long productId) {
	return productrepo.findById(productId)
			.map(product->mapper.map(product, ProductDto.class))
	
	.orElse(null);		
	}

}
