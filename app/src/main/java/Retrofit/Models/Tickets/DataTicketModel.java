package Retrofit.Models.Tickets;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class DataTicketModel {

    @SerializedName("categories")
    private List<TicketCategoryModel> categories;
    @SerializedName("category_id")
    private long categoryId;
    @SerializedName("ticket_title")
    private String ticketTitle;
    @SerializedName("fullName")
    private String fullName;

    public List<TicketCategoryModel> getCategories() {
        return categories;
    }

    public void setCategories(List<TicketCategoryModel> categories) {
        this.categories = categories;
    }

    public long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(long categoryId) {
        this.categoryId = categoryId;
    }

    public String getTicketTitle() {
        return ticketTitle;
    }

    public void setTicketTitle(String ticketTitle) {
        this.ticketTitle = ticketTitle;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}
