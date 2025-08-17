package com.wipro.catalog.dao;

import java.sql.*;
import java.util.*;

import com.wipro.catalog.exception.CatalogEmptyException;
import com.wipro.catalog.model.Product;
	public class CatalogDaoSqlImpl implements CatalogDao {
		
		

	    @Override
	    public void addCatalogItem(long userId, long ProductId) {
	        try (Connection conn = ConnectionHandler.getConnection()) {
	            String sql = "INSERT INTO Catalog (user_id, product_id) VALUES (?, ?)";
	            PreparedStatement ps = conn.prepareStatement(sql);
	            ps.setLong(1, userId);
	            ps.setLong(2, ProductId);
	            ps.executeUpdate();
	        } catch (Exception e) {
	        	System.out.println("Invalid choice");
	        }
	    }
	    public static boolean isProductValid(long productId) {
	        String query = "SELECT COUNT(*) FROM product WHERE id = ? AND active = TRUE";
	        
	        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/productcatalogdb", "root", "Meenakshi@159");
	             PreparedStatement ps = conn.prepareStatement(query)) {
	            
	            ps.setLong(1, productId);
	            ResultSet rs = ps.executeQuery();
	            
	            return rs.next() && rs.getInt(1) > 0;
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return false;
	    }
	    public static boolean isProductInCatalog(long userId, long productId) {
	        String query = "SELECT COUNT(*) FROM catalog WHERE user_id = ? AND product_id = ?";

	        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/productcatalogdb", "root", "Meenakshi@159");
	             PreparedStatement ps = conn.prepareStatement(query)) {

	            ps.setLong(1, userId);
	            ps.setLong(2, productId);
	            ResultSet rs = ps.executeQuery();

	            return rs.next() && rs.getInt(1) > 0;
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return false;
	    }

	    @Override
	    public List<Product> getAllCatalogItems(long userId) throws CatalogEmptyException {
	        List<Product> productList = new ArrayList<>();
	        try (Connection conn = ConnectionHandler.getConnection()) {
	            String sql = "SELECT * FROM product JOIN Catalog ON id = product_id WHERE user_id = ?";
	            PreparedStatement ps = conn.prepareStatement(sql);
	            ps.setLong(1, userId);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                Product product = new Product(
	                    rs.getLong("id"),
	                    rs.getString("name"),
	                    rs.getFloat("price"),
	                    rs.getString("active").equalsIgnoreCase("Yes"),
	                    rs.getDate("date_of_launch"),
	                    rs.getString("category"),
	                    rs.getString("free_delivery").equalsIgnoreCase("Yes")
	                );
	                productList.add(product);
	            }

	            if (productList.isEmpty()) {
	                throw new CatalogEmptyException("Catalog is empty.");
	            }

	        } catch (SQLException e) {
	            System.out.println("Database error: " + e.getMessage());
	        }

	        return productList;
	    }

	    @Override
	    public void removeCatalogItem(long userId, long ProductId) {
	        try (Connection conn = ConnectionHandler.getConnection()) {
	            String sql = "DELETE FROM Catalog WHERE user_id = ? AND product_id = ? LIMIT 1";
	            PreparedStatement ps = conn.prepareStatement(sql);
	            ps.setLong(1, userId);
	            ps.setLong(2, ProductId);
	            int rowsAffected = ps.executeUpdate();
	            if (rowsAffected > 0 ) {
	            	System.out.println("Product removed from Catalog.");
	            }else {
	            	System.out.println("Product not found in Catalog.");
	            }
	        } catch (Exception e) {
	        	System.out.println("Please enter a valid product to be removed");
	        }
	    }
	}

