package com.example.demo.controller;

import org.hibernate.annotations.ValueGenerationType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import com.example.demo.repository.ProductRepository;

@Controller
public class ProductController {
	
	@Autowired
	ProductRepository repo;
	
	@GetMapping("/products")
	public String products(Model model) {
		model.addAttribute(
				"products",
				repo.findAll()
		);
			return "products";
	}
	@GetMapping("/product/{id}")
	public String productDetails(
			@PathVariable Long id,
			Model model) {
		Product product=repo.findById(id).get();
		
		model.addAttribute("product",product);
		
		return "product-details";
	}
	@GetMapping("/addProduct")
	public String addProduct(HttpSession session) {
		User user=(User)session.getAttribute("user");
		
		if(user == null || 
				!user.getRole().equals("ADMIN")) {
			return "redirect:/login";
		}
		return "add-product";
	}
	@PostMapping("/saveProduct")
	public String saveProduct(Product product) {
		repo.save(product);
		return "redirect:/products";
	}
	@GetMapping("/editProduct/{id}")
	public String editProduct(
			@PathVariable Long id,
			Model model) {
		Product product=
				repo.findById(id).get();
		model.addAttribute(
				"product",
				product);
		return "edit-product";
	}
	@PostMapping("/updateProduct")
	public String updateProduct(
			Product product) {
		repo.save(product);
		return "redirect:/products";
	}
	@GetMapping("/deleteProduct/{id}")
	public String deleteProduct(
			@PathVariable Long id) {
		repo.deleteById(id);
		return "redirect:/products";
	}

}