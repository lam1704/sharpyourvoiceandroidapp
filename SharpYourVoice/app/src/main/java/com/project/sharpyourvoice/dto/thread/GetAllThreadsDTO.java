package com.project.sharpyourvoice.dto.thread;

import com.google.gson.annotations.SerializedName;

public class GetAllThreadsDTO {

    @SerializedName("threadID")
    private int threadID;

    @SerializedName("userID")
    private String userID; // Guid

    @SerializedName("title")
    private String title;

    @SerializedName("content")
    private String content;

    @SerializedName("isPinned")
    private boolean isPinned;

    @SerializedName("createdDate")
    private String createdDate; // DateTime?

    // --- Getters and Setters ---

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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isPinned() {
        return isPinned;
    }

    public void setPinned(boolean pinned) {
        isPinned = pinned;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }
}
