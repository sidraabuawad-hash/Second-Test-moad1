import java.util.ArrayList;
import java.util.HashMap;

public class Customer {

    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private String deliveryAddress;
    private CustomerType customerType;
    private Double customerDiscount;
    private ArrayList<OrderItem>favoriteItems=new ArrayList<>();
    private Gift gift;
    private static Integer idCount=0;

    public Customer( String firstName, String lastName, String email, String deliveryAddress, CustomerType customerType,Double customerDiscount) {
        this.id = idCount;
        idCount++;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.deliveryAddress = deliveryAddress;
        this.customerType = customerType;
        this.customerDiscount=customerDiscount;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public void setCustomerType(CustomerType customerType) {
        this.customerType = customerType;
    }

    public Double getCustomerDiscount() {
        return customerDiscount;
    }

    public void setCustomerDiscount(Double customerDiscount) {
        this.customerDiscount = customerDiscount;
    }

    public ArrayList<OrderItem> getFavoriteItems() {
        return favoriteItems;
    }

    public void setFavoriteItems(ArrayList<OrderItem> favoriteItems) {
        this.favoriteItems = favoriteItems;
    }

    public Gift getGift() {
        return gift;
    }

    public void setGift(Gift gift) {
        this.gift = gift;
    }

    public Boolean isFavorite(OrderItem item){
        for (OrderItem orderItem:this.getFavoriteItems()){
            if (orderItem.getItemName().equals(item.getItemName())){
                return true;
            }
        }
        return false;
    }

    public ArrayList<OrderItem> addAFavoriteItems(ArrayList<OrderItem> newItem){
        for (OrderItem orderItem:newItem){
            if (!isFavorite(orderItem)){
                this.favoriteItems.add(orderItem);
            }

        }
        return getFavoriteItems();
    }

    public ArrayList<OrderItem> addToFavoriteList(OrderItem item){
        if (!isFavorite(item)){
            this.favoriteItems.add(item);
        }
        return getFavoriteItems();
    }

    public ArrayList<OrderItem> removeFromFavoriteList(OrderItem item){
        for (OrderItem orderItem:this.getFavoriteItems()){
            if (orderItem.getItemName().equals(item.getItemName())){
                this.favoriteItems.remove(item);
            }
        }
        return getFavoriteItems();
    }


    public void takeGift(Gift gift){
        this.gift=gift;
    }

    public void openGift(){
        gift.openGift();
    }

}
