package com.project.sharpyourvoice.dto.thread;

import com.google.gson.annotations.SerializedName;

public class AddReplyVoteDTO {

    @SerializedName("replyID")
    private int replyID;

    @SerializedName("userID")
    private String userID;

    @SerializedName("voteValue")
    private int voteValue;

    public int getReplyID() {
        return replyID;
    }

    public void setReplyID(int replyID) {
        this.replyID = replyID;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public int getVoteValue() {
        return voteValue;
    }

    public void setVoteValue(int voteValue) {
        this.voteValue = voteValue;
    }
}
