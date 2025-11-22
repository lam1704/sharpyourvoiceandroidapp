package com.project.sharpyourvoice.utils;

import com.project.sharpyourvoice.dto.artist.GetArtistsListDto;
import com.project.sharpyourvoice.dto.playlist.GetPlaylistDetailsDto;
import com.project.sharpyourvoice.dto.track.GetAllTrackDto;
import com.project.sharpyourvoice.dto.track.TrackDto;
import com.project.sharpyourvoice.dto.user.GetUserProfileDto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A utility class for converting different DTO (Data Transfer Object) types.
 * This class contains only static methods and cannot be instantiated.
 */
public final class Converter {

    private Converter() {}
    public static List<TrackDto> convertGetAllResponseToTrackDto(List<GetAllTrackDto.GetAllTrackResponse> responseList) {
        if (responseList == null) {
            return Collections.emptyList();
        }

        List<TrackDto> trackDtoList = new ArrayList<>();
        for (GetAllTrackDto.GetAllTrackResponse responseItem : responseList) {
            TrackDto trackDto = new TrackDto();
            trackDto.setTrackID(responseItem.getTrackID());
            trackDto.setOriginalTitle(responseItem.getOriginalTitle());
            trackDto.setCoverImageURL(responseItem.getCoverImageURL());

            List<GetArtistsListDto> convertedArtistList = new ArrayList<>();
            if (responseItem.getTrackArtists() != null) {
                for (GetAllTrackDto.GetAllTrackArtist artistSource : responseItem.getTrackArtists()) {
                    GetArtistsListDto newArtist = new GetArtistsListDto();
                    newArtist.setArtistID(artistSource.getArtistID());
                    newArtist.setName(artistSource.getName());
                    convertedArtistList.add(newArtist);
                }
            }
            trackDto.setTrackArtists(convertedArtistList);
            trackDtoList.add(trackDto);
        }
        return trackDtoList;
    }

    public static List<TrackDto> convertHistoryToTrackDto(List<GetUserProfileDto.GUPHistory> historyList) {
        if (historyList == null) {
            return Collections.emptyList();
        }

        List<TrackDto> trackDtoList = new ArrayList<>();
        for (GetUserProfileDto.GUPHistory historyItem : historyList) {
            TrackDto trackDto = new TrackDto();
            trackDto.setTrackID(historyItem.getTrackID());
            trackDto.setOriginalTitle(historyItem.getTitle());
            trackDto.setCoverImageURL(historyItem.getCoverImageURL());
            trackDtoList.add(trackDto);
        }
        return trackDtoList;
    }

    public static List<TrackDto> convertPlaylistTracksToAdapterTracks(List<GetPlaylistDetailsDto.TrackDto> playlistTracks) {
        if (playlistTracks == null) {
            return Collections.emptyList();
        }

        List<TrackDto> adapterTracks = new ArrayList<>();
        for (GetPlaylistDetailsDto.TrackDto track : playlistTracks) {
            TrackDto newTrack = new TrackDto();
            newTrack.setTrackID(track.getTrackID());
            newTrack.setOriginalTitle(track.getOriginalTitle());
            newTrack.setCoverImageURL(track.getCoverImageURL());
            newTrack.setDurationSeconds(track.getDurationSeconds());
            adapterTracks.add(newTrack);
        }
        return adapterTracks;
    }
}
