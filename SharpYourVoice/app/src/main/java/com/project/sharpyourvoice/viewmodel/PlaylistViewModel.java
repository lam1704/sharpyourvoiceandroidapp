package com.project.sharpyourvoice.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.project.sharpyourvoice.dto.playlist.AddTrackToPlaylistDto;
import com.project.sharpyourvoice.dto.playlist.CreatePlaylistDto;
import com.project.sharpyourvoice.dto.playlist.EditPlaylistDto;
import com.project.sharpyourvoice.dto.playlist.GetPlaylistByUserId;
import com.project.sharpyourvoice.dto.playlist.GetPlaylistDetailsDto;
import com.project.sharpyourvoice.dto.playlist.GetPlaylistListDto;
import com.project.sharpyourvoice.repository.PlaylistRepository;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

public class PlaylistViewModel extends AndroidViewModel {

    private final PlaylistRepository playlistRepository;

    // Constructor
    public PlaylistViewModel(@NonNull Application application) {
        super(application);
        this.playlistRepository = new PlaylistRepository();
    }

    public LiveData<DataResponse<List<GetPlaylistListDto>>> getPlaylistLists(int page, int size, String searchTerm, String orderBy, boolean descending) {
        return playlistRepository.getPlaylistLists(page, size, searchTerm, orderBy, descending);
    }

    public LiveData<DataResponse<List<GetPlaylistByUserId.GPBUIDResponse>>> getPlaylistByUserId(String userId, int page, int size, String searchTerm, String orderBy, boolean descending) {
        return playlistRepository.getPlaylistByUserId(userId, page, size, searchTerm, orderBy, descending);
    }

    public LiveData<DataResponse<GetPlaylistDetailsDto>> getPlaylistDetails(int playlistId) {
        return playlistRepository.getPlaylistDetails(playlistId);
    }

    public LiveData<DataResponse<Object>> createPlaylist(CreatePlaylistDto createPlaylistDto) {
        return playlistRepository.createPlaylist(createPlaylistDto);
    }

    public LiveData<DataResponse<Object>> addTrackToPlaylist(AddTrackToPlaylistDto addTrackToPlaylistDto) {
        return playlistRepository.addTrackToPlaylist(addTrackToPlaylistDto);
    }

    public LiveData<DataResponse<Object>> deleteTrackFromPlaylist(int playlistId, int trackId) {
        return playlistRepository.deleteTrackFromPlaylist(playlistId, trackId);
    }

    public LiveData<DataResponse<Object>> deletePlaylist(int playlistId) {
        return playlistRepository.deletePlaylist(playlistId);
    }

    public LiveData<DataResponse<Object>> editPlaylistInfo(EditPlaylistDto editPlaylistDto) {
        return playlistRepository.editPlaylistInfo(editPlaylistDto);
    }
}
