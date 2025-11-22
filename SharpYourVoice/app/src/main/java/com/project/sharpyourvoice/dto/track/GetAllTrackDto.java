package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class GetAllTrackDto {

    public static class GetAllTrackResponse {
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
        private List<GetAllTrackArtist> trackArtists;
        @SerializedName("trackGenres")
        private List<GetAllTrackGenre> trackGenres;
        @SerializedName("playlists")
        private List<GetAllTrackPlaylist> playlists;
        @SerializedName("trackTranslations")
        private List<GetAllTrackTrackTranslation> trackTranslations;

        public int getTrackID() {
            return trackID;
        }

        public void setTrackID(int trackID) {
            this.trackID = trackID;
        }

        public String getOriginalTitle() {
            return originalTitle;
        }

        public void setOriginalTitle(String originalTitle) {
            this.originalTitle = originalTitle;
        }

        public int getDurationSeconds() {
            return durationSeconds;
        }

        public void setDurationSeconds(int durationSeconds) {
            this.durationSeconds = durationSeconds;
        }

        public String getFileURL() {
            return fileURL;
        }

        public void setFileURL(String fileURL) {
            this.fileURL = fileURL;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getCoverImageURL() {
            return coverImageURL;
        }

        public void setCoverImageURL(String coverImageURL) {
            this.coverImageURL = coverImageURL;
        }

        public int getTotalLikes() {
            return totalLikes;
        }

        public void setTotalLikes(int totalLikes) {
            this.totalLikes = totalLikes;
        }

        public List<GetAllTrackArtist> getTrackArtists() {
            return trackArtists;
        }

        public void setTrackArtists(List<GetAllTrackArtist> trackArtists) {
            this.trackArtists = trackArtists;
        }

        public List<GetAllTrackGenre> getTrackGenres() {
            return trackGenres;
        }

        public void setTrackGenres(List<GetAllTrackGenre> trackGenres) {
            this.trackGenres = trackGenres;
        }

        public List<GetAllTrackPlaylist> getPlaylists() {
            return playlists;
        }

        public void setPlaylists(List<GetAllTrackPlaylist> playlists) {
            this.playlists = playlists;
        }

        public List<GetAllTrackTrackTranslation> getTrackTranslations() {
            return trackTranslations;
        }

        public void setTrackTranslations(List<GetAllTrackTrackTranslation> trackTranslations) {
            this.trackTranslations = trackTranslations;
        }
    }

    public static class GetAllTrackGenre {
        @SerializedName("genreID")
        private int genreID;
        @SerializedName("name")
        private String name;

        public int getGenreID() {
            return genreID;
        }

        public void setGenreID(int genreID) {
            this.genreID = genreID;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    public static class GetAllTrackArtist {
        @SerializedName("artistID")
        private int artistID;
        @SerializedName("name")
        private String name;

        public int getArtistID() {
            return artistID;
        }

        public void setArtistID(int artistID) {
            this.artistID = artistID;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    public static class GetAllTrackTrackTranslation {
        @SerializedName("trackTranslationID")
        private int trackTranslationID;
        @SerializedName("trackID")
        private int trackID;
        @SerializedName("languageCode")
        private String languageCode;
        @SerializedName("title")
        private String title;

        public int getTrackTranslationID() {
            return trackTranslationID;
        }

        public void setTrackTranslationID(int trackTranslationID) {
            this.trackTranslationID = trackTranslationID;
        }

        public int getTrackID() {
            return trackID;
        }

        public void setTrackID(int trackID) {
            this.trackID = trackID;
        }

        public String getLanguageCode() {
            return languageCode;
        }

        public void setLanguageCode(String languageCode) {
            this.languageCode = languageCode;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }
    }

    public static class GetAllTrackPlaylist {
        @SerializedName("playlistID")
        private int playlistID;
        @SerializedName("name")
        private String name;

        public int getPlaylistID() {
            return playlistID;
        }

        public void setPlaylistID(int playlistID) {
            this.playlistID = playlistID;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}
