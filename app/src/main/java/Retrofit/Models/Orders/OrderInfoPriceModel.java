package Retrofit.Models.Orders;

public class OrderInfoPriceModel {

    private long realPrice;
    private String realPriceText;
    private long offPrice;
    private String offPriceText;
    private long totalPrice;
    private String totalPriceText;
    private boolean isEmptyBasket;

    public long getRealPrice() {
        return realPrice;
    }

    public void setRealPrice(long realPrice) {
        this.realPrice = realPrice;
    }

    public String getRealPriceText() {
        return realPriceText;
    }

    public void setRealPriceText(String realPriceText) {
        this.realPriceText = realPriceText;
    }

    public long getOffPrice() {
        return offPrice;
    }

    public void setOffPrice(long offPrice) {
        this.offPrice = offPrice;
    }

    public String getOffPriceText() {
        return offPriceText;
    }

    public void setOffPriceText(String offPriceText) {
        this.offPriceText = offPriceText;
    }

    public long getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(long totalPrice) {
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
