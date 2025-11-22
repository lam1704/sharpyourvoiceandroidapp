package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;

public class SingingSessionDto {

    public static class SingingSessionRequest {
        @SerializedName("trackID")
        private int trackID;
        @SerializedName("recordingURL")
        private String recordingURL;

        public int getTrackID() {
            return trackID;
        }

        public void setTrackID(int trackID) {
            this.trackID = trackID;
        }

        public String getRecordingURL() {
            return recordingURL;
        }

        public void setRecordingURL(String recordingURL) {
            this.recordingURL = recordingURL;
        }
    }

    public static class SingingSessionResponse {
        @SerializedName("result")
        private double result;
        @SerializedName("text_Result")
        private String text_Result;

        public double getResult() {
            return result;
        }

        public void setResult(double result) {
            this.result = result;
        }

        public String getText_Result() {
            return text_Result;
        }

        public void setText_Result(String text_Result) {
            this.text_Result = text_Result;
        }
    }
}
