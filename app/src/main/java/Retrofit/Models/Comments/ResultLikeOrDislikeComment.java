package Retrofit.Models.Comments;

import com.google.gson.annotations.SerializedName;

public class ResultLikeOrDislikeComment {

    @SerializedName("like_or_dislike")
    private int likeOrDislike;
    @SerializedName("count")
    private long count;

    public int getLikeOrDislike() {
        return likeOrDislike;
    }

    public void setLikeOrDislike(int likeOrDislike) {
        this.likeOrDislike = likeOrDislike;
    }

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }
}
