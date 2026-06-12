package com.mountronics.controller;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mountronics.entity.Product;
import com.mountronics.service.ProductService;


@Controller
@RequestMapping("/products")
public class ProductController {

	
	private final ProductService productService;
	
	public ProductController(ProductService productService) {
       this.productService = productService;
    }
	
	@GetMapping("/list")
	public String products(Model model) {
		model.addAttribute("products",productService.getAllProducts());
		return "products";
	}
	@GetMapping("/search")
	public String searchProducts(@RequestParam String keyword, Model model) {
		model.addAttribute("products", productService.findByProductNameCotaintingIgnoreCase(keyword));
		return "admin/products";
	}
	@GetMapping
	public String getProducts(@RequestParam(defaultValue="0") int page, Model model) {
		Page<Product> products=productService.getProducts(page, 10);
		model.addAttribute("products",products);
		return "admin/products";
	}
	
	@GetMapping("/edit/{id}")
	public String editProduct(@PathVariable Long id, Model model) {
		model.addAttribute("product", productService.getProductById(id));
		return "admin/edit-product";
	}

    @PostMapping("/update/{id}")	
	public String saveProduct(@PathVariable Long id,@ModelAttribute Product product) {
		productService.saveProduct(id, product);
		return "redirect:/admin/products";
	}
    
    @GetMapping("/add")
    public String showAddProductForm(Model model) {
    	
    	model.addAttribute("product", new Product());
    	return "admin/add-product";
    }
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product) {
    	productService.saveProduct(product);
    	return "redirect:/products";
    }
}
