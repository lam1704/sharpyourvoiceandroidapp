package com.project.sharpyourvoice.dto.playlist;

import com.google.gson.annotations.SerializedName;

public class GetPlaylistListDto {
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
    }

