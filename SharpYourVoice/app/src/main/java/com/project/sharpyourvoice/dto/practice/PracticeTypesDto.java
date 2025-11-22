package com.project.sharpyourvoice.dto.practice;

import com.google.gson.annotations.SerializedName;

public class PracticeTypesDto {

    @SerializedName("typeID")
    private int typeID;

    @SerializedName("practiceID")
    private int practiceID;

    @SerializedName("practices")
    private GetPracticesListDto practices;

    @SerializedName("type")
    private TypeDto type;

    public int getTypeID() {
        return typeID;
    }

    public void setTypeID(int typeID) {
        this.typeID = typeID;
    }

    public int getPracticeID() {
        return practiceID;
    }

    public void setPracticeID(int practiceID) {
        this.practiceID = practiceID;
    }

    public GetPracticesListDto getPractices() {
        return practices;
    }

    public void setPractices(GetPracticesListDto practices) {
        this.practices = practices;
    }

    public TypeDto getType() {
        return type;
    }

    public void setType(TypeDto type) {
        this.type = type;
    }
}
