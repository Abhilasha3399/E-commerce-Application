package com.ProductApi.productApi.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ProductApi.productApi.Response.ApiResponse;
import com.ProductApi.productApi.Service.ProductService;
import com.ProductApi.productApi.dto.CategoryDto;
import com.ProductApi.productApi.dto.ProductDto;


@RestController
public class ProductController {
	
	@Autowired
	private ProductService productservice;
	
	@GetMapping("/category")
	public ResponseEntity<ApiResponse<List<CategoryDto>>>categories(){
		ApiResponse<List<CategoryDto>> response =new ApiResponse<>();
		List<CategoryDto> allcategory = productservice.findAllCategory();
		
		if(allcategory!=null) {
			response.setData(allcategory);
			response.setMessage("fetch all category");
			response.setStatus(200);
			return new ResponseEntity<>(response,HttpStatus.OK);
		}else {
			response.setData(null);
			response.setMessage("failed to fetch");
			response.setStatus(500);
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		
	}
	
	@GetMapping("/category/{categoryId}")
	public ResponseEntity<ApiResponse<List<ProductDto>>>findCategory(@PathVariable Long categoryId){
		ApiResponse<List<ProductDto>> response=new ApiResponse<>();
		List<ProductDto> products = productservice.findProductBycategoryId(categoryId);
		
		if(products!=null) {
			response.setData(products);
			response.setMessage("all products fetched");
			response.setStatus(200);
			return new ResponseEntity<>(response,HttpStatus.OK);
			
		}else {
			response.setData(null);
			response.setMessage("failed to fetched");
			response.setStatus(500);
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	@GetMapping("/product/{name}")
	public ResponseEntity<ApiResponse< List<ProductDto>>>findProductByName(@RequestParam String name){
		ApiResponse<List<ProductDto>> response=new ApiResponse<>();
		List<ProductDto> allproductbyname = productservice.findproductByname(name);
		if(allproductbyname!=null) {
			response.setData(allproductbyname);
			response.setMessage("fetched details");
			response.setStatus(200);
			return new ResponseEntity<>(response,HttpStatus.OK);
		}else {
			response.setData(null);
			response.setMessage("failed to fetched");
			response.setStatus(500);
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
	@GetMapping("/product/{productId}")
	public ResponseEntity<ApiResponse<ProductDto>>findproductById(@PathVariable Long productId ){
		ApiResponse<ProductDto> response =new ApiResponse<>();
		ProductDto productid = productservice.findproductId(productId);
		if(productid!=null) {
			response.setData(productid);
			response.setMessage("fetched details");
			response.setStatus(200);
			return new ResponseEntity<>(response,HttpStatus.OK);
		}else {
			response.setData(null);
			response.setMessage("failed to fetched");
			response.setStatus(500);
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
	

}
