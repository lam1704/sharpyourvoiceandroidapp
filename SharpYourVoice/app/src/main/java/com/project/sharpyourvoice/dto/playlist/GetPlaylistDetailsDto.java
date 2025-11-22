package com.project.sharpyourvoice.dto.playlist;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class GetPlaylistDetailsDto {
    @SerializedName("playlist")
    private PlaylistDto playlist;

    public PlaylistDto getPlaylist() {
        return playlist;
    }

    public void setPlaylist(PlaylistDto playlist) {
        this.playlist = playlist;
    }

    public static class PlaylistDto {
        @SerializedName("playlistID")
        private int playlistID;

        @SerializedName("owner")
        private String owner;

        @SerializedName("name")
        private String name;

        @SerializedName("description")
        private String description;

        @SerializedName("coverImageURL")
        private String coverImageURL;

        @SerializedName("tracks")
        private List<TrackDto> tracks;

        public int getPlaylistID() {
            return playlistID;
        }

        public void setPlaylistID(int playlistID) {
            this.playlistID = playlistID;
        }

        public String getOwner() {
            return owner;
        }

        public void setOwner(String owner) {
            this.owner = owner;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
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

        public List<TrackDto> getTracks() {
            return tracks;
        }

        public void setTracks(List<TrackDto> tracks) {
            this.tracks = tracks;
        }
    }
    public class TrackDto {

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
        private List<ArtistDto> trackArtists;

        @SerializedName("trackGenres")
        private List<GenreDto> trackGenres;

        @SerializedName("trackTranslations")
        private List<TrackTranslationDto> trackTranslations;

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

        public List<ArtistDto> getTrackArtists() {
            return trackArtists;
        }

        public void setTrackArtists(List<ArtistDto> trackArtists) {
            this.trackArtists = trackArtists;
        }

        public List<GenreDto> getTrackGenres() {
            return trackGenres;
        }

        public void setTrackGenres(List<GenreDto> trackGenres) {
            this.trackGenres = trackGenres;
        }

        public List<TrackTranslationDto> getTrackTranslations() {
            return trackTranslations;
        }

        public void setTrackTranslations(List<TrackTranslationDto> trackTranslations) {
            this.trackTranslations = trackTranslations;
        }
    }
    public class ArtistDto {

        @SerializedName("artistID")
        private int artistID;

        @SerializedName("name")
        private String name;
        public int getArtistID() { return artistID; }
        public void setArtistID(int artistID) { this.artistID = artistID; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }
    public class GenreDto {

        @SerializedName("genreID")
        private int genreID;

        @SerializedName("name")
        private String name;

        public int getGenreID() { return genreID; }
        public void setGenreID(int genreID) { this.genreID = genreID; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }
    public class TrackTranslationDto {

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
}
