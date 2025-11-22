package com.project.sharpyourvoice.dto.practice;

import com.google.gson.annotations.SerializedName;

public class CreatePracticeSessionDto {

    @SerializedName("practiceID")
    private int practiceID;

    @SerializedName("startedAt")
    private String startedAt;

    public int getPracticeID() {
        return practiceID;
    }

    public void setPracticeID(int practiceID) {
        this.practiceID = practiceID;
    }

    public String getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(String startedAt) {
        this.startedAt = startedAt;
    }
}
