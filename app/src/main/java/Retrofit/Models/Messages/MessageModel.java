package Retrofit.Models.Messages;

public class MessageModel {

    private long id;
    private String title;
    private String text;
    private int visit;
    private long user_id;
    private String created_at;
    private String updated_at;
    private String persian_created_at;
    private String visit_text;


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

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getVisit() {
        return visit;
    }

    public void setVisit(int visit) {
        this.visit = visit;
    }

    public long getUser_id() {
        return user_id;
    }

    public void setUser_id(long user_id) {
        this.user_id = user_id;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(String updated_at) {
        this.updated_at = updated_at;
    }

    public String getPersian_created_at() {
        return persian_created_at;
    }

    public void setPersian_created_at(String persian_created_at) {
        this.persian_created_at = persian_created_at;
    }

    public String getVisit_text() {
        return visit_text;
    }

    public void setVisit_text(String visit_text) {
        this.visit_text = visit_text;
    }
}
