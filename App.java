package com.wipro.catalog;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import com.wipro.catalog.dao.CatalogDaoSqlImpl;
import com.wipro.catalog.dao.ConnectionHandler;
import com.wipro.catalog.exception.CatalogEmptyException;
import com.wipro.catalog.model.Product;
import com.wipro.catalog.service.CatalogService;
import com.wipro.catalog.service.ProductService;
import com.wipro.catalog.service.impl.CatalogServiceImpl;
import com.wipro.catalog.service.impl.ProductServiceImpl;
import com.wipro.catalog.util.DateUtil;

	public class App {
		private static Scanner sc;
	    public static void main(String[] args) {
	        sc = new Scanner(System.in);
	        ProductService productService = new ProductServiceImpl();
	        CatalogService catalogService = new CatalogServiceImpl();
	
	        System.out.println("Welcome to Product Catalog ");
	        System.out.println("Select your role:");
	        System.out.println("1. Admin");
	        System.out.println("2. Customer");
	        System.out.print("Enter choice: ");
	        int roleChoice = sc.nextInt();
	        sc.nextLine();
	
	        if (roleChoice == 1) {
	            while (true) {
	                System.out.println("\n Admin Menu ");
	                System.out.println("1. View All Menu Products");
	                System.out.println("2. Get Menu Product by ID");
	                System.out.println("3. Modify Menu Product");
	                System.out.println("4. Add New Menu Product");
	                System.out.println("5. Exit");
	                System.out.print("Enter your choice: ");
	                int choice = sc.nextInt();
	                sc.nextLine();
	
	                switch (choice) {
	                    case 1:
	                        List<Product> adminProducts = productService.getProductListAdmin();
	                        for (Product product : adminProducts) {
	                            System.out.println(product);
	                        }
	                        break;
	
	                    case 2:
	                        System.out.print("Enter Product ID: ");
	                        long id = sc.nextLong();
	                        sc.nextLine();
	                        Product product = productService.getProduct(id);
	                        if (product != null) {
	                            System.out.println(product);
	                        } else {
	                            System.out.println("Product not found.");
	                        }
	                        break;
	
	                    case 3:
	                        System.out.print("Enter Product ID to Modify: ");
	                        long mid = sc.nextLong();
	                        sc.nextLine();
	
	                        Product existingProduct = productService.getProduct(mid);
	                        if (existingProduct == null) {
	                            System.out.println("Product ID not found. Modification aborted.");
	                            break;
	                        }
	
	                        System.out.println("Leave field blank to keep existing value.");
	
	                        System.out.print("New Name [" + existingProduct.getName() + "]: ");
	                        String name = sc.nextLine();
	                        if (name.trim().isEmpty()) name = existingProduct.getName();
	
	                        float price = -1;
	                        while (price <= 0) {
	                            System.out.print("New Price [" + existingProduct.getPrice() + "]: ");
	                            String priceInput = sc.nextLine();
	                            if (priceInput.trim().isEmpty()) {
	                                price = existingProduct.getPrice();
	                                break;
	                            }
	                            try {
	                                price = Float.parseFloat(priceInput);
	                                if (price <= 0) System.out.println("Price must be greater than 0.");
	                            } catch (NumberFormatException e) {
	                                System.out.println(" Invalid price. Enter a valid number.");
	                            }
	                        }
	
	                        System.out.print("Is Active (yes/no) [" + (existingProduct.isActive() ? "yes" : "no") + "]: ");
	                        String activeInput = sc.nextLine();
	                        boolean active = activeInput.trim().isEmpty() ? existingProduct.isActive()
	                                          : activeInput.equalsIgnoreCase("yes");
	
	                        System.out.print("Date of Launch (dd/MM/yyyy) [" +
	                                DateUtil.convertToString(existingProduct.getDateOfLaunch()) + "]: ");
	                        String dateStr = sc.nextLine();
	                        Date date = dateStr.trim().isEmpty()
	                                    ? existingProduct.getDateOfLaunch()
	                                    : DateUtil.convertToDate(dateStr);
	
	                        System.out.print("Category [" + existingProduct.getCategory() + "]: ");
	                        String category = sc.nextLine();
	                        if (category.trim().isEmpty()) category = existingProduct.getCategory();
	
	                        System.out.print("Free Delivery (yes/no) [" +
	                                (existingProduct.isFreeDelivery() ? "yes" : "no") + "]: ");
	                        String freeDeliveryInput = sc.nextLine();
	                        boolean freeDelivery = freeDeliveryInput.trim().isEmpty()
	                                               ? existingProduct.isFreeDelivery()
	                                               : freeDeliveryInput.equalsIgnoreCase("yes");
	
	                        Product updated = new Product(mid, name, price, active, date, category, freeDelivery);
	                        productService.modifyProduct(updated);
	                        System.out.println("Product updated successfully.");
	                        break;
	
	                    case 4:
	                        System.out.print("Name: ");
	                        String newName = sc.nextLine();
	
	                        float newPrice = -1;
	                        while (newPrice <= 0) {
	                            System.out.print("Price: ");
	                            String priceInput = sc.nextLine();
	                            try {
	                                newPrice = Float.parseFloat(priceInput);
	                                if (newPrice <= 0) System.out.println("Price must be greater than 0.");
	                            } catch (NumberFormatException e) {
	                                System.out.println("Invalid price. Enter a valid number.");
	                            }
	                        }
	
	                        System.out.print("Is Active (yes/no): ");
	                        boolean newActive = sc.nextLine().equalsIgnoreCase("yes");
	
	                        System.out.print("Date of Launch (dd/MM/yyyy): ");
	                        String newDateStr = sc.nextLine();
	
	                        System.out.print("Category: ");
	                        String newCategory = sc.nextLine();
	
	                        System.out.print("Free Delivery (yes/no): ");
	                        boolean newFreeDelivery = sc.nextLine().equalsIgnoreCase("yes");
	
	                        Product newProduct = new Product(
	                            0,
	                            newName,
	                            newPrice,
	                            newActive,
	                            DateUtil.convertToDate(newDateStr),
	                            newCategory,
	                            newFreeDelivery
	                        );
	
	                        long newId = productService.addProduct(newProduct);
	
	                        if (newId != -1) {
	                            System.out.println("New Product added successfully with ID: " + newId);
	                        } else {
	                            System.out.println("Failed to add new Product.");
	                        }
	
	                        break;
	
	
	                    case 5:
	                        System.out.println(" Exiting Admin menu.");
	                        sc.close();
	                        System.exit(0);
	                        break;
	
	                    default:
	                        System.out.println(" Invalid choice.");
	                }
	            }
	
	        } else if (roleChoice == 2) {
	        	System.out.println("\n=== Customer Login ===");
	        	System.out.print("Enter your name to login or register: ");
	        	String username = sc.nextLine();
	
	        	long userId = -1;
	        	try (Connection conn = ConnectionHandler.getConnection()) {
	        	    String query = "SELECT id FROM user WHERE username = ?";
	        	    PreparedStatement ps = conn.prepareStatement(query);
	        	    ps.setString(1, username);
	        	    ResultSet rs = ps.executeQuery();
	
	        	    if (rs.next()) {
	        	        userId = rs.getLong("id");
	        	        System.out.println("Welcome back, " + username + " (User ID: " + userId + ")");
	        	    } else {
	        	        
	        	        String insert = "INSERT INTO user (username) VALUES (?)";
	        	        PreparedStatement insertPs = conn.prepareStatement(insert, java.sql.Statement.RETURN_GENERATED_KEYS);
	        	        insertPs.setString(1, username);
	        	        insertPs.executeUpdate();
	
	        	        ResultSet keys = insertPs.getGeneratedKeys();
	        	        if (keys.next()) {
	        	            userId = keys.getLong(1);
	        	            System.out.println("New user registered. Welcome, " + username + " (User ID: " + userId + ")");
	        	        }
	        	    }
	        	} catch (Exception e) {
	        	    System.out.println("Error during login/registration.");
	        	    e.printStackTrace();
	        	}
	
	            while (true) {
	                System.out.println("\n Customer Menu ");
	                System.out.println("1. View Menu Products");
	                System.out.println("2. Add Product to Catalog");
	                System.out.println("3. View Catalog");
	                System.out.println("4. Remove Product from Catalog");
	                System.out.println("5. Exit");
	                System.out.print("Enter your choice: ");
	                int choice = sc.nextInt();
	                sc.nextLine();
	
	                switch (choice) {
	                    case 1:
	                        List<Product> Products = productService.getProductListCustomer();
	                        for (Product mi : Products) {
	                            System.out.println(mi);
	                        }
	                        break;
	
	                    case 2:
	                    	System.out.print("Enter Product ID to Add to Catalog: ");
	                    	long addId = sc.nextLong();
	                    	sc.nextLine();

	                    	if (!CatalogDaoSqlImpl.isProductValid(addId)) {
	                    	    System.out.println("Invalid product — not found in menu.");
	                    	} else if (CatalogDaoSqlImpl.isProductInCatalog(userId, addId)) {
	                    	    System.out.println("Product already in catalog.");
	                    	} else {
	                    	    catalogService.addCatalogItem(userId, addId);
	                    	    System.out.println("Product added to catalog.");
	                    	}
	
	                    case 3:
	                    	try {
	                    	    List<Product> catalogProducts = catalogService.getAllCatalogItems(userId);
	                    	    float total = 0;
	                    	    for (Product Product : catalogProducts) {
	                    	        System.out.println(Product);
	                    	        total += Product.getPrice();
	                    	    }
	                    	    System.out.println("Total: ₹" + total);
	                    	} catch (CatalogEmptyException e) {
	                    	    System.out.println(e.getMessage()); 
	                    	}
	                    	break;
	
	
	                    case 4:
	                        System.out.print("Enter Product ID to Remove: ");
	                        long remId = sc.nextLong();
	                        sc.nextLine();
	                        catalogService.removeCatalogItem(userId, remId);
	                        break;
	
	                    case 5:
	                        System.out.println(" Exiting Customer menu.");
	                        sc.close();
	                        System.exit(0);
	                        break;
	
	                    default:
	                        System.out.println(" Invalid choice");
	                }
	            }
	
	        } else {
	            System.out.println(" Invalid role selection. Exiting.");
	        }
	    }
	}