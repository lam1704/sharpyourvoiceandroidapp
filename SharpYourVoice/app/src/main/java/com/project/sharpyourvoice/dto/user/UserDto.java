package com.project.sharpyourvoice.dto.user;

import com.google.gson.annotations.SerializedName;

public class UserDto {

    @SerializedName("id")
    private String id;

    @SerializedName("name")
    private String name;

    @SerializedName("email")
    private String email;

    @SerializedName("emailConfirmed")
    private boolean emailConfirmed;

    @SerializedName("passwordHash")
    private String passwordHash;

    @SerializedName("securityStamp")
    private String securityStamp;

    @SerializedName("concurrencyStamp")
    private String concurrencyStamp;

    @SerializedName("phoneNumber")
    private String phoneNumber;

    @SerializedName("phoneNumberConfirmed")
    private boolean phoneNumberConfirmed;

    @SerializedName("lockoutEnd")
    private String lockoutEnd;

    @SerializedName("lockoutEnabled")
    private boolean lockoutEnabled;

    @SerializedName("accessFailedCount")
    private int accessFailedCount;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public boolean isEmailConfirmed() { return emailConfirmed; }
    public void setEmailConfirmed(boolean emailConfirmed) { this.emailConfirmed = emailConfirmed; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public String getSecurityStamp() { return securityStamp; }
    public void setSecurityStamp(String securityStamp) { this.securityStamp = securityStamp; }
    public String getConcurrencyStamp() { return concurrencyStamp; }
    public void setConcurrencyStamp(String concurrencyStamp) { this.concurrencyStamp = concurrencyStamp; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public boolean isPhoneNumberConfirmed() { return phoneNumberConfirmed; }
    public void setPhoneNumberConfirmed(boolean phoneNumberConfirmed) { this.phoneNumberConfirmed = phoneNumberConfirmed; }
    public String getLockoutEnd() { return lockoutEnd; }
    public void setLockoutEnd(String lockoutEnd) { this.lockoutEnd = lockoutEnd; }
    public boolean isLockoutEnabled() { return lockoutEnabled; }
    public void setLockoutEnabled(boolean lockoutEnabled) { this.lockoutEnabled = lockoutEnabled; }
    public int getAccessFailedCount() { return accessFailedCount; }
    public void setAccessFailedCount(int accessFailedCount) { this.accessFailedCount = accessFailedCount; }
}
