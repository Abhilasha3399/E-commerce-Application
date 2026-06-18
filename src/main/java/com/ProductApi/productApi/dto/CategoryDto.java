package com.ProductApi.productApi.dto;

public class CategoryDto {
	private Long categoryid;
	private String categoryName;
	public Long getCategoryid() {
		return categoryid;
	}
	public void setCategoryid(Long categoryid) {
		this.categoryid = categoryid;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public CategoryDto(Long categoryid, String categoryName) {
		super();
		this.categoryid = categoryid;
		this.categoryName = categoryName;
	}
	public CategoryDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
