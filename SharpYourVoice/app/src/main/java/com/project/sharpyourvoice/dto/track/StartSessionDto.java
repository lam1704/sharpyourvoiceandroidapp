package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;

public class StartSessionDto {

    @SerializedName("trackId")
    private int trackId;

    @SerializedName("userId")
    private String userId;

    @SerializedName("startAt")
    private String startAt;

    public int getTrackId() {
        return trackId;
    }

    public void setTrackId(int trackId) {
        this.trackId = trackId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getStartAt() {
        return startAt;
    }

    public void setStartAt(String startAt) {
        this.startAt = startAt;
    }
}
