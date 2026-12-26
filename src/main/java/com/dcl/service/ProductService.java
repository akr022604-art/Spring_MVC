package com.dcl.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.dcl.model.Product;

@Service
public class ProductService {

	
	List<Product> products=Arrays.asList(
			new Product(101,"laptop",50000.00),
			new Product(102,"Headphones",4000.00),
			new Product(102,"Phone",6000.00));
	
	
	public List<Product> getAllProduct(){
		return products;
	}
}
