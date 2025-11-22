package com.project.sharpyourvoice.dto.subscription;

import com.google.gson.annotations.SerializedName;

public class GetUserSubscriptionByIdDTO {

    @SerializedName("subscriptionID")
    private int subscriptionID;

    @SerializedName("userID")
    private String userID;

    @SerializedName("planID")
    private int planID;

    @SerializedName("endDate")
    private String endDate;

    @SerializedName("status")
    private String status;

    public int getSubscriptionID() {
        return subscriptionID;
    }

    public void setSubscriptionID(int subscriptionID) {
        this.subscriptionID = subscriptionID;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public int getPlanID() {
        return planID;
    }

    public void setPlanID(int planID) {
        this.planID = planID;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
