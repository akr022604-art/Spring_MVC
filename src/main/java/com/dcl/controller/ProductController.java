package com.dcl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.dcl.model.Product;
import com.dcl.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class ProductController {

	@Autowired
	ProductService service;
	
	@RequestMapping("/products")
	public List<Product> getProduct(){
		return service.getAllProduct();
	}
}
