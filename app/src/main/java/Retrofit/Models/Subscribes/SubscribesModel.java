package Retrofit.Models.Subscribes;

import com.google.gson.annotations.SerializedName;

import java.util.List;

import Public.Variables;
import Retrofit.Models.CategoryAndForm.Forms.FormModel;
import Retrofit.Models.CategoryAndForm.Forms.FormSelectedModel;

public class SubscribesModel {

    @SerializedName("id")
    private long id;
    @SerializedName("title")
    private String title;

    @SerializedName("description")
    private String Description;
    @SerializedName("description_html")
    private String DescriptionHtml;

    @SerializedName("slug")
    private String Slug;

    @SerializedName("duration")
    private long duration;
    @SerializedName("duration_text")
    private String DurationText;

    @SerializedName("real_price")
    private long RealPrice;
    @SerializedName("real_price_text")
    private String RealPriceText;

    @SerializedName("off_price")
    private long OffPrice;
    @SerializedName("off_price_text")
    private String OffPriceText;

    @SerializedName("total_price")
    private long TotalPrice;
    @SerializedName("total_price_text")
    private String TotalPriceText;

    @SerializedName("time_set")
    private String TimeStart;
    @SerializedName("time_set_text")
    private String TimeSetText;

    @SerializedName("time_end")
    private String TimeEnd;
    @SerializedName("time_end_text")
    private String TimeEndText;

    @SerializedName("start_to_now")
    private long StartToNow;
    @SerializedName("now_to_end")
    private long NowToEnd;
    @SerializedName("start_to_end")
    private long StartToEnd;

    @SerializedName("active")
    private boolean active;

    @SerializedName("existInBasket")
    private boolean existInBasket;

    @SerializedName("forms")
    private List<FormSelectedModel> forms;




    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public String getDescriptionHtml() {
        return DescriptionHtml;
    }

    public void setDescriptionHtml(String descriptionHtml) {
        DescriptionHtml = descriptionHtml;
    }

    public String getSlug() {
        return Slug;
    }

    public void setSlug(String slug) {
        Slug = slug;
    }

    public long getDuration() {
        return duration;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public String getDurationText() {
        return DurationText;
    }

    public void setDurationText(String durationText) {
        DurationText = durationText;
    }

    public long getRealPrice() {
        return RealPrice;
    }

    public void setRealPrice(long realPrice) {
        RealPrice = realPrice;
    }

    public String getRealPriceText() {
        return RealPriceText;
    }

    public void setRealPriceText(String realPriceText) {
        RealPriceText = realPriceText;
    }

    public long getOffPrice() {
        return OffPrice;
    }

    public void setOffPrice(long offPrice) {
        OffPrice = offPrice;
    }

    public String getOffPriceText() {
        return OffPriceText;
    }

    public void setOffPriceText(String offPriceText) {
        OffPriceText = offPriceText;
    }

    public long getTotalPrice() {
        return TotalPrice;
    }

    public void setTotalPrice(long totalPrice) {
        TotalPrice = totalPrice;
    }

    public String getTotalPriceText() {
        return TotalPriceText;
    }

    public void setTotalPriceText(String totalPriceText) {
        TotalPriceText = totalPriceText;
    }

    public String getTimeStart() {
        return TimeStart;
    }

    public void setTimeStart(String timeStart) {
        TimeStart = timeStart;
    }

    public String getTimeSetText() {
        return TimeSetText;
    }

    public void setTimeSetText(String timeSetText) {
        TimeSetText = timeSetText;
    }

    public String getTimeEnd() {
        return TimeEnd;
    }

    public void setTimeEnd(String timeEnd) {
        TimeEnd = timeEnd;
    }

    public String getTimeEndText() {
        return TimeEndText;
    }

    public void setTimeEndText(String timeEndText) {
        TimeEndText = timeEndText;
    }

    public long getStartToNow() {
        return StartToNow;
    }

    public void setStartToNow(long startToNow) {
        StartToNow = startToNow;
    }

    public long getNowToEnd() {
        return NowToEnd;
    }

    public void setNowToEnd(long nowToEnd) {
        NowToEnd = nowToEnd;
    }

    public long getStartToEnd() {
        return StartToEnd;
    }

    public void setStartToEnd(long startToEnd) {
        StartToEnd = startToEnd;
    }

    public boolean getActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isExistInBasket() {
        return existInBasket;
    }

    public void setExistInBasket(boolean existInBasket) {
        this.existInBasket = existInBasket;
    }

    public String getStartToNowText()
    {
        return getStartToNow() + " روز";
    }
    public String getNowToEndText()
    {
        return getNowToEnd() + " روز";
    }
    public String getStartToEndText()
    {
        return  getStartToEnd() + " روز";
    }

    public double getPercentActive() {
        return Math.floor((getNowToEnd()* 100 / getStartToEnd()) );
    }

    public String getUrlSubscribeWithSlug()
    {
        return Variables.WebSubscribeInfoApps + getSlug();
    }

    public List<FormSelectedModel> getForms() {
        return forms;
    }

    public void setForms(List<FormSelectedModel> forms) {
        this.forms = forms;
    }
}
