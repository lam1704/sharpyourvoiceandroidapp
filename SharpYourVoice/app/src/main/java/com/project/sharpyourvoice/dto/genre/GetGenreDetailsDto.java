package com.project.sharpyourvoice.dto.genre;

import com.google.gson.annotations.SerializedName;

public class GetGenreDetailsDto {

    @SerializedName("genreID")
    private int genreID;

    @SerializedName("name")
    private String name;

    public int getGenreID() {
        return genreID;
    }

    public void setGenreID(int genreID) {
        this.genreID = genreID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
