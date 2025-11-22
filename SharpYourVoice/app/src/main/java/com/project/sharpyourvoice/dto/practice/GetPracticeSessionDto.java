package com.project.sharpyourvoice.dto.practice;

import com.google.gson.annotations.SerializedName;

public class GetPracticeSessionDto {

    @SerializedName("sessionID")
    private int sessionID;

    @SerializedName("userID")
    private String userID;

    @SerializedName("practiceID")
    private int practiceID;

    @SerializedName("startedAt")
    private String startedAt;

    @SerializedName("endedAt")
    private String endedAt;

    @SerializedName("totalDuration")
    private int totalDuration;

    public int getSessionID() { return sessionID; }
    public void setSessionID(int sessionID) { this.sessionID = sessionID; }
    public String getUserID() { return userID; }
    public void setUserID(String userID) { this.userID = userID; }
    public int getPracticeID() { return practiceID; }
    public void setPracticeID(int practiceID) { this.practiceID = practiceID; }
    public String getStartedAt() { return startedAt; }
    public void setStartedAt(String startedAt) { this.startedAt = startedAt; }
    public String getEndedAt() { return endedAt; }
    public void setEndedAt(String endedAt) { this.endedAt = endedAt; }
    public int getTotalDuration() { return totalDuration; }
    public void setTotalDuration(int totalDuration) { this.totalDuration = totalDuration; }
}
