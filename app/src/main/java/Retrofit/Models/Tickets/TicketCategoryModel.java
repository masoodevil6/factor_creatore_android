package Retrofit.Models.Tickets;

import com.google.gson.annotations.SerializedName;

public class TicketCategoryModel {

    @SerializedName("id")
    private long id;
    @SerializedName("title")
    private String title;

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
}
