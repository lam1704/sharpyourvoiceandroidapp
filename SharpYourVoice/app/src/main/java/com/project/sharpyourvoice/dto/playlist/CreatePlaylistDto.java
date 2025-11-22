package com.project.sharpyourvoice.dto.playlist;

import com.google.gson.annotations.SerializedName;

public class CreatePlaylistDto {

    @SerializedName("name")
    private String name;
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
