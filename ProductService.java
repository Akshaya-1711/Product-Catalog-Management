package com.wipro.catalog.service;

import java.util.List;

import com.wipro.catalog.model.Product;

public interface ProductService {
		List<Product> getProductListAdmin();
	    List<Product> getProductListCustomer();
	    Product getProduct(long productId);
	    void modifyProduct(Product product);
	    long addProduct(Product product);
	}
