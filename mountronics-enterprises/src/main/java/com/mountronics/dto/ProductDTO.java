package com.mountronics.dto;

public class ProductDTO {

	private Long id;
	private String productName;
	private String description;
	private Double price;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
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
	public ProductDTO(Long id, String productName, String description, Double price) {
		super();
		this.id = id;
		this.productName = productName;
		this.description = description;
		this.price = price;
	}
	@Override
	public String toString() {
		return "ProductDTO [id=" + id + ", productName=" + productName + ", description=" + description + ", price="
				+ price + "]";
	}
	
	
}
