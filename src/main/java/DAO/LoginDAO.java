package DAO;

import JavaBean.Customer;

import java.sql.*;

public class LoginDAO extends DAO {

    public LoginDAO() {
        super();
    }

    public String validate(Customer customer) throws SQLException, ClassNotFoundException {

        String sql_statement = "SELECT * FROM tblsystemuser WHERE username = ? AND password = ?";

        try (Connection connection = con();
             PreparedStatement preparedStatement = connection.prepareStatement(sql_statement)) {
            preparedStatement.setString(1, customer.getUsername());
            preparedStatement.setString(2, customer.getPassword());

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getString("role");
            } else return "";
        }
    }
}
