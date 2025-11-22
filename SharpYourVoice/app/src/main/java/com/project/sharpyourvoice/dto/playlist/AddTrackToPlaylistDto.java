package com.project.sharpyourvoice.dto.playlist;

import com.google.gson.annotations.SerializedName;

public class AddTrackToPlaylistDto {

    @SerializedName("playListId")
    private int playListId;

    @SerializedName("trackId")
    private int trackId;

    public int getPlayListId() { return playListId; }
    public void setPlayListId(int playListId) { this.playListId = playListId; }
    public int getTrackId() { return trackId; }
    public void setTrackId(int trackId) { this.trackId = trackId; }
}
