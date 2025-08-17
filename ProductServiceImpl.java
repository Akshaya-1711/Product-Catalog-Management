package com.wipro.catalog.service.impl;

import java.util.List;
import com.wipro.catalog.dao.ProductDao;
import com.wipro.catalog.dao.ProductDaoSqlImpl;
import com.wipro.catalog.model.Product;
import com.wipro.catalog.service.ProductService;
	


	public class ProductServiceImpl implements ProductService {

	    private ProductDao productDao;

	    public ProductServiceImpl() {
	    	this.productDao = new ProductDaoSqlImpl();
	    }

	    @Override
	    public List<Product> getProductListAdmin() {
	        return productDao.getProductListAdmin();
	    }

	    @Override
	    public List<Product> getProductListCustomer() {
	        return productDao.getProductListCustomer();
	    }

	    @Override
	    public Product getProduct(long productId) {
	        return productDao.getProduct(productId);
	    }

	    @Override
	    public void modifyProduct(Product product) {
	        productDao.modifyProduct(product);
	    }

	    @Override
	    public long addProduct(Product newproduct) {
	        return productDao.addProduct(newproduct);
	    }
}