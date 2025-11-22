package com.project.sharpyourvoice.dto.user;

import com.google.gson.annotations.SerializedName;

public class LoginDto {

    @SerializedName("info")
    private String info;

    @SerializedName("password")
    private String password;

    public LoginDto(String info, String password) {
        this.info = info;
        this.password = password;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
