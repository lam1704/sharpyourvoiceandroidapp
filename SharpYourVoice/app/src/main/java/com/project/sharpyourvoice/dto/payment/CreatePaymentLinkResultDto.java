package com.project.sharpyourvoice.dto.payment;

import com.google.gson.annotations.SerializedName;

public class CreatePaymentLinkResultDto {

    @SerializedName("transactionId")
    private long transactionId;

    @SerializedName("provider")
    private String provider;

    @SerializedName("providerOrderCode")
    private String providerOrderCode;

    @SerializedName("checkoutUrl")
    private String checkoutUrl;

    @SerializedName("description")
    private String description;

    @SerializedName("amount")
    private double amount;

    @SerializedName("currency")
    private String currency;

    public long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(long transactionId) {
        this.transactionId = transactionId;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getProviderOrderCode() {
        return providerOrderCode;
    }

    public void setProviderOrderCode(String providerOrderCode) {
        this.providerOrderCode = providerOrderCode;
    }

    public String getCheckoutUrl() {
        return checkoutUrl;
    }

    public void setCheckoutUrl(String checkoutUrl) {
        this.checkoutUrl = checkoutUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
