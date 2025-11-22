package com.project.sharpyourvoice.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.track.*;
import com.project.sharpyourvoice.remote.RetrofitClient;
import com.project.sharpyourvoice.remote.TrackApiService;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TrackRepository {

    private final TrackApiService trackApiService;

    public TrackRepository() {
        trackApiService = RetrofitClient.getClient().create(TrackApiService.class);
    }

    public LiveData<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> getAllTracks(int page, int size, String searchTerm, String orderBy, boolean descending) {
        final MutableLiveData<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> data = new MutableLiveData<>();
        trackApiService.getAllTracks(page, size, searchTerm, orderBy, descending).enqueue(new Callback<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> call, Response<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetTrackByIdDto.GetTrackByIdResponse>> getTrackDetails(int trackId) {
        final MutableLiveData<DataResponse<GetTrackByIdDto.GetTrackByIdResponse>> data = new MutableLiveData<>();
        trackApiService.getTrackDetails(trackId).enqueue(new Callback<DataResponse<GetTrackByIdDto.GetTrackByIdResponse>>() {
            @Override
            public void onResponse(Call<DataResponse<GetTrackByIdDto.GetTrackByIdResponse>> call, Response<DataResponse<GetTrackByIdDto.GetTrackByIdResponse>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<GetTrackByIdDto.GetTrackByIdResponse>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<List<TrackDto>>> searchTracks(String trackName) {
        final MutableLiveData<DataResponse<List<TrackDto>>> data = new MutableLiveData<>();
        trackApiService.searchTracks(trackName).enqueue(new Callback<DataResponse<List<TrackDto>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<TrackDto>>> call, Response<DataResponse<List<TrackDto>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<TrackDto>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> getMostLikedTracks(int take) {
        final MutableLiveData<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> data = new MutableLiveData<>();
        trackApiService.getMostLikedTracks(take).enqueue(new Callback<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> call, Response<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> likeTrack(LikeTrackDto likeTrackDto) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        trackApiService.likeTrack(likeTrackDto).enqueue(new Callback<DataResponse<Boolean>>() {
            @Override
            public void onResponse(Call<DataResponse<Boolean>> call, Response<DataResponse<Boolean>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Boolean>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> unlikeTrack(LikeTrackDto likeTrackDto) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        trackApiService.unlikeTrack(likeTrackDto).enqueue(new Callback<DataResponse<Boolean>>() {
            @Override
            public void onResponse(Call<DataResponse<Boolean>> call, Response<DataResponse<Boolean>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Boolean>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> createTrack(CreateTrackDto.CTTrackDto createTrackDto) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        trackApiService.createTrack(createTrackDto).enqueue(new Callback<DataResponse<Boolean>>() {
            @Override
            public void onResponse(Call<DataResponse<Boolean>> call, Response<DataResponse<Boolean>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Boolean>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> deleteTrack(DeleteTrackDto.DeleteTrackRequest deleteRequest) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        trackApiService.deleteTrack(deleteRequest).enqueue(new Callback<DataResponse<Boolean>>() {
            @Override
            public void onResponse(Call<DataResponse<Boolean>> call, Response<DataResponse<Boolean>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Boolean>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> editTrack(UpdateTrackDto.UpdateTrackRequest updateRequest) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        trackApiService.editTrack(updateRequest).enqueue(new Callback<DataResponse<Boolean>>() {
            @Override
            public void onResponse(Call<DataResponse<Boolean>> call, Response<DataResponse<Boolean>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Boolean>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> startSession(StartSessionDto startSessionDto) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        trackApiService.startSession(startSessionDto).enqueue(new Callback<DataResponse<Boolean>>() {
            @Override
            public void onResponse(Call<DataResponse<Boolean>> call, Response<DataResponse<Boolean>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Boolean>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<SessionResultDto>> addSessionResult(SessionResultDto sessionResultDto) {
        final MutableLiveData<DataResponse<SessionResultDto>> data = new MutableLiveData<>();
        trackApiService.addSessionResult(sessionResultDto).enqueue(new Callback<DataResponse<SessionResultDto>>() {
            @Override
            public void onResponse(Call<DataResponse<SessionResultDto>> call, Response<DataResponse<SessionResultDto>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<SessionResultDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<List<GetTracksByArtistDto.GetTracksByArtistResponse>>> getTracksByArtist(
            int artistId, int page, int size, String searchTerm, String orderBy, boolean descending) {
        MutableLiveData<DataResponse<List<GetTracksByArtistDto.GetTracksByArtistResponse>>> data = new MutableLiveData<>();
        trackApiService.getTracksByArtist(artistId, page, size, searchTerm, orderBy, descending)
                .enqueue(new Callback<DataResponse<List<GetTracksByArtistDto.GetTracksByArtistResponse>>>() {
                    @Override
                    public void onResponse(Call<DataResponse<List<GetTracksByArtistDto.GetTracksByArtistResponse>>> call,
                                           Response<DataResponse<List<GetTracksByArtistDto.GetTracksByArtistResponse>>> response) {
                        if (response.isSuccessful()) {
                            data.setValue(response.body());
                        } else {
                            // You can add more robust error handling here if needed
                            data.setValue(null);
                        }
                    }

                    @Override
                    public void onFailure(Call<DataResponse<List<GetTracksByArtistDto.GetTracksByArtistResponse>>> call, Throwable t) {
                        data.setValue(null);
                    }
                });
        return data;
    }

    public LiveData<DataResponse<List<GetTracksByGenreDto.GetTracksByGenreResponse>>> getTracksByGenre(
            int genreId, int page, int size, String searchTerm, String orderBy, boolean descending) {
        MutableLiveData<DataResponse<List<GetTracksByGenreDto.GetTracksByGenreResponse>>> data = new MutableLiveData<>();
        trackApiService.getTracksByGenre(genreId, page, size, searchTerm, orderBy, descending)
                .enqueue(new Callback<DataResponse<List<GetTracksByGenreDto.GetTracksByGenreResponse>>>() {
                    @Override
                    public void onResponse(Call<DataResponse<List<GetTracksByGenreDto.GetTracksByGenreResponse>>> call,
                                           Response<DataResponse<List<GetTracksByGenreDto.GetTracksByGenreResponse>>> response) {
                        if (response.isSuccessful()) {
                            data.setValue(response.body());
                        } else {
                            data.setValue(null);
                        }
                    }

                    @Override
                    public void onFailure(Call<DataResponse<List<GetTracksByGenreDto.GetTracksByGenreResponse>>> call, Throwable t) {
                        data.setValue(null);
                    }
                });
        return data;
    }

    public LiveData<DataResponse<List<TrackDto>>> getRecommendedTracks(
            String userId, int page, int size, String searchTerm, String orderBy) {
        MutableLiveData<DataResponse<List<TrackDto>>> data = new MutableLiveData<>();
        trackApiService.getRecommendedTracks(userId, page, size, searchTerm, orderBy)
                .enqueue(new Callback<DataResponse<List<TrackDto>>>() {
                    @Override
                    public void onResponse(Call<DataResponse<List<TrackDto>>> call,
                                           Response<DataResponse<List<TrackDto>>> response) {
                        if (response.isSuccessful()) {
                            data.setValue(response.body());
                        } else {
                            data.setValue(null);
                        }
                    }
                    @Override
                    public void onFailure(Call<DataResponse<List<TrackDto>>> call, Throwable t) {
                        data.setValue(null);
                    }
                });
        return data;
    }

}
