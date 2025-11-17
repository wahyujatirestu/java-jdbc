package com.mandiri.repository;

import com.mandiri.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    private final Connection connection;

    public ProductRepository(Connection connection) {
        this.connection = connection;
    }

//    List<Product> dataProduct = new ArrayList<>();
//
//    public List<Product> getAll() throws SQLException {
//        Statement statement = connection.createStatement();
//        String query = "SELECT * FROM mst_product";
//        ResultSet resultSet = statement.executeQuery(query);
//        while (resultSet.next()) {
//            Integer productId = resultSet.getInt("id");
//            String productName = resultSet.getString("name");
//            Integer price = resultSet.getInt("price");
//            Integer stock = resultSet.getInt("stock");
//            dataProduct.add(new Product(productId, price, stock, productName));
////            System.out.println("Produk " + productName + " harganya : " + price);
//        }
//        statement.close();
//
//        return dataProduct;
//    }
//
//    public Product getById(Integer id) throws SQLException {
//        Statement statement = connection.createStatement();
//        String query = "SELECT * FROM mst_product WHERE id ="+id;
//        ResultSet resultSet = statement.executeQuery(query);
//
//        resultSet.next();
//        Integer productId = resultSet.getInt("id");
//        String productName = resultSet.getString("name");
//        Integer price = resultSet.getInt("price");
//        Integer stock = resultSet.getInt("stock");
//
//        Product product = new Product(productId, price, stock, productName);
//        return product;
//    }
//
//    public void createNew(Product product) throws SQLException {
//
//        String queryInsert = "INSERT INTO mst_product (id, name, price, stock, store_id) VALUES ('"+ product.getProductId()+"', '"+ product.getProductName()+"', '"+ product.getProductPrice()+"', '"+ product.getStock()+"', '"+ product.getStore_id()+"')";
//
//        Statement statement = connection.createStatement();
//        String row = String.valueOf(statement.executeUpdate(queryInsert));
//        System.out.println(row + "berhasil ditambahkan");
//    }
//
//    public void delete(Integer idProduct) throws SQLException {
//        String queryDelete = "DELETE FROM mst_product WHERE id ="+idProduct;
//        Statement statement = connection.createStatement();
//        statement.executeUpdate(queryDelete);
//    }
//
//    public void update(Product product, Integer id1) throws SQLException {
//        String queryUpdate = "UPDATE mst_product SET name = '"+ product.getProductName()+"', price = '"+product.getProductPrice()+"', stock = '"+ product.getStock()+"' WHERE id = "+id1;
//
//        Statement statement = connection.createStatement();
//        statement.executeUpdate(queryUpdate);
//    }

    public List<Product> getAll() {
        String query = "SELECT * FROM mst_product";
        List<Product> dataProduct = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(query);
             ResultSet resultSet = ps.executeQuery()) {
            while (resultSet.next()) {
                Product p = new Product(
                       resultSet.getInt("id"),
                        resultSet.getInt("price"),
                        resultSet.getInt("stock"),
                        resultSet.getString("name")
                );
                dataProduct.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return dataProduct;
    }

    public Product getById(Integer id) {
        String query = "SELECT * FROM mst_product WHERE id = ?";
        try(PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, id);
            try(ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Product(
                            rs.getInt("id"),
                            rs.getInt("price"),
                            rs.getInt("stock"),
                            rs.getString("name")
                    );
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    public void createNewData(Product product) {
        String query = "INSERT INTO mst_product (id, name, price, stock, store_id) VALUES (?, ?, ?, ?, ?)";
        try(PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, product.getProductId());
            ps.setString(2, product.getProductName());
            ps.setInt(3, product.getProductPrice());
            ps.setInt(4, product.getStock());
            ps.setInt(5, product.getStore_id());
            ps.executeUpdate();
            System.out.println("Created successfully");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void updateData(Product product, Integer id){
        String query = "UPDATE mst_product SET name = ?, price = ?, stock = ? WHERE id = ?";
        try(PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, product.getProductName());
            ps.setInt(2, product.getProductPrice());
            ps.setInt(3, product.getStock());
            ps.setInt(4, id);
            ps.executeUpdate();

            System.out.println("Data updated successfully");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean deleteData(Integer id){
        String query = "DELETE FROM mst_product WHERE id = ?";
        try(PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
