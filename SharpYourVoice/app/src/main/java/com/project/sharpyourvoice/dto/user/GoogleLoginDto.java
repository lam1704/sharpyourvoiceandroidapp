package com.project.sharpyourvoice.dto.user;

import com.google.gson.annotations.SerializedName;

public class GoogleLoginDto {

    @SerializedName("idToken")
    private String idToken;


    public String getIdToken() {
        return idToken;
    }
    public void setIdToken(String idToken) {
        this.idToken = idToken;
    }
}
