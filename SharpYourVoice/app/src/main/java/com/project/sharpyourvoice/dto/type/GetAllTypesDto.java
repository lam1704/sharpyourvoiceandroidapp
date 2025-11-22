package com.project.sharpyourvoice.dto.type;

import com.google.gson.annotations.SerializedName;

public class GetAllTypesDto {

    @SerializedName("typeID")
    private int typeID;

    @SerializedName("name")
    private String name;

    public int getTypeID() {
        return typeID;
    }

    public void setTypeID(int typeID) {
        this.typeID = typeID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
