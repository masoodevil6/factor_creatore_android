package Retrofit.Models;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ListResultRequestModel<T> {

    @SerializedName("data")
    private List<T> data;

    @SerializedName("current_page")
    private long currentPage;

    @SerializedName("per_page")
    private long PerPage;

    @SerializedName("total")
    private long total;

    @SerializedName("exist_next_page")
    private boolean existNextPage;

    public List<T> getData() {
        return data;
    }

    public void setData(List<T> data) {
        this.data = data;
    }

    public long getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(long currentPage) {
        this.currentPage = currentPage;
    }

    public long getPerPage() {
        return PerPage;
    }

    public void setPerPage(long perPage) {
        PerPage = perPage;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public boolean isExistNextPage() {
        return existNextPage;
    }

    public void setExistNextPage(boolean existNextPage) {
        this.existNextPage = existNextPage;
    }
}
