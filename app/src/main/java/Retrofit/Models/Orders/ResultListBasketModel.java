package Retrofit.Models.Orders;

import java.util.List;

public class ResultListBasketModel {

    private List<OrderBasketModel> listBasket;
    private OrderInfoPriceModel infoPrice;

    public List<OrderBasketModel> getListBasket() {
        return listBasket;
    }

    public void setListBasket(List<OrderBasketModel> listBasket) {
        this.listBasket = listBasket;
    }

    public OrderInfoPriceModel getInfoPrice() {
        return infoPrice;
    }

    public void setInfoPrice(OrderInfoPriceModel infoPrice) {
        this.infoPrice = infoPrice;
    }
}
