package com.project.sharpyourvoice.dto.role;

import com.google.gson.annotations.SerializedName;

public class AddRoleFeatureDto {

    @SerializedName("roleId")
    private int roleId;

    @SerializedName("name")
    private String name;

    @SerializedName("value")
    private String value;

    public int getRoleId() {
        return roleId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
