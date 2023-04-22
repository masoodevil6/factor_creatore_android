package Retrofit.Models.Orders;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class OrderModel {

    private long id;
    @SerializedName("res_num")
    private String resNum;
    @SerializedName("code_off")
    private String codeCff;
    @SerializedName("code_price")
    private long codePrice;
    @SerializedName("real_price")
    private long realPrice;
    @SerializedName("off_price")
    private long offPrice;
    @SerializedName("total_Price")
    private long totalPrice;
    @SerializedName("is_finish")
    private boolean isFinish;
    @SerializedName("description_finish")
    private String descriptionFinish;
    @SerializedName("user_id")
    private long userId;
    @SerializedName("created_at")
    private String createdAt;
    @SerializedName("updated_at")
    private String updatedAt;
    @SerializedName("order_baskets")
    private List<OrderBasketModel> orderBaskets;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getResNum() {
        return resNum;
    }

    public void setResNum(String resNum) {
        this.resNum = resNum;
    }

    public String getCodeCff() {
        return codeCff;
    }

    public void setCodeCff(String codeCff) {
        this.codeCff = codeCff;
    }

    public long getCodePrice() {
        return codePrice;
    }

    public void setCodePrice(long codePrice) {
        this.codePrice = codePrice;
    }

    public long getRealPrice() {
        return realPrice;
    }

    public void setRealPrice(long realPrice) {
        this.realPrice = realPrice;
    }

    public long getOffPrice() {
        return offPrice;
    }

    public void setOffPrice(long offPrice) {
        this.offPrice = offPrice;
    }

    public long getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(long totalPrice) {
        this.totalPrice = totalPrice;
    }

    public boolean isFinish() {
        return isFinish;
    }

    public void setFinish(boolean finish) {
        isFinish = finish;
    }

    public String getDescriptionFinish() {
        return descriptionFinish;
    }

    public void setDescriptionFinish(String descriptionFinish) {
        this.descriptionFinish = descriptionFinish;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<OrderBasketModel> getOrderBaskets() {
        return orderBaskets;
    }

    public void setOrderBaskets(List<OrderBasketModel> orderBaskets) {
        this.orderBaskets = orderBaskets;
    }
}
