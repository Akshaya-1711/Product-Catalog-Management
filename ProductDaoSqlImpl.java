package com.wipro.catalog.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.wipro.catalog.model.Product;

public class ProductDaoSqlImpl implements ProductDao {

    @Override
    public List<Product> getProductListAdmin() {
        List<Product> productList = new ArrayList<>();
        String sql = "SELECT * FROM product";

        try (Connection conn = ConnectionHandler.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product product = new Product(
                    rs.getLong("id"),
                    rs.getString("name"),
                    rs.getFloat("price"),
                    rs.getBoolean("active"),
                    rs.getDate("date_of_launch"),
                    rs.getString("category"),
                    rs.getBoolean("free_delivery")
                );
                productList.add(product);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return productList;
    }

    @Override
    public List<Product> getProductListCustomer() {
        List<Product> productList = new ArrayList<>();
        String sql = "SELECT * FROM product WHERE active = TRUE AND date_of_launch <= CURDATE()";

        try (Connection conn = ConnectionHandler.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product product = new Product(
                    rs.getLong("id"),
                    rs.getString("name"),
                    rs.getFloat("price"),
                    rs.getBoolean("active"),
                    rs.getDate("date_of_launch"),
                    rs.getString("category"),
                    rs.getBoolean("free_delivery")
                );
                productList.add(product);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return productList;
    }

    @Override
    public Product getProduct(long productId) {
        Product product = null;
        String sql = "SELECT * FROM product WHERE id = ?";

        try (Connection conn = ConnectionHandler.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, productId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                product = new Product(
                    rs.getLong("id"),
                    rs.getString("name"),
                    rs.getFloat("price"),
                    rs.getBoolean("active"),
                    rs.getDate("date_of_launch"),
                    rs.getString("category"),
                    rs.getBoolean("free_delivery")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return product;
    }

    @Override
    public void modifyProduct(Product product) {
        String sql = "UPDATE product SET name=?, price=?, active=?, date_of_launch=?, category=?, free_delivery=? WHERE id=?";

        try (Connection conn = ConnectionHandler.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, product.getName());
            ps.setFloat(2, product.getPrice());
            ps.setBoolean(3, product.isActive());
            ps.setDate(4, new java.sql.Date(product.getDateOfLaunch().getTime()));
            ps.setString(5, product.getCategory());
            ps.setBoolean(6, product.isFreeDelivery());
            ps.setLong(7, product.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public long addProduct(Product product) {
        long generatedId = -1;
        String sql = "INSERT INTO product (name, price, active, date_of_launch, category, free_delivery) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionHandler.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, product.getName());
            ps.setFloat(2, product.getPrice());
            ps.setBoolean(3, product.isActive());
            ps.setDate(4, new java.sql.Date(product.getDateOfLaunch().getTime()));
            ps.setString(5, product.getCategory());
            ps.setBoolean(6, product.isFreeDelivery());

            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                generatedId = rs.getLong(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return generatedId;
    }
}