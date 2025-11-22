package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;

public class TrackTranslationDto {

    @SerializedName("trackTranslationID")
    private int trackTranslationID;
    @SerializedName("trackID")
    private int trackID;
    @SerializedName("languageCode")
    private String languageCode;
    @SerializedName("title")
    private String title;

    public int getTrackTranslationID() {
        return trackTranslationID;
    }

    public void setTrackTranslationID(int trackTranslationID) {
        this.trackTranslationID = trackTranslationID;
    }

    public int getTrackID() {
        return trackID;
    }

    public void setTrackID(int trackID) {
        this.trackID = trackID;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
