package Retrofit.Models.CategoryAndForm.InfoForm;

import com.google.gson.annotations.SerializedName;

public class InfoFormPageModel {

    @SerializedName("orientation")
    private String orientation;

    @SerializedName("size")
    private InfoFormPageSizeModel size;

    @SerializedName("num")
    private int numInPage;

    public String getOrientation() {
        return orientation;
    }

    public void setOrientation(String orientation) {
        this.orientation = orientation;
    }

    public InfoFormPageSizeModel getSize() {
        return size;
    }

    public void setSize(InfoFormPageSizeModel size) {
        this.size = size;
    }

    public int getNumInPage() {
        return numInPage;
    }

    public void setNumInPage(int numInPage) {
        this.numInPage = numInPage;
    }


    public String getNumInPageUnit()
    {
        return getNumInPage() + " عدد";
    }

    public String getTitleItemPage(){
        return getSize().getName() + " - [ "+ getSize().getSize() + " ] ";
    }
}
