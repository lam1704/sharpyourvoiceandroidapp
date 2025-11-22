package com.project.sharpyourvoice.dto.thread;

import com.google.gson.annotations.SerializedName;

public class UpdateThreadVoteDTO {

    @SerializedName("threadID")
    private int threadID;

    @SerializedName("userID")
    private String userID; // Guid

    @SerializedName("voteValue")
    private int voteValue;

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

    public int getVoteValue() {
        return voteValue;
    }

    public void setVoteValue(int voteValue) {
        this.voteValue = voteValue;
    }
}
