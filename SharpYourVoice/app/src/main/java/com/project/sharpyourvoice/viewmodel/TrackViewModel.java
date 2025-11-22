package com.project.sharpyourvoice.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.artist.GetArtistsListDto;
import com.project.sharpyourvoice.dto.track.*;
import com.project.sharpyourvoice.repository.TrackRepository;
import com.project.sharpyourvoice.response.DataResponse;
import com.project.sharpyourvoice.utils.Converter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TrackViewModel extends AndroidViewModel {

    private final TrackRepository trackRepository;
    private final MutableLiveData<List<TrackDto>> recommendedTracks = new MutableLiveData<>();
    private final MutableLiveData<List<TrackDto>> newReleaseTracks = new MutableLiveData<>();
    private final MutableLiveData<List<TrackDto>> historyTracks = new MutableLiveData<>();

    public TrackViewModel(@NonNull Application application) {
        super(application);
        this.trackRepository = new TrackRepository();
    }

    public LiveData<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> getAllTracks(int page, int size, String searchTerm, String orderBy, boolean descending) {
        return trackRepository.getAllTracks(page, size, searchTerm, orderBy, descending);
    }

    public LiveData<DataResponse<GetTrackByIdDto.GetTrackByIdResponse>> getTrackDetails(int trackId) {
        return trackRepository.getTrackDetails(trackId);
    }

    public LiveData<DataResponse<List<TrackDto>>> searchTracks(String trackName) {
        return trackRepository.searchTracks(trackName);
    }

    public LiveData<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> getMostLikedTracks(int take) {
        return trackRepository.getMostLikedTracks(take);
    }

    public LiveData<DataResponse<Boolean>> likeTrack(LikeTrackDto likeTrackDto) {
        return trackRepository.likeTrack(likeTrackDto);
    }

    public LiveData<DataResponse<Boolean>> unlikeTrack(LikeTrackDto likeTrackDto) {
        return trackRepository.unlikeTrack(likeTrackDto);
    }

    public LiveData<DataResponse<Boolean>> createTrack(CreateTrackDto.CTTrackDto createTrackDto) {
        return trackRepository.createTrack(createTrackDto);
    }

    public LiveData<DataResponse<Boolean>> deleteTrack(DeleteTrackDto.DeleteTrackRequest deleteRequest) {
        return trackRepository.deleteTrack(deleteRequest);
    }

    public LiveData<DataResponse<Boolean>> editTrack(UpdateTrackDto.UpdateTrackRequest updateRequest) {
        return trackRepository.editTrack(updateRequest);
    }

    public LiveData<DataResponse<Boolean>> startSession(StartSessionDto startSessionDto) {
        return trackRepository.startSession(startSessionDto);
    }

    public LiveData<DataResponse<SessionResultDto>> addSessionResult(SessionResultDto sessionResultDto) {
        return trackRepository.addSessionResult(sessionResultDto);
    }
    public LiveData<DataResponse<List<GetTracksByArtistDto.GetTracksByArtistResponse>>> getTracksByArtist(
            int artistId, int page, int size, String searchTerm, String orderBy, boolean descending) {
        return trackRepository.getTracksByArtist(artistId, page, size, searchTerm, orderBy, descending);
    }

    public LiveData<DataResponse<List<GetTracksByGenreDto.GetTracksByGenreResponse>>> getTracksByGenre(
            int genreId, int page, int size, String searchTerm, String orderBy, boolean descending) {
        return trackRepository.getTracksByGenre(genreId, page, size, searchTerm, orderBy, descending);
    }
    public LiveData<List<TrackDto>> getRecommendedTracks() {
        return recommendedTracks;
    }
    public LiveData<List<TrackDto>> getNewReleaseTracks() {
        return newReleaseTracks;
    }
    public LiveData<List<TrackDto>> getHistoryTracks() {
        return historyTracks;
    }

    public LiveData<DataResponse<List<TrackDto>>> getRecommendedTracks(
            String userId, int page, int size, String searchTerm, String orderBy) {
        return trackRepository.getRecommendedTracks(userId, page, size, searchTerm, orderBy);
    }
    public void fetchRecommendedTracks(String userId, int page, int size) {
        trackRepository.getRecommendedTracks(userId, page, size, "", "Likes")
                .observeForever(response -> {
                    if (response != null && response.isSuccess()) {
                        recommendedTracks.postValue(response.getData());
                    } else {
                        recommendedTracks.postValue(null);
                    }
                });
    }

    public void fetchNewReleaseTracks(int page, int size) {
        trackRepository.getAllTracks(page, size, "", "ReleaseDate", true)
                .observeForever(response -> {
                    if (response != null && response.isSuccess() && response.getData() != null) {
                        List<TrackDto> convertedList = Converter.convertGetAllResponseToTrackDto(response.getData());
                        newReleaseTracks.postValue(convertedList);
                    } else {
                        newReleaseTracks.postValue(null);
                    }
                });
    }

    public void fetchHistoryTracks(int size) {
        trackRepository.getMostLikedTracks(size) // Assuming this still uses GetAllTrackResponse
                .observeForever(response -> {
                    if (response != null && response.isSuccess() && response.getData() != null) {
                        // Use the static converter method
                        List<TrackDto> convertedList = Converter.convertGetAllResponseToTrackDto(response.getData());
                        historyTracks.postValue(convertedList);
                    } else {
                        historyTracks.postValue(null);
                    }
                });
    }

}
