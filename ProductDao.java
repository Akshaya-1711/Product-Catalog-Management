package com.wipro.catalog.dao;
import java.util.List;
import com.wipro.catalog.model.*;
public interface ProductDao {

	
	    List<Product> getProductListAdmin();
	    List<Product> getProductListCustomer();
	    Product getProduct(long productId);
	    void modifyProduct(Product product);
		long addProduct(Product product);
	}

