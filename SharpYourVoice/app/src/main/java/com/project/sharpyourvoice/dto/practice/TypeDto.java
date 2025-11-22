package com.project.sharpyourvoice.dto.practice;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class TypeDto {

    @SerializedName("typeID")
    private int typeID;

    @SerializedName("name")
    private String name;

    @SerializedName("practiceTypes")
    private List<PracticeTypesDto> practiceTypes;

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

    public List<PracticeTypesDto> getPracticeTypes() {
        return practiceTypes;
    }

    public void setPracticeTypes(List<PracticeTypesDto> practiceTypes) {
        this.practiceTypes = practiceTypes;
    }
}
