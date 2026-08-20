public class OrderItem {

    private Integer id;
    private String itemName;
    private Double itemPrice;
    private static Integer idCount=0;

    public OrderItem( String itemName, Double itemPrice) {
        this.id = idCount;
        idCount++;
        this.itemName = itemName;
        this.itemPrice = itemPrice;
    }

    public Integer getId() {return id;}

    public void setId(Integer id) {
        this.id = id;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Double getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(Double itemPrice) {
        this.itemPrice = itemPrice;
    }
}
