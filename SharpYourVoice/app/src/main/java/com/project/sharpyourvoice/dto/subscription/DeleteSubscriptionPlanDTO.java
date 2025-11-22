package com.project.sharpyourvoice.dto.subscription;

import com.google.gson.annotations.SerializedName;

public class DeleteSubscriptionPlanDTO {

    @SerializedName("planID")
    private int planID;

    public int getPlanID() {
        return planID;
    }

    public void setPlanID(int planID) {
        this.planID = planID;
    }
}
