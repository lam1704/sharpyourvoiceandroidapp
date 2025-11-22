package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;
import com.project.sharpyourvoice.dto.user.UserDto;

public class UserLikedTrackDto {

    @SerializedName("userID")
    private String userID;
    @SerializedName("trackID")
    private int trackID;
    @SerializedName("likeAt")
    private String likeAt;
    @SerializedName("track")
    private TrackDto track;
    @SerializedName("user")
    private UserDto user;

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public int getTrackID() {
        return trackID;
    }

    public void setTrackID(int trackID) {
        this.trackID = trackID;
    }

    public String getLikeAt() {
        return likeAt;
    }

    public void setLikeAt(String likeAt) {
        this.likeAt = likeAt;
    }

    public TrackDto getTrack() {
        return track;
    }

    public void setTrack(TrackDto track) {
        this.track = track;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }
}
