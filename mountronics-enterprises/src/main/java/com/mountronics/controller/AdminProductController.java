package com.mountronics.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.mountronics.dto.ProductCreateRequest;
import com.mountronics.entity.Product;
import com.mountronics.service.FileUploadService;
import com.mountronics.service.ProductService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/admin/products")
@RequiredArgsConstructor
public class AdminProductController {

	private final ProductService productService;
	private final FileUploadService fileUploadService;
	public AdminProductController(ProductService productService, FileUploadService fileUploadService) {
		this.productService = productService;
		this.fileUploadService = fileUploadService;
	}
	
	@GetMapping
	public String getProducts(Model model) {
		model.addAttribute("products", productService.getAllProducts());
	  	return "admin/products";
	}
	@GetMapping("/add")
	public String addProductPage(Model model) {
		model.addAttribute("product", new ProductCreateRequest());
		return "admin/product-form";
	}
	
	@GetMapping("/edit/{id}")
	public String editProduct(@PathVariable Long id, Model model) {
		Product product = productService.getProductById(id);
		model.addAttribute("product", product);
		return "admin/edit-product";
	}
	@PostMapping("/update")
	public String updateProduct(@ModelAttribute Product product) {
		productService.saveProduct(product);
		return "redirect:/admin/products";
	}
	@PostMapping("/save")
	public String saveProduct(ProductCreateRequest request) throws Exception{
		String imageUrl = fileUploadService.uploadFile(request.getImage());
		Product product = new Product();
		product.setProductName(request.getProductName());
	    product.setDescription(request.getDescription());
	    product.setPrice(request.getPrice());
	    product.setCategory(request.getCategory());
	    product.setModelNumber(request.getModelNumber());
	    product.setStockQuantity(request.getStockQuantity());
	    product.setImageUrl(imageUrl);

	    productService.saveProduct(product);

	    return "redirect:/admin/products";

/*		Product product = Product.builder().productName(request.getProductName())
				.description(request.getDescription()).pricr(request.getPrice())
				.category(request.getCategory()).modelNumber(request.getModelNumber())
				.stockQuantity(request.getStockQuantity())
				.imageUrl(imageUrl).build();
		productService.saveProduct(product);
		return "redirect:/admin/products";*/
	}
	
	public String deleteProduct(@PathVariable Long id) {
		productService.deleteProduct(id);
		return "redirect:/admin/products";
	}
}
