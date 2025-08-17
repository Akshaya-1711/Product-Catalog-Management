package com.wipro.catalog.dao;

import java.util.List;

import com.wipro.catalog.exception.CatalogEmptyException;
import com.wipro.catalog.model.Product;

public interface CatalogDao {

	void addCatalogItem(long userId, long productId);
	    List<Product> getAllCatalogItems(long userId) throws CatalogEmptyException;
	    void removeCatalogItem(long userId, long menuItemId);
	}

