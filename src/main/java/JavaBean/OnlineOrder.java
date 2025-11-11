package JavaBean;

public class OnlineOrder {
    private int orderId;
    private String orderDate;
    private String orderStatus;
    private String description;
    private String customerName;
    private int warehouseStaff;
    private int deliveryStaff;

    public int getOrderId() {
        return orderId;
    }
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
    public String getOrderDate() {
        return orderDate;
    }
    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }
    public String getOrderStatus() {
        return orderStatus;
    }
    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    public int getWarehouseStaff() {
        return warehouseStaff;
    }
    public void setWarehouseStaff(int warehouseStaff) {
        this.warehouseStaff = warehouseStaff;
    }
    public int getDeliveryStaff() {
        return deliveryStaff;
    }
    public void setDeliveryStaff(int deliveryStaff) {
        this.deliveryStaff = deliveryStaff;
    }
}
