package com.mountronics.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.mountronics.service.ProductService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

	private final ProductService productService;
	
	public AdminController(ProductService productService) {
          this.productService = productService;
}
	public String dashboard(Model model) {
		model.addAttribute("products", productService.getAllProducts());
		return "admin/dashboard";
	}
	
	@GetMapping("/dashboard")
	public String dashboard() {
		return "admin/dashboard";
	}
}
