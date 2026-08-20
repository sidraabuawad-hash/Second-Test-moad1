import java.util.ArrayList;
import java.util.Date;

public class VIPOrder extends OrdersAbstract{

    public VIPOrder( String name, String deliveryAddress, ArrayList<OrderItem> items, Customer orderCustomer, PaymentType paymentType, Date orderDate) {
        super( name, deliveryAddress, items, orderCustomer, paymentType, orderDate);
    }

    @Override
    public Double calculateTotalPrice(){
        Double totalPrice=super.calculateTotalPrice();

        if(getOrderCustomer().getCustomerType() == CustomerType.VIP){
            Double discountAmount = totalPrice * getOrderCustomer().getCustomerDiscount()/100;
            Double finalPrice = totalPrice-discountAmount;
            return finalPrice;
        }
        throw new IllegalArgumentException("Error");
    }
}
