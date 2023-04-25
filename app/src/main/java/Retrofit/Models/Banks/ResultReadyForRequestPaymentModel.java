package Retrofit.Models.Banks;

import java.util.List;

import Retrofit.Models.Orders.OrderInfoPriceModel;

public class ResultReadyForRequestPaymentModel {

    private List<BankModel> listPayments;
    private OrderInfoPriceModel infoPrice;

    public List<BankModel> getListPayments() {
        return listPayments;
    }

    public void setListPayments(List<BankModel> listPayments) {
        this.listPayments = listPayments;
    }

    public OrderInfoPriceModel getInfoPrice() {
        return infoPrice;
    }

    public void setInfoPrice(OrderInfoPriceModel infoPrice) {
        this.infoPrice = infoPrice;
    }
}
