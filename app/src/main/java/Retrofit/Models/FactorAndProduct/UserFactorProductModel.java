package Retrofit.Models.FactorAndProduct;

import com.google.gson.annotations.SerializedName;

public class UserFactorProductModel {

    @SerializedName("id")
    private long id;
    @SerializedName("name")
    private String name;
    @SerializedName("num")
    private double num;
    @SerializedName("price")
    private long price;
    @SerializedName("off")
    private long off;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getNum() {
        return num;
    }

    public void setNum(double num) {
        this.num = num;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public long getOff() {
        return off;
    }

    public void setOff(long off) {
        this.off = off;
    }
}
