package DAO;

import JavaBean.OnlineOrder;
import JavaBean.OnlineOrderDetail;
import JavaBean.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class OnlineOrderDAO extends DAO {
    public ArrayList<OnlineOrder> getUnapprovedOrderList() throws SQLException, ClassNotFoundException {
        String sql = """
                    SELECT 
                        o.id, su.fullname, o.status, o.createdAt, o.description
                    FROM tblOnlineOrder o
                    JOIN tblCustomer c
                    ON o.tblCustomerId = c.id
                    JOIN tblSystemUser su
                    ON c.tblSystemUserId = su.id
                    WHERE o.status = 'pending';
                    """;

        try (Connection connection = con();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            ArrayList<OnlineOrder> onlineOrderList = new ArrayList<>();
            while (resultSet.next()) {
                OnlineOrder onlineOrder = new OnlineOrder();
                onlineOrder.setOrderId(resultSet.getInt("id"));
                onlineOrder.setCustomerName(resultSet.getString("fullname"));
                onlineOrder.setOrderStatus(resultSet.getString("status"));
                onlineOrder.setOrderDate(resultSet.getString("createdAt"));
                onlineOrder.setDescription(resultSet.getString("description"));
                onlineOrderList.add(onlineOrder);
            }
            return onlineOrderList;
        }
    }

    public ArrayList<OnlineOrderDetail> getOrderDetail(int orderID) throws SQLException, ClassNotFoundException {
        String sql = """
                SELECT p.name, d.quantity, p.cost 
                FROM tblOnlineOrder o 
                    JOIN tblOnlineOrderDetail d 
                        ON o.id = d.tblOnlineOrderId 
                    JOIN tblProduct p 
                        ON d.tblProductId = p.id 
                WHERE o.id = ?;
                """;
        try (Connection connection = con();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, orderID);
            ResultSet resultSet = preparedStatement.executeQuery();
            ArrayList<OnlineOrderDetail> onlineOrderDetails = new ArrayList<>();
            while (resultSet.next()) {
                OnlineOrderDetail onlineOrderDetail = new OnlineOrderDetail();
                onlineOrderDetail.setProductName(resultSet.getString("name"));
                onlineOrderDetail.setCost(resultSet.getInt("cost"));
                onlineOrderDetail.setQuantity(resultSet.getInt("quantity"));
                onlineOrderDetails.add(onlineOrderDetail);
            }
            return onlineOrderDetails;
        }
    }
}
