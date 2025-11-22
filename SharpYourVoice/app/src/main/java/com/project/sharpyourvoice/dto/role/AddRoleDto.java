package com.project.sharpyourvoice.dto.role;

import com.google.gson.annotations.SerializedName;

public class AddRoleDto {

    @SerializedName("name")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
