package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class UpdateTrackDto {

    public static class UpdateTrackRequest {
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
        @SerializedName("artists")
        private List<UpdateTrackArtist> artists;
        @SerializedName("genres")
        private List<UpdateTrackGenre> genres;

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

        public List<UpdateTrackArtist> getArtists() {
            return artists;
        }

        public void setArtists(List<UpdateTrackArtist> artists) {
            this.artists = artists;
        }

        public List<UpdateTrackGenre> getGenres() {
            return genres;
        }

        public void setGenres(List<UpdateTrackGenre> genres) {
            this.genres = genres;
        }
    }

    public static class UpdateTrackGenre {
        @SerializedName("genreID")
        private int genreID;

        public int getGenreID() {
            return genreID;
        }

        public void setGenreID(int genreID) {
            this.genreID = genreID;
        }
    }

    public static class UpdateTrackArtist {
        @SerializedName("artistID")
        private int artistID;

        public int getArtistID() {
            return artistID;
        }

        public void setArtistID(int artistID) {
            this.artistID = artistID;
        }
    }
}
