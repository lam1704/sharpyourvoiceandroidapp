package com.project.sharpyourvoice.dto.type;

import com.google.gson.annotations.SerializedName;

public class DeleteTypeDto {

    @SerializedName("typeID")
    private int typeID;

    public int getTypeID() {
        return typeID;
    }

    public void setTypeID(int typeID) {
        this.typeID = typeID;
    }
}
