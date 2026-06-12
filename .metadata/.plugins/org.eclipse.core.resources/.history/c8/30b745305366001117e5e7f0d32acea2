package com.mountronics.service;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mountronics.entity.Product;
import com.mountronics.repository.ProductRepository;

@Service
public class ProductService {
  private final ProductRepository repository;
 
  public ProductService(ProductRepository repository) {
	super();
	this.repository = repository;
}
public List<Product> getAllProducts(){
	  return repository.findAll();
  }
  public Product getProductById(Long id) {
	  return repository.findById(id).orElseThrow(()->new RuntimeException("Product Not Found"));
  }
  public Product saveProduct(Product product) {
	  return repository.save(product);
  }
  public Product saveProduct(Long id, Product product) {
	  Product existing = getProductById(id);
	  existing.setProductName(product.getProductName());
	  existing.setDescription(product.getDescription());
	  existing.setPrice(product.getPrice());
	  existing.setCategory(product.getCategory());
	  existing.setImageUrl(product.getImageUrl());
	  existing.setModelNumber(product.getModelNumber());
	  existing.setStockQuantity(product.getStockQuantity());
	  return repository.save(existing);
  }
  public Page<Product> getProducts(int page, int size){
	  Pageable pageable = PageRequest.of(page, size);
	  return repository.findAll(pageable);
  }
  public void deleteProduct(Long id) {
	  repository.deleteById(id);
  }
public @Nullable Object findByProductNameCotaintingIgnoreCase(String keyword) {
	// TODO Auto-generated method stub
	return null;
}
}
