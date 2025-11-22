package com.project.sharpyourvoice.dto.practice;

import com.google.gson.annotations.SerializedName;

public class GetPracticeDetailsDto {

    @SerializedName("practiceID")
    private int practiceID;

    @SerializedName("title")
    private String title;

    @SerializedName("description")
    private String description;

    @SerializedName("practiceScriptURL")
    private String practiceScriptURL;

    public int getPracticeID() {
        return practiceID;
    }

    public void setPracticeID(int practiceID) {
        this.practiceID = practiceID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPracticeScriptURL() {
        return practiceScriptURL;
    }

    public void setPracticeScriptURL(String practiceScriptURL) {
        this.practiceScriptURL = practiceScriptURL;
    }
}
