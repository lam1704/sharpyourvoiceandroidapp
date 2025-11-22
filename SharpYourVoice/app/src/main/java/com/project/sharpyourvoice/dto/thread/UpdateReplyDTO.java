package com.project.sharpyourvoice.dto.thread;

import com.google.gson.annotations.SerializedName;

public class UpdateReplyDTO {

    @SerializedName("replyID")
    private int replyID;

    @SerializedName("content")
    private String content;


    public int getReplyID() {
        return replyID;
    }

    public void setReplyID(int replyID) {
        this.replyID = replyID;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
