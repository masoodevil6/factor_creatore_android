package Retrofit.Models.Orders;

public class OrderBasketModel {

    private int itemId;
    private String itemName;
    private OrderBasketDescriptionModel itemDescription;
    private int itemOrderId;
    private int itemOffPrice;
    private String itemOffPriceText;
    private int itemPrice;
    private String itemPriceTextPass;

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public OrderBasketDescriptionModel getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(OrderBasketDescriptionModel itemDescription) {
        this.itemDescription = itemDescription;
    }

    public int getItemOrderId() {
        return itemOrderId;
    }

    public void setItemOrderId(int itemOrderId) {
        this.itemOrderId = itemOrderId;
    }

    public int getItemOffPrice() {
        return itemOffPrice;
    }

    public void setItemOffPrice(int itemOffPrice) {
        this.itemOffPrice = itemOffPrice;
    }

    public String getItemOffPriceText() {
        return itemOffPriceText;
    }

    public void setItemOffPriceText(String itemOffPriceText) {
        this.itemOffPriceText = itemOffPriceText;
    }

    public int getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(int itemPrice) {
        this.itemPrice = itemPrice;
    }

    public String getItemPriceTextPass() {
        return itemPriceTextPass;
    }

    public void setItemPriceTextPass(String itemPriceTextPass) {
        this.itemPriceTextPass = itemPriceTextPass;
    }
}
