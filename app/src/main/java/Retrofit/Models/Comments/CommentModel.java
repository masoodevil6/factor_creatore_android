package Retrofit.Models.Comments;

import com.google.gson.annotations.SerializedName;

public class CommentModel {

    @SerializedName("id")
    private long id;
    @SerializedName("body")
    private String body;
    @SerializedName("seen")
    private int seen;
    @SerializedName("approved")
    private int approved;
    @SerializedName("approved_title")
    private String approvedTitle;
    @SerializedName("status")
    private int status;
    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("count_like")
    private long countLike;

    @SerializedName("like_or_dislike")
    private long likeOrDislike;

    @SerializedName("user_full_name")
    private String userFullName;

    @SerializedName("answer_exist")
    private boolean answerExist;
    @SerializedName("answer_body")
    private String answerBody;
    @SerializedName("answer_created_at")
    private String answerCreatedAt;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public int getSeen() {
        return seen;
    }

    public void setSeen(int seen) {
        this.seen = seen;
    }

    public int getApproved() {
        return approved;
    }

    public void setApproved(int approved) {
        this.approved = approved;
    }

    public String getApprovedTitle() {
        return approvedTitle;
    }

    public void setApprovedTitle(String approvedTitle) {
        this.approvedTitle = approvedTitle;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public long getCountLike() {
        return countLike;
    }

    public void setCountLike(long countLike) {
        this.countLike = countLike;
    }


    public long getLikeOrDislike() {
        return likeOrDislike;
    }

    public void setLikeOrDislike(long likeOrDislike) {
        this.likeOrDislike = likeOrDislike;
    }

    public String getUserFullName() {
        return userFullName;
    }

    public void setUserFullName(String userFullName) {
        this.userFullName = userFullName;
    }

    public boolean isAnswerExist() {
        return answerExist;
    }

    public void setAnswerExist(boolean answerExist) {
        this.answerExist = answerExist;
    }

    public String getAnswerBody() {
        return answerBody;
    }

    public void setAnswerBody(String answerBody) {
        this.answerBody = answerBody;
    }

    public String getAnswerCreatedAt() {
        return answerCreatedAt;
    }

    public void setAnswerCreatedAt(String answerCreatedAt) {
        this.answerCreatedAt = answerCreatedAt;
    }
}
