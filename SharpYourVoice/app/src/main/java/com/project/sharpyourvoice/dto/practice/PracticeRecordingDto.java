package com.project.sharpyourvoice.dto.practice;

import com.google.gson.annotations.SerializedName;

public class PracticeRecordingDto {

    @SerializedName("recordingID")
    private int recordingID;

    @SerializedName("sessionID")
    private int sessionID;

    @SerializedName("duration")
    private int duration;

    @SerializedName("notes")
    private String notes;

    @SerializedName("audioRecordingURL")
    private String audioRecordingURL;

    @SerializedName("score")
    private Double score;

    @SerializedName("detailScoreURL")
    private String detailScoreURL;

    public int getRecordingID() { return recordingID; }
    public void setRecordingID(int recordingID) { this.recordingID = recordingID; }
    public int getSessionID() { return sessionID; }
    public void setSessionID(int sessionID) { this.sessionID = sessionID; }
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public String getAudioRecordingURL() { return audioRecordingURL; }
    public void setAudioRecordingURL(String audioRecordingURL) { this.audioRecordingURL = audioRecordingURL; }
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
    public String getDetailScoreURL() { return detailScoreURL; }
    public void setDetailScoreURL(String detailScoreURL) { this.detailScoreURL = detailScoreURL; }
}
