package com.project.sharpyourvoice.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.playlist.AddTrackToPlaylistDto;
import com.project.sharpyourvoice.dto.playlist.CreatePlaylistDto;
import com.project.sharpyourvoice.dto.playlist.EditPlaylistDto;
import com.project.sharpyourvoice.dto.playlist.GetPlaylistByUserId;
import com.project.sharpyourvoice.dto.playlist.GetPlaylistDetailsDto;
import com.project.sharpyourvoice.dto.playlist.GetPlaylistListDto;
import com.project.sharpyourvoice.remote.PlaylistApiService;
import com.project.sharpyourvoice.remote.RetrofitClient;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PlaylistRepository {

    private final PlaylistApiService playlistApiService;

    public PlaylistRepository() {
        playlistApiService = RetrofitClient.getClient().create(PlaylistApiService.class);
    }

    public LiveData<DataResponse<List<GetPlaylistListDto>>> getPlaylistLists(int page, int size, String searchTerm, String orderBy, boolean descending) {
        final MutableLiveData<DataResponse<List<GetPlaylistListDto>>> data = new MutableLiveData<>();
        playlistApiService.getPlaylistLists(page, size, searchTerm, orderBy, descending).enqueue(new Callback<DataResponse<List<GetPlaylistListDto>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetPlaylistListDto>>> call, Response<DataResponse<List<GetPlaylistListDto>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }
            @Override
            public void onFailure(Call<DataResponse<List<GetPlaylistListDto>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }



    public LiveData<DataResponse<List<GetPlaylistByUserId.GPBUIDResponse>>> getPlaylistByUserId(String userId, int page, int size, String searchTerm, String orderBy, boolean descending) {
        final MutableLiveData<DataResponse<List<GetPlaylistByUserId.GPBUIDResponse>>> data = new MutableLiveData<>();
        playlistApiService.getPlaylistByUserId(userId, page, size, searchTerm, orderBy, descending).enqueue(new Callback<DataResponse<List<GetPlaylistByUserId.GPBUIDResponse>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetPlaylistByUserId.GPBUIDResponse>>> call, Response<DataResponse<List<GetPlaylistByUserId.GPBUIDResponse>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<GetPlaylistByUserId.GPBUIDResponse>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetPlaylistDetailsDto>> getPlaylistDetails(int playlistId) {
        final MutableLiveData<DataResponse<GetPlaylistDetailsDto>> data = new MutableLiveData<>();
        playlistApiService.getPlaylistDetails(playlistId).enqueue(new Callback<DataResponse<GetPlaylistDetailsDto>>() {
            @Override
            public void onResponse(Call<DataResponse<GetPlaylistDetailsDto>> call, Response<DataResponse<GetPlaylistDetailsDto>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<GetPlaylistDetailsDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Object>> createPlaylist(CreatePlaylistDto createPlaylistDto) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        playlistApiService.createPlaylist(createPlaylistDto).enqueue(new Callback<DataResponse<Object>>() {
            @Override
            public void onResponse(Call<DataResponse<Object>> call, Response<DataResponse<Object>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Object>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Object>> addTrackToPlaylist(AddTrackToPlaylistDto addTrackToPlaylistDto) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        playlistApiService.addTrackToPlaylist(addTrackToPlaylistDto).enqueue(new Callback<DataResponse<Object>>() {
            @Override
            public void onResponse(Call<DataResponse<Object>> call, Response<DataResponse<Object>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Object>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Object>> deleteTrackFromPlaylist(int playlistId, int trackId) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        playlistApiService.deleteTrackFromPlaylist(playlistId, trackId).enqueue(new Callback<DataResponse<Object>>() {
            @Override
            public void onResponse(Call<DataResponse<Object>> call, Response<DataResponse<Object>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Object>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Object>> deletePlaylist(int playlistId) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        playlistApiService.deletePlaylist(playlistId).enqueue(new Callback<DataResponse<Object>>() {
            @Override
            public void onResponse(Call<DataResponse<Object>> call, Response<DataResponse<Object>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Object>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Object>> editPlaylistInfo(EditPlaylistDto editPlaylistDto) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        playlistApiService.editPlaylistInfo(editPlaylistDto).enqueue(new Callback<DataResponse<Object>>() {
            @Override
            public void onResponse(Call<DataResponse<Object>> call, Response<DataResponse<Object>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Object>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }
}
