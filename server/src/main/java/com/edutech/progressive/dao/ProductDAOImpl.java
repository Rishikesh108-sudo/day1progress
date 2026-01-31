package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.entity.Product;

public class ProductDAOImpl implements ProductDAO{
    Connection connection;


    public ProductDAOImpl() {
        this.connection = connection;
    }

    @Override
    public int addProduct(Product product) throws SQLException {
        String sql="INSERT INTO product(warehouse_id,product_name,product_description,quantity, price) VALUES(?,?,?,?,?)";
        PreparedStatement ps= connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, product.getWarehouseId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getProductDescription());
            ps.setInt(4, product.getQuantity());
            ps.setLong(5, product.getPrice());

            ResultSet rs= ps.getGeneratedKeys();
            if(rs.next()){
                int id= rs.getInt(1);
                product.setProductId(id);
                return id;
            }
            return -1;

    }

    @Override
    public Product getProductById(int productId) throws SQLException {
        String sql= "SELECT * FROM product where product_id=?";
        PreparedStatement ps= connection.prepareStatement(sql);
            ps.setInt(1, productId);
            ResultSet rs= ps.executeQuery();
            if(rs.next()){
                return new Product(
                    rs.getInt("product_id"),
                    rs.getInt("warehouse_id"),
                    rs.getString("product_name"),
                    rs.getString("product_description"),
                    rs.getInt("quantity"),
                    rs.getLong("price")

                );
            }return null;
    }

    @Override
    public void updateProduct(Product product) throws SQLException {
        String sql= "UPDATE product SET warehouse_id=?,product_name=?, product_description=?, quantity=?, price=? WHERE product_id=?";
        PreparedStatement ps= connection.prepareStatement(sql);
            ps.setInt(1, product.getWarehouseId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getProductDescription());
            ps.setInt(4, product.getQuantity());
            ps.setLong(5, product.getPrice());
            ps.setInt(6, product.getProductId());
            ps.executeUpdate();
    }

    @Override
    public void deleteProduct(int productId) throws SQLException {
        String sql= "DELETE FROM product where product_id=?";
        PreparedStatement ps= connection.prepareStatement(sql);
            ps.setInt(1, productId);
            ps.executeUpdate();
    }

    @Override
    public List<Product> getAllProducts() throws SQLException {
        String sql="SELECT * FROM product";
        List<Product> newList= new ArrayList<>();
        PreparedStatement ps= connection.prepareStatement(sql);
            ResultSet rs= ps.executeQuery();
            while (rs.next()) {
                newList.add(new Product(
                    rs.getInt("product_id"),
                    rs.getInt("warehouse_id"),
                    rs.getString("product_name"),
                    rs.getString("product_description"),
                    rs.getInt("quantity"),
                    rs.getLong("price")
                ));
            }return newList;
        
    }
    // Connection connection;

    // @Override
    // public int addProduct(Product product) {
        // String sql="INSERT INTO product(warehouse_id,product_name,product_description,quantity, price) VALUES(?,?,?,?,?)";
        // PreparedStatement ps= connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)
        //     ps.setInt(1, product.getWarehouseId());
        //     ps.setString(2, product.getProductName());
        //     ps.setString(3, product.getProductDescription());
        //     ps.setInt(4, product.getQuantity());
        //     ps.setLong(5, product.getPrice());

        //     ResultSet rs= ps.getGeneratedKeys();
        //     if(rs.next()){
        //         int id= rs.getInt(1);
        //         product.setProductId(id);
        //         return id;
        //     }
        //     return -1;
    // }

    // @Override
    // public Product getProductById(int productId) {
        // String sql= "SELECT * FROM product where product_id=?";
        // PreparedStatement ps= connection.prepareStatement(sql)
        //     ps.setInt(1, productId);
        //     ResultSet rs= ps.executeQuery();
        //     if(rs.next()){
        //         return new Product(
        //             rs.getInt("product_id"),
        //             rs.getInt("warehouse_id"),
        //             rs.getString("product_name"),
        //             rs.getString("product_description"),
        //             rs.getInt("quantity"),
        //             rs.getLong("price")

        //         );
        //     }return null;
    // }

    // @Override
    // public void updateProduct(Product product) {
        // String sql= "UPDATE product SET warehouse_id=?,product_name=?, product_description=?, quantity=?, price=? WHERE product_id=?";
        // PreparedStatement ps= connection.prepareStatement(sql)
        //     ps.setInt(1, product.getWarehouseId());
        //     ps.setString(2, product.getProductName());
        //     ps.setString(3, product.getProductDescription());
        //     ps.setInt(4, product.getQuantity());
        //     ps.setLong(5, product.getPrice());
        //     ps.setInt(6, product.getProductId());
        //     ps.executeUpdate();
    // }

    // @Override
    // public void deleteProduct(int productId) {
        // String sql= "DELETE FROM product where product_id=?";
        // PreparedStatement ps= connection.prepareStatement(sql)
        //     ps.setInt(1, productId);
        //     ps.executeUpdate();
    // }

    // @Override
    // public List<Product> getAllProducts() {
        // String sql="SELECT * FROM product";
        // List<Product> newList= new ArrayList<>();
        // PreparedStatement ps= connection.prepareStatement(sql)
        //     ResultSet rs= ps.executeQuery();
        //     while (rs.next()) {
        //         newList.add(new Product(
        //             rs.getInt("product_id"),
        //             rs.getInt("warehouse_id"),
        //             rs.getString("product_name"),
        //             rs.getString("product_description"),
        //             rs.getInt("quantity"),
        //             rs.getLong("price")
        //         ));
        //     }return newList;
    // }

}
