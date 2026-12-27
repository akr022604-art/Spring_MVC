package com.dcl.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.dcl.model.Product;

@Service
public class ProductService {

	
	List<Product> products=new ArrayList(Arrays.asList(
			new Product(101,"laptop",50000.00),
			new Product(102,"Headphones",4000.00),
			new Product(103,"Phone",6000.00)));
	
	
	public List<Product> getAllProduct(){
		return products;
	}
	
	public Product getProductById(int productId) {
		return products.stream().filter(p->p.getProductId()==productId).findFirst().get();
	}
	
	public void addProducts(Product pro) {
		products.add(pro);
	}
	
	public void updateProduct(Product pro) {
		products.add(pro);
	}
	public void deleteProduct(int ProductId) {
		int index=0;
		for(int i=0;i<products.size();i++) {
			if(products.get(i).getProductId()==ProductId) {
				index=i;
				products.remove(index);
			}
		}
	}
}
