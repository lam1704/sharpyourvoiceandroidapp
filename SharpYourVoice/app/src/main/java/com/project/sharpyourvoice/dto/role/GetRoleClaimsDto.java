package com.project.sharpyourvoice.dto.role;

import com.google.gson.annotations.SerializedName;

public class GetRoleClaimsDto {

    public static class Request {
        @SerializedName("roleId")
        private int roleId;

        public int getRoleId() {
            return roleId;
        }

        public void setRoleId(int roleId) {
            this.roleId = roleId;
        }
    }

    public static class Response {
        @SerializedName("id")
        private int id;

        @SerializedName("roleId")
        private int roleId;

        @SerializedName("claimType")
        private String claimType;

        @SerializedName("claimValue")
        private String claimValue;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public int getRoleId() {
            return roleId;
        }

        public void setRoleId(int roleId) {
            this.roleId = roleId;
        }

        public String getClaimType() {
            return claimType;
        }

        public void setClaimType(String claimType) {
            this.claimType = claimType;
        }

        public String getClaimValue() {
            return claimValue;
        }

        public void setClaimValue(String claimValue) {
            this.claimValue = claimValue;
        }
    }
}
