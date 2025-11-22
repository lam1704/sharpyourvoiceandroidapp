package com.project.sharpyourvoice.dto.type;

import com.google.gson.annotations.SerializedName;

public class AddTypeDto {

    @SerializedName("name")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
