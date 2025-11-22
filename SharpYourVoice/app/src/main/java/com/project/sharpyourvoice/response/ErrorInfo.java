package com.project.sharpyourvoice.response;

import com.google.gson.annotations.SerializedName;

public class ErrorInfo {

    @SerializedName("Message")
    private String message;

    @SerializedName("Description")
    private String description;

    @SerializedName("HttpStatus")
    private int httpStatus;


    public String getMessage() {
        return message;
    }

    public String getDescription() {
        return description;
    }

    public int getHttpStatus() {
        return httpStatus;
    }
}
