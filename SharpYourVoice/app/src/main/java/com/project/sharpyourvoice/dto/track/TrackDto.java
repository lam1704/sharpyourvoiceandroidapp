package com.project.sharpyourvoice.dto.track;

import com.google.gson.annotations.SerializedName;
import com.project.sharpyourvoice.dto.artist.GetArtistsListDto;
import com.project.sharpyourvoice.dto.genre.GetGenresListDto;
import com.project.sharpyourvoice.dto.playlist.PlaylistDto;
import java.util.List;
import java.util.Objects;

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
    private List<GetArtistsListDto> trackArtists;
    @SerializedName("trackGenres")
    private List<GetGenresListDto> trackGenres;
    @SerializedName("playlists")
    private List<PlaylistDto> playlists;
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

    public List<GetArtistsListDto> getTrackArtists() {
        return trackArtists;
    }

    public void setTrackArtists(List<GetArtistsListDto> trackArtists) {
        this.trackArtists = trackArtists;
    }

    public List<GetGenresListDto> getTrackGenres() {
        return trackGenres;
    }

    public void setTrackGenres(List<GetGenresListDto> trackGenres) {
        this.trackGenres = trackGenres;
    }

    public List<PlaylistDto> getPlaylists() {
        return playlists;
    }

    public void setPlaylists(List<PlaylistDto> playlists) {
        this.playlists = playlists;
    }

    public List<TrackTranslationDto> getTrackTranslations() {
        return trackTranslations;
    }

    public void setTrackTranslations(List<TrackTranslationDto> trackTranslations) {
        this.trackTranslations = trackTranslations;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TrackDto trackDto = (TrackDto) o;
        return trackID == trackDto.trackID &&
                durationSeconds == trackDto.durationSeconds &&
                totalLikes == trackDto.totalLikes &&
                Objects.equals(originalTitle, trackDto.originalTitle) &&
                Objects.equals(fileURL, trackDto.fileURL) &&
                Objects.equals(description, trackDto.description) &&
                Objects.equals(coverImageURL, trackDto.coverImageURL) &&
                Objects.equals(trackArtists, trackDto.trackArtists) &&
                Objects.equals(trackGenres, trackDto.trackGenres) &&
                Objects.equals(playlists, trackDto.playlists) &&
                Objects.equals(trackTranslations, trackDto.trackTranslations);
    }

    @Override
    public int hashCode() {
        return Objects.hash(trackID, originalTitle, durationSeconds, fileURL, description, coverImageURL, totalLikes, trackArtists, trackGenres, playlists, trackTranslations);
    }

}
