package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;
import com.project.sharpyourvoice.dto.genre.GetGenresListDto;

public class TrackGenresDto {

    @SerializedName("trackID")
    private int trackID;
    @SerializedName("genreID")
    private int genreID;
    @SerializedName("track")
    private TrackDto track;
    @SerializedName("genre")
    private GetGenresListDto genre;

    public int getTrackID() {
        return trackID;
    }

    public void setTrackID(int trackID) {
        this.trackID = trackID;
    }

    public int getGenreID() {
        return genreID;
    }

    public void setGenreID(int genreID) {
        this.genreID = genreID;
    }

    public TrackDto getTrack() {
        return track;
    }

    public void setTrack(TrackDto track) {
        this.track = track;
    }

    public GetGenresListDto getGenre() {
        return genre;
    }

    public void setGenre(GetGenresListDto genre) {
        this.genre = genre;
    }
}
