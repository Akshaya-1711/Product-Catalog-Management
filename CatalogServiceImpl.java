package com.wipro.catalog.service.impl;

import java.util.List;

import com.wipro.catalog.dao.CatalogDao;
import com.wipro.catalog.dao.CatalogDaoSqlImpl;
import com.wipro.catalog.exception.CatalogEmptyException;
import com.wipro.catalog.model.Product;
import com.wipro.catalog.service.CatalogService;

public class CatalogServiceImpl implements CatalogService{
	
		private CatalogDao catalogDao;
		public CatalogServiceImpl() {
	        this.catalogDao = new CatalogDaoSqlImpl();
	    }
		@Override
	    public void addCatalogItem(long userId, long menuItemId) {
	        catalogDao.addCatalogItem(userId, menuItemId);
	    }
		@Override
	    public List<Product> getAllCatalogItems(long userId) throws CatalogEmptyException {
	        return catalogDao.getAllCatalogItems(userId);
	    }
		@Override
	    public void removeCatalogItem(long userId, long menuItemId) {
	        catalogDao.removeCatalogItem(userId, menuItemId);
	    }
	}

