package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;
import com.project.sharpyourvoice.dto.filter.GetFilter;
import java.util.List;

public class GetTracksByArtistDto {

    public static class GetTracksByArtistRequest extends GetFilter {
        @SerializedName("artistId")
        private int artistId;
        public int getArtistId() { return artistId; }
        public void setArtistId(int artistId) { this.artistId = artistId; }
    }

    public static class GetTracksByArtistResponse {
        @SerializedName("trackID")
        private int trackID;
        @SerializedName("originalTitle")
        private String originalTitle;
        @SerializedName("durationSeconds")
        private int durationSeconds;
        @SerializedName("fileURL")
        private String fileURL;
        @SerializedName("description")
        private String description;
        @SerializedName("coverImageURL")
        private String coverImageURL;
        @SerializedName("totalLikes")
        private int totalLikes;
        @SerializedName("trackArtists")
        private List<GetTracksByArtistArtist> trackArtists;
        @SerializedName("trackGenres")
        private List<GetTracksByArtistGenre> trackGenres;
        @SerializedName("playlists")
        private List<GetTracksByArtistPlaylist> playlists;
        @SerializedName("trackTranslations")
        private List<GetTracksByArtistTrackTranslation> trackTranslations;
        public int getTrackID() { return trackID; }
        public void setTrackID(int trackID) { this.trackID = trackID; }
        public String getOriginalTitle() { return originalTitle; }
        public void setOriginalTitle(String originalTitle) { this.originalTitle = originalTitle; }
        public int getDurationSeconds() { return durationSeconds; }
        public void setDurationSeconds(int durationSeconds) { this.durationSeconds = durationSeconds; }
        public String getFileURL() { return fileURL; }
        public void setFileURL(String fileURL) { this.fileURL = fileURL; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getCoverImageURL() { return coverImageURL; }
        public void setCoverImageURL(String coverImageURL) { this.coverImageURL = coverImageURL; }
        public int getTotalLikes() { return totalLikes; }
        public void setTotalLikes(int totalLikes) { this.totalLikes = totalLikes; }
        public List<GetTracksByArtistArtist> getTrackArtists() { return trackArtists; }
        public void setTrackArtists(List<GetTracksByArtistArtist> trackArtists) { this.trackArtists = trackArtists; }
        public List<GetTracksByArtistGenre> getTrackGenres() { return trackGenres; }
        public void setTrackGenres(List<GetTracksByArtistGenre> trackGenres) { this.trackGenres = trackGenres; }
        public List<GetTracksByArtistPlaylist> getPlaylists() { return playlists; }
        public void setPlaylists(List<GetTracksByArtistPlaylist> playlists) { this.playlists = playlists; }
        public List<GetTracksByArtistTrackTranslation> getTrackTranslations() { return trackTranslations; }
        public void setTrackTranslations(List<GetTracksByArtistTrackTranslation> trackTranslations) { this.trackTranslations = trackTranslations; }
    }

    public static class GetTracksByArtistGenre {
        @SerializedName("genreID")
        private int genreID;
        @SerializedName("name")
        private String name;
        public int getGenreID() { return genreID; }
        public void setGenreID(int genreID) { this.genreID = genreID; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }

    public static class GetTracksByArtistArtist {
        @SerializedName("artistID")
        private int artistID;
        @SerializedName("name")
        private String name;
        @SerializedName("bio")
        private String bio;
        @SerializedName("profileImageURL")
        private String profileImageURL;

        // --- Getters and Setters ---
        public int getArtistID() { return artistID; }
        public void setArtistID(int artistID) { this.artistID = artistID; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getBio() { return bio; }
        public void setBio(String bio) { this.bio = bio; }
        public String getProfileImageURL() { return profileImageURL; }
        public void setProfileImageURL(String profileImageURL) { this.profileImageURL = profileImageURL; }
    }

    public static class GetTracksByArtistTrackTranslation {
        @SerializedName("trackTranslationID")
        private int trackTranslationID;
        @SerializedName("trackID")
        private int trackID;
        @SerializedName("languageCode")
        private String languageCode;
        @SerializedName("title")
        private String title;
        public int getTrackTranslationID() { return trackTranslationID; }
        public void setTrackTranslationID(int trackTranslationID) { this.trackTranslationID = trackTranslationID; }
        public int getTrackID() { return trackID; }
        public void setTrackID(int trackID) { this.trackID = trackID; }
        public String getLanguageCode() { return languageCode; }
        public void setLanguageCode(String languageCode) { this.languageCode = languageCode; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
    }

    public static class GetTracksByArtistPlaylist {
        @SerializedName("playlistID")
        private int playlistID;
        @SerializedName("name")
        private String name;
        @SerializedName("description")
        private String description;
        @SerializedName("coverImageURL")
        private String coverImageURL;
        public int getPlaylistID() { return playlistID; }
        public void setPlaylistID(int playlistID) { this.playlistID = playlistID; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getCoverImageURL() { return coverImageURL; }
        public void setCoverImageURL(String coverImageURL) { this.coverImageURL = coverImageURL; }
    }
}
