package com.project.sharpyourvoice.dto.role;

import com.google.gson.annotations.SerializedName;

public class InactiveRoleFeatureDto {

    @SerializedName("roleId")
    private int roleId;

    @SerializedName("featureName")
    private String featureName;

    public int getRoleId() {
        return roleId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public String getFeatureName() {
        return featureName;
    }

    public void setFeatureName(String featureName) {
        this.featureName = featureName;
    }
}
