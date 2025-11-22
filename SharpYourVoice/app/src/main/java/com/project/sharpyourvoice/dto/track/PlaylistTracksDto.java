package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;
import com.project.sharpyourvoice.dto.playlist.PlaylistDto;

public class PlaylistTracksDto {

    @SerializedName("playlistID")
    private int playlistID;
    @SerializedName("trackID")
    private int trackID;
    @SerializedName("dateAdded")
    private String dateAdded; // DateTime?
    @SerializedName("trackPosition")
    private int trackPosition;
    @SerializedName("track")
    private TrackDto track;
    @SerializedName("playlist")
    private PlaylistDto playlist;

    public int getPlaylistID() {
        return playlistID;
    }

    public void setPlaylistID(int playlistID) {
        this.playlistID = playlistID;
    }

    public int getTrackID() {
        return trackID;
    }

    public void setTrackID(int trackID) {
        this.trackID = trackID;
    }

    public String getDateAdded() {
        return dateAdded;
    }

    public void setDateAdded(String dateAdded) {
        this.dateAdded = dateAdded;
    }

    public int getTrackPosition() {
        return trackPosition;
    }

    public void setTrackPosition(int trackPosition) {
        this.trackPosition = trackPosition;
    }

    public TrackDto getTrack() {
        return track;
    }

    public void setTrack(TrackDto track) {
        this.track = track;
    }

    public PlaylistDto getPlaylist() {
        return playlist;
    }

    public void setPlaylist(PlaylistDto playlist) {
        this.playlist = playlist;
    }
}
