package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;

public class LikeTrackDto {

    @SerializedName("trackId")
    private int trackId;

    public int getTrackId() {
        return trackId;
    }
    public void setTrackId(int trackId) {
        this.trackId = trackId;
    }
}
