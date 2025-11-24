package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

import JavaBean.Product;


public class ProductDAO extends DAO{

    public ProductDAO() {
        super();
    }

    public ArrayList<Product> getProductByName(String productName) throws SQLException, ClassNotFoundException {
        String sql_statement = "SELECT * FROM tblproduct WHERE name LIKE CONCAT('%', ?,'%')";

        try (Connection connection = con();
             PreparedStatement preparedStatement = connection.prepareStatement(sql_statement)) {
            preparedStatement.setString(1, productName);
            ResultSet resultSet = preparedStatement.executeQuery();
            ArrayList<Product> products = new ArrayList<>();
            while (resultSet.next()) {
                Product product = new Product();
                product.setId(resultSet.getInt("id"));
                product.setName(resultSet.getString("name"));
                product.setPrice(resultSet.getFloat("cost"));
                product.setAmountStored(resultSet.getInt("amountStored"));
                product.setDescription(resultSet.getString("description"));
//                product.setImg_url(resultSet.getString("img_url"));
                products.add(product);
            }
            return products;
        }
    }

    public Product getProductDetail(int id) throws SQLException, ClassNotFoundException {
        String sql_statement = "SELECT * FROM tblproduct WHERE id = ?";

        try (Connection connection = con();
        PreparedStatement preparedStatement = connection.prepareStatement(sql_statement)) {
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            Product product = new Product();
            while (resultSet.next()) {
                product.setId(resultSet.getInt("id"));
                product.setName(resultSet.getString("name"));
                product.setPrice(resultSet.getFloat("cost"));
                product.setAmountStored(resultSet.getInt("amountStored"));
                product.setDescription(resultSet.getString("description"));
//                product.setImg_url(resultSet.getString("img_url"));
            }
            return product;
        }
    }

    public ArrayList<Product> getAllProducts() throws SQLException, ClassNotFoundException {
        String sql_statement = "SELECT * FROM tblproduct";

        try (Connection connection = con();
             PreparedStatement preparedStatement = connection.prepareStatement(sql_statement)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            ArrayList<Product> products = new ArrayList<>();
            while (resultSet.next()) {
                Product product = new Product();
                product.setId(resultSet.getInt("id"));
                product.setName(resultSet.getString("name"));
                product.setPrice(resultSet.getFloat("cost"));
                product.setAmountStored(resultSet.getInt("amountStored"));
                product.setDescription(resultSet.getString("description"));
//                product.setImg_url(resultSet.getString("img_url"));
                products.add(product);
            }
            return products;
        }
    }
}
