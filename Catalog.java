package com.wipro.catalog.model;

import java.util.List;

public class Catalog {
	    private List<Product> productList;
	    private double total;

	    public Catalog(List<Product> productList, double total) {
	        this.productList = productList;
	        this.total = total;
	    }

	    public List<Product> getproductList() {
	        return productList;
	    }

	    public void setproductList(List<Product> productList) {
	        this.productList = productList;
	    }

	    public double getTotal() {
	        return total;
	    }

	    public void setTotal(double total) {
	        this.total = total;
	    }

	    @Override
	    public String toString() {
	        return "Catalog{" +
	                "productList=" + productList +
	                ", total=" + total +
	                '}';
	    }
	}
