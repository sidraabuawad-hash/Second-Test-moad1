import java.util.ArrayList;
import java.util.Date;

public class RegularOrder extends OrdersAbstract{

    public RegularOrder( String name, String deliveryAddress, ArrayList<OrderItem> items, Customer orderCustomer, PaymentType paymentType, Date orderDate) {
        super( name, deliveryAddress, items, orderCustomer, paymentType, orderDate);
    }

    @Override
    public Double calculateTotalPrice(){
        return super.calculateTotalPrice();
    }
}
