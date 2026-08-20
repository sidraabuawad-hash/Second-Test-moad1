import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;

public class Main {
    static void main(String[] args) {

        Customer customer1=new Customer("sidra","abuawad","sidra@gmail.com","Boqata",CustomerType.VIP,10.0);
        Customer customer2=new Customer("ahed","safadi","ahed@gmail.com","Boqata",CustomerType.REGULAR,null);
        Customer customer3=new Customer("sima","safadi","sima@gmail.com","Boqata",CustomerType.VIP,10.0);

        OrderItem item1=new OrderItem("milk",7.90);
        OrderItem item2=new OrderItem("chocolate",10.90);
        OrderItem item3=new OrderItem("chips",15.90);
        OrderItem item4=new OrderItem("banana",12.90);

        ArrayList<OrderItem> list1=new ArrayList<>();
         list1.add(item1);
         list1.add(item2);
        ArrayList<OrderItem> list2=new ArrayList<>();
         list2.add(item3);
         list1.add(item4);
         list1.add(item1);
        VIPOrder order1=new VIPOrder("sidra","Boqata",list1,customer1,PaymentType.CREDIT_CARD,new Date());

        System.out.println(order1.calculateTotalPrice());
        
    }
}