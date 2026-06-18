package com.ProductApi.productApi.Response;

public class ApiResponse<T> {
	private T Data;
	private String message;
	private  Integer Status;
	public T getData() {
		return Data;
	}
	public void setData(T data) {
		Data = data;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Integer getStatus() {
		return Status;
	}
	public void setStatus(Integer status) {
		Status = status;
	}
	public ApiResponse(T data, String message, Integer status) {
		super();
		Data = data;
		this.message = message;
		Status = status;
	}
	public ApiResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
