package com.project.sharpyourvoice.dto.subscription;

import com.google.gson.annotations.SerializedName;

public class GetSubscriptionPlanByIdDTO {

    @SerializedName("planID")
    private int planID;

    @SerializedName("name")
    private String name;

    @SerializedName("price")
    private double price;

    public int getPlanID() {
        return planID;
    }

    public void setPlanID(int planID) {
        this.planID = planID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
