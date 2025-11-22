package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;
import com.project.sharpyourvoice.dto.artist.GetArtistsListDto;

public class TrackArtistsDto {

    @SerializedName("trackID")
    private int trackID;
    @SerializedName("artistID")
    private int artistID;
    @SerializedName("artist")
    private GetArtistsListDto artist;
    @SerializedName("track")
    private TrackDto track;

    public int getTrackID() {
        return trackID;
    }

    public void setTrackID(int trackID) {
        this.trackID = trackID;
    }

    public int getArtistID() {
        return artistID;
    }

    public void setArtistID(int artistID) {
        this.artistID = artistID;
    }

    public GetArtistsListDto getArtist() {
        return artist;
    }

    public void setArtist(GetArtistsListDto artist) {
        this.artist = artist;
    }

    public TrackDto getTrack() {
        return track;
    }

    public void setTrack(TrackDto track) {
        this.track = track;
    }
}
