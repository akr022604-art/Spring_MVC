package com.dcl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.dcl.model.Product;
import com.dcl.service.ProductService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class ProductController {

	@Autowired
	ProductService service;
	
	@GetMapping("/products")
	public List<Product> getProduct(){
		return service.getAllProduct();
	}
	
	@GetMapping("/products/{productId}")
	public Product getProductById(@PathVariable int productId) {
		return service.getProductById(productId);
	}
	
	@PostMapping("/product")
	public void addProduct(@RequestBody Product pro) {
		 service.addProducts(pro);
	}
	
	@PutMapping("/product")
	public void updateProduct(@RequestBody Product pro) {
		service.updateProduct(pro);
	}
	
	@DeleteMapping("/delete/{productId}")
	public void deleteProduct(@PathVariable int productId) {
		service.deleteProduct(productId);
	}
}
