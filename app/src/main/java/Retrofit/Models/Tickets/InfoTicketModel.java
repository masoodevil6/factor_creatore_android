package Retrofit.Models.Tickets;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class InfoTicketModel {

    @SerializedName("parent")
    private TicketModel parent;
    @SerializedName("children")
    private List<TicketModel> children;

    public TicketModel getParent() {
        return parent;
    }

    public void setParent(TicketModel parent) {
        this.parent = parent;
    }

    public List<TicketModel> getChildren() {
        return children;
    }

    public void setChildren(List<TicketModel> children) {
        this.children = children;
    }
}
