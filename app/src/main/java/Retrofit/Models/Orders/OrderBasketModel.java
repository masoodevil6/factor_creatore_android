package Retrofit.Models.Orders;

import java.util.List;

public class OrderBasketModel {

    private int itemId;
    private String itemName;
    private List<OrderBasketDescriptionModel> itemDescription;
    private int itemOrderId;
    private int itemOffPrice;
    private String itemOffPriceText;
    private String itemOffPriceTextPass;
    private int itemPrice;
    private String itemPriceText;
    private String itemPriceTextPass;
    private int itemTotalPrice;
    private String itemTotalPriceText;
    private String itemTotalPriceTextPass;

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

    public List<OrderBasketDescriptionModel> getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(List<OrderBasketDescriptionModel> itemDescription) {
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

    public String getItemOffPriceTextPass() {
        return itemOffPriceTextPass;
    }

    public void setItemOffPriceTextPass(String itemOffPriceTextPass) {
        this.itemOffPriceTextPass = itemOffPriceTextPass;
    }

    public int getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(int itemPrice) {
        this.itemPrice = itemPrice;
    }

    public String getItemPriceText() {
        return itemPriceText;
    }

    public void setItemPriceText(String itemPriceText) {
        this.itemPriceText = itemPriceText;
    }

    public String getItemPriceTextPass() {
        return itemPriceTextPass;
    }

    public void setItemPriceTextPass(String itemPriceTextPass) {
        this.itemPriceTextPass = itemPriceTextPass;
    }

    public int getItemTotalPrice() {
        return itemTotalPrice;
    }

    public void setItemTotalPrice(int itemTotalPrice) {
        this.itemTotalPrice = itemTotalPrice;
    }

    public String getItemTotalPriceText() {
        return itemTotalPriceText;
    }

    public void setItemTotalPriceText(String itemTotalPriceText) {
        this.itemTotalPriceText = itemTotalPriceText;
    }

    public String getItemTotalPriceTextPass() {
        return itemTotalPriceTextPass;
    }

    public void setItemTotalPriceTextPass(String itemTotalPriceTextPass) {
        this.itemTotalPriceTextPass = itemTotalPriceTextPass;
    }
}
