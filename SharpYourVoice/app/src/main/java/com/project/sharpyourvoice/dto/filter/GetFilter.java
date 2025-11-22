package com.project.sharpyourvoice.dto.filter;

import com.google.gson.annotations.SerializedName;

public class GetFilter {

    @SerializedName("page")
    private int page = 1;

    @SerializedName("size")
    private int size = 10;

    @SerializedName("searchTerm")
    private String searchTerm;

    @SerializedName("orderBy")
    private String orderBy;

    @SerializedName("descending")
    private boolean descending = false;

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public String getSearchTerm() {
        return searchTerm;
    }

    public void setSearchTerm(String searchTerm) {
        this.searchTerm = searchTerm;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

    public boolean isDescending() {
        return descending;
    }

    public void setDescending(boolean descending) {
        this.descending = descending;
    }
}
