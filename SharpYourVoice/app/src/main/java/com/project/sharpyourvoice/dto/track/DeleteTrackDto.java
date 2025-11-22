package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;

public class DeleteTrackDto {

    public static class DeleteTrackRequest {
        @SerializedName("trackId")
        private int trackId;
        public int getTrackId() {
            return trackId;
        }
        public void setTrackId(int trackId) {
            this.trackId = trackId;
        }
    }
}
