package com.project.sharpyourvoice.dto.user;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class GetUserProfileDto {

    public static class GUPResponse {
        @SerializedName("name")
        private String name;

        @SerializedName("profileImageURL")
        private String profileImageURL;

        @SerializedName("likedTracks")
        private List<GUPLikedTrack> likedTracks;

        @SerializedName("listeningHistory")
        private List<GUPHistory> listeningHistory;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getProfileImageURL() { return profileImageURL; }
        public void setProfileImageURL(String profileImageURL) { this.profileImageURL = profileImageURL; }
        public List<GUPLikedTrack> getLikedTracks() { return likedTracks; }
        public void setLikedTracks(List<GUPLikedTrack> likedTracks) { this.likedTracks = likedTracks; }
        public List<GUPHistory> getListeningHistory() { return listeningHistory; }
        public void setListeningHistory(List<GUPHistory> listeningHistory) { this.listeningHistory = listeningHistory; }
    }

    public static class GUPLikedTrack {
        @SerializedName("trackID")
        private int trackID;

        @SerializedName("title")
        private String title;

        @SerializedName("coverImageURL")
        private String coverImageURL;

        @SerializedName("duration")
        private int duration;
        public int getTrackID() { return trackID; }
        public void setTrackID(int trackID) { this.trackID = trackID; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getCoverImageURL() { return coverImageURL; }
        public void setCoverImageURL(String coverImageURL) { this.coverImageURL = coverImageURL; }
        public int getDuration() { return duration; }
        public void setDuration(int duration) { this.duration = duration; }
    }

    public static class GUPHistory {
        @SerializedName("trackID")
        private int trackID;

        @SerializedName("title")
        private String title;

        @SerializedName("coverImageURL")
        private String coverImageURL;

        @SerializedName("duration")
        private int duration;

        @SerializedName("playedAt")
        private String playedAt;

        // --- Getters and Setters ---
        public int getTrackID() { return trackID; }
        public void setTrackID(int trackID) { this.trackID = trackID; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getCoverImageURL() { return coverImageURL; }
        public void setCoverImageURL(String coverImageURL) { this.coverImageURL = coverImageURL; }
        public int getDuration() { return duration; }
        public void setDuration(int duration) { this.duration = duration; }
        public String getPlayedAt() { return playedAt; }
        public void setPlayedAt(String playedAt) { this.playedAt = playedAt; }
    }
}
