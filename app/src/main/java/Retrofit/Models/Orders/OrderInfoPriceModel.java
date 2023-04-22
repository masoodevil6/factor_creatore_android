package Retrofit.Models.Orders;

public class OrderInfoPriceModel {

    private int realPrice;
    private String realPriceText;
    private int offPrice;
    private String offPriceText;
    private int totalPrice;
    private String totalPriceText;
    private boolean isEmptyBasket;

    public int getRealPrice() {
        return realPrice;
    }

    public void setRealPrice(int realPrice) {
        this.realPrice = realPrice;
    }

    public String getRealPriceText() {
        return realPriceText;
    }

    public void setRealPriceText(String realPriceText) {
        this.realPriceText = realPriceText;
    }

    public int getOffPrice() {
        return offPrice;
    }

    public void setOffPrice(int offPrice) {
        this.offPrice = offPrice;
    }

    public String getOffPriceText() {
        return offPriceText;
    }

    public void setOffPriceText(String offPriceText) {
        this.offPriceText = offPriceText;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getTotalPriceText() {
        return totalPriceText;
    }

    public void setTotalPriceText(String totalPriceText) {
        this.totalPriceText = totalPriceText;
    }

    public boolean isEmptyBasket() {
        return isEmptyBasket;
    }

    public void setEmptyBasket(boolean emptyBasket) {
        isEmptyBasket = emptyBasket;
    }
}
