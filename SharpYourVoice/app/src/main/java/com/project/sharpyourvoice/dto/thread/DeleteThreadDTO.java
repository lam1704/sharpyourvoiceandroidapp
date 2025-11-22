package com.project.sharpyourvoice.dto.thread;

import com.google.gson.annotations.SerializedName;

public class DeleteThreadDTO {

    @SerializedName("threadID")
    private int threadID;

    public int getThreadID() {
        return threadID;
    }

    public void setThreadID(int threadID) {
        this.threadID = threadID;
    }
}
