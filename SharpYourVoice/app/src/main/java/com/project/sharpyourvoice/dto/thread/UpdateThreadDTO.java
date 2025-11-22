package com.project.sharpyourvoice.dto.thread;

import com.google.gson.annotations.SerializedName;

public class UpdateThreadDTO {

    @SerializedName("threadID")
    private int threadID;

    @SerializedName("title")
    private String title;

    @SerializedName("content")
    private String content;

    @SerializedName("isPinned")
    private Boolean isPinned; // bool?

    public int getThreadID() {
        return threadID;
    }

    public void setThreadID(int threadID) {
        this.threadID = threadID;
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

    public Boolean getPinned() {
        return isPinned;
    }

    public void setPinned(Boolean pinned) {
        isPinned = pinned;
    }
}
