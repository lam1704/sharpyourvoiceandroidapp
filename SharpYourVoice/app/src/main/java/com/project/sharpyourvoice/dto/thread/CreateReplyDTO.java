package com.project.sharpyourvoice.dto.thread;

import com.google.gson.annotations.SerializedName;

public class CreateReplyDTO {

    @SerializedName("threadID")
    private int threadID;

    @SerializedName("userID")
    private String userID;

    @SerializedName("content")
    private String content;

    @SerializedName("parentReplyID")
    private int parentReplyID;

    @SerializedName("replyID")
    private Integer replyID;

    @SerializedName("createdDate")
    private String createdDate;

    public int getThreadID() {
        return threadID;
    }

    public void setThreadID(int threadID) {
        this.threadID = threadID;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getParentReplyID() {
        return parentReplyID;
    }

    public void setParentReplyID(int parentReplyID) {
        this.parentReplyID = parentReplyID;
    }

    public Integer getReplyID() {
        return replyID;
    }

    public void setReplyID(Integer replyID) {
        this.replyID = replyID;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }
}
