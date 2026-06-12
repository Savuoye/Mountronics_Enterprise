package com.mountronics.dto;

import org.springframework.web.multipart.MultipartFile;

public class ProductCreateRequest {

	private String productName;
	private String description;
	private Double price;
	private String category;
	private String modelNumber;
	private Integer stockQuantity;
	private MultipartFile image;
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getModelNumber() {
		return modelNumber;
	}
	public void setModelNumber(String modelNumber) {
		this.modelNumber = modelNumber;
	}
	public Integer getStockQuantity() {
		return stockQuantity;
	}
	public void setStockQuantity(Integer stockQuantity) {
		this.stockQuantity = stockQuantity;
	}
	public MultipartFile getImage() {
		return image;
	}
	public void setImage(MultipartFile image) {
		this.image = image;
	}
	public ProductCreateRequest() {
		super();
		this.productName = productName;
		this.description = description;
		this.price = price;
		this.category = category;
		this.modelNumber = modelNumber;
		this.stockQuantity = stockQuantity;
		this.image = image;
	}
	
}
