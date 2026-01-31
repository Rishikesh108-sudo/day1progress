package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.edutech.progressive.entity.Supplier;

public class SupplierDAOImpl implements SupplierDAO{
    Connection connection;

    public SupplierDAOImpl() {
        this.connection = connection;
    }

    @Override
    public int addSupplier(Supplier supplier) throws SQLException {
        String sql="INSERT INTO (supplier_name,email,username,password, phone, address, role) VALUES(?,?,?,?,?,?,?)";
        PreparedStatement ps= connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, supplier.getSupplierName());
            ps.setString(2, supplier.getEmail());
            ps.setString(3, supplier.getUsername());
            ps.setString(4, supplier.getPassword());
            ps.setString(5, supplier.getPhone());
            ps.setString(6, supplier.getAddress());
            ps.setString(7, supplier.getRole());

            ResultSet rs= ps.getGeneratedKeys();
            if(rs.next()){
                int id= rs.getInt(1);
                supplier.setSupplierId(id);
                return id;
            }
            return -1;
    }

 @Override
    public Supplier getSupplierById(int supplierId) throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getSupplierById'");
    }

    @Override
    public void updateSupplier(Supplier supplier) throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateSupplier'");
    }

    @Override
    public void deleteSupplier(int supplierId) throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteSupplier'");
    }

    @Override
    public List<Supplier> getAllSuppliers() throws SQLException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAllSuppliers'");
    }
}
