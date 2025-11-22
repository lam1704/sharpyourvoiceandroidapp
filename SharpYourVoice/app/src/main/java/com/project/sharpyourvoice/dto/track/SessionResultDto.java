package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;

public class SessionResultDto {

    @SerializedName("sessionId")
    private int sessionId;
    @SerializedName("trackId")
    private int trackId;
    @SerializedName("recordingUrl")
    private String recordingUrl;
    @SerializedName("totalScore")
    private double totalScore;
    @SerializedName("detailScoreUrl")
    private String detailScoreUrl;

    public int getSessionId() {
        return sessionId;
    }

    public void setSessionId(int sessionId) {
        this.sessionId = sessionId;
    }

    public int getTrackId() {
        return trackId;
    }

    public void setTrackId(int trackId) {
        this.trackId = trackId;
    }

    public String getRecordingUrl() {
        return recordingUrl;
    }

    public void setRecordingUrl(String recordingUrl) {
        this.recordingUrl = recordingUrl;
    }

    public double getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(double totalScore) {
        this.totalScore = totalScore;
    }

    public String getDetailScoreUrl() {
        return detailScoreUrl;
    }

    public void setDetailScoreUrl(String detailScoreUrl) {
        this.detailScoreUrl = detailScoreUrl;
    }
}
