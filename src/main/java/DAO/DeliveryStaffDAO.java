package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DeliveryStaffDAO extends DAO {
    public ArrayList<String> getDeliveryStaffList() throws Exception {
        ArrayList<String> deliveryStaffList = new ArrayList<>();
        String sql = """
                SELECT u.fullname FROM tblsystemuser u
                JOIN tbldeliverystaff d
                ON u.id = d.id
                """;
        try (Connection connection = con();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                deliveryStaffList.add(resultSet.getString("fullname"));
            }
        }
        return deliveryStaffList;
    }

    public void setDeliveryStaffOnOrder(int orderId, String DeliveryStaff) throws Exception {
        String sql = """
                UPDATE tblonlineorder
                SET deliveryStaffid = (SELECT id FROM tblSystemUser WHERE fullname = ?)
                WHERE id = ?
        """;
        try (Connection connection = con();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, DeliveryStaff);
            preparedStatement.setInt(2, orderId);
            preparedStatement.executeUpdate();
        }
    }

    public void setOrderStatus(int orderId, String status) throws Exception {
        String sql = "UPDATE tblonlineorder SET status = ? WHERE id = ?";
        try (Connection connection = con();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, status);
            preparedStatement.setInt(2, orderId);
            preparedStatement.executeUpdate();
        }
    }
}
