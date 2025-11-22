package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class CreateTrackDto {

    public static class CTTrackDto {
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
        private List<CTArtistDto> artists;
        @SerializedName("genres")
        private List<CTGenreDto> genres;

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

        public List<CTArtistDto> getArtists() {
            return artists;
        }

        public void setArtists(List<CTArtistDto> artists) {
            this.artists = artists;
        }

        public List<CTGenreDto> getGenres() {
            return genres;
        }

        public void setGenres(List<CTGenreDto> genres) {
            this.genres = genres;
        }
    }

    public static class CTGenreDto {
        @SerializedName("genreID")
        private int genreID;
        public int getGenreID() { return genreID; }
        public void setGenreID(int genreID) { this.genreID = genreID; }
    }

    public static class CTArtistDto {
        @SerializedName("artistID")
        private int artistID;
        public int getArtistID() { return artistID; }
        public void setArtistID(int artistID) { this.artistID = artistID; }
    }
}
