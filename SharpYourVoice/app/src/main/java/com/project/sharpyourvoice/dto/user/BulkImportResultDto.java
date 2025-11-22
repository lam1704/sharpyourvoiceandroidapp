package com.project.sharpyourvoice.dto.user;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class BulkImportResultDto {

    @SerializedName("total")
    private int total;

    @SerializedName("succeeded")
    private int succeeded;

    @SerializedName("failed")
    private int failed;

    @SerializedName("errors")
    private List<String> errors;

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getSucceeded() {
        return succeeded;
    }

    public void setSucceeded(int succeeded) {
        this.succeeded = succeeded;
    }

    public int getFailed() {
        return failed;
    }

    public void setFailed(int failed) {
        this.failed = failed;
    }

    public List<String> getErrors() {
        return errors;
    }

    public void setErrors(List<String> errors) {
        this.errors = errors;
    }
}
