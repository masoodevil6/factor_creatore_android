package Retrofit.Models.Tickets;

import com.google.gson.annotations.SerializedName;

public class TicketModel {

    @SerializedName("id")
    private long id;
    @SerializedName("title")
    private String title;
    @SerializedName("status_id")
    private int status_id;
    @SerializedName("status_title")
    private String statusTitle;
    @SerializedName("created_at")
    private String createdAt;
    @SerializedName("text")
    private String text;
    @SerializedName("seen")
    private int seen;
    @SerializedName("is_admin")
    private boolean isAdmin;
    @SerializedName("category")
    private String category;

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

    public int getStatus_id() {
        return status_id;
    }

    public void setStatus_id(int status_id) {
        this.status_id = status_id;
    }

    public String getStatusTitle() {
        return statusTitle;
    }

    public void setStatusTitle(String statusTitle) {
        this.statusTitle = statusTitle;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getSeen() {
        return seen;
    }

    public void setSeen(int seen) {
        this.seen = seen;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
