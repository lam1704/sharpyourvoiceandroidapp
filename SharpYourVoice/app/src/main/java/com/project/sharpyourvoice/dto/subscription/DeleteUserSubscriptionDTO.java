package com.project.sharpyourvoice.dto.subscription;

import com.google.gson.annotations.SerializedName;

public class DeleteUserSubscriptionDTO {

    @SerializedName("subscriptionID")
    private int subscriptionID;

    public int getSubscriptionID() {
        return subscriptionID;
    }
    public void setSubscriptionID(int subscriptionID) {
        this.subscriptionID = subscriptionID;
    }
}
