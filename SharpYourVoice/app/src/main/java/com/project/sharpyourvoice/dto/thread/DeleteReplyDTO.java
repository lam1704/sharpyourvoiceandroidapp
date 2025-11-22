package com.project.sharpyourvoice.dto.thread;

import com.google.gson.annotations.SerializedName;

public class DeleteReplyDTO {

    @SerializedName("replyID")
    private int replyID;

    public int getReplyID() {
        return replyID;
    }

    public void setReplyID(int replyID) {
        this.replyID = replyID;
    }
}
