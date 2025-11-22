package com.project.sharpyourvoice.dto.subscription;

import com.google.gson.annotations.SerializedName;

public class CreateSubscriptionPlanDTO {

    @SerializedName("name")
    private String name;

    @SerializedName("price")
    private double price;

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
