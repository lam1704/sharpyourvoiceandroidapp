package com.project.sharpyourvoice.response;

import com.google.gson.annotations.SerializedName;
import com.project.sharpyourvoice.dto.track.GetAllTrackDto;

import java.util.List;

public class DataResponse<T> {

    @SerializedName("Success")
    private boolean success;

    @SerializedName("ErrorCode")
    private String errorCode;

    @SerializedName("Error")
    private ErrorInfo error;

    @SerializedName("Data")
    private T data;

    public DataResponse(boolean success, String errorCode, ErrorInfo error, T data) {
        this.success = success;
        this.errorCode = errorCode;
        this.error = error;
        this.data = data;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public ErrorInfo getError() {
        return error;
    }

    public T getData() {
        return data;
    }
}
