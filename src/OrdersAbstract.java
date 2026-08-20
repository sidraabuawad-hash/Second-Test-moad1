import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

abstract public class OrdersAbstract {

    private Integer id;
    private String name;
    private String deliveryAddress;
    private ArrayList<OrderItem> items;
    private Customer orderCustomer;
    private Double totalPrice;
    private PaymentType paymentType;
    private Date orderDate;
    private static Integer idCount=0;

    public OrdersAbstract( String name, String deliveryAddress, ArrayList<OrderItem> items, Customer orderCustomer, PaymentType paymentType, Date orderDate) {

        this.id=idCount;
        idCount++;
        this.name = name;
        this.deliveryAddress = deliveryAddress;
        this.items = items;
        this.orderCustomer = orderCustomer;
        orderCustomer.addAFavoriteItems(items);
        this.totalPrice = calculateTotalPrice();
        this.paymentType = paymentType;
        this.orderDate = orderDate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public void setItems(ArrayList<OrderItem> items) {
        this.items = items;
    }

    public Customer getOrderCustomer() {
        return orderCustomer;
    }

    public void setOrderCustomer(Customer orderCustomer) {
        this.orderCustomer = orderCustomer;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }



    public Double calculateTotalPrice(){
        Double totlePrice=0.0;
        for (OrderItem item : this.getItems()){
            totlePrice+=item.getItemPrice();
        }
        return totlePrice;
    }

}