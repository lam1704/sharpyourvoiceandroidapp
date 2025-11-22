package com.project.sharpyourvoice.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.artist.CreateArtistDto;
import com.project.sharpyourvoice.dto.artist.EditArtistDto;
import com.project.sharpyourvoice.dto.artist.GetArtistDetailsDto;
import com.project.sharpyourvoice.dto.artist.GetArtistsListDto;
import com.project.sharpyourvoice.remote.ArtistApiService;
import com.project.sharpyourvoice.remote.RetrofitClient;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ArtistRepository {

    private final ArtistApiService artistApiService;

    public ArtistRepository() {
        artistApiService = RetrofitClient.getClient().create(ArtistApiService.class);
    }

    public LiveData<DataResponse<List<GetArtistsListDto>>> getArtistList(int page, int size, String searchTerm, String orderBy, boolean descending) {
        final MutableLiveData<DataResponse<List<GetArtistsListDto>>> data = new MutableLiveData<>();
        artistApiService.getArtistList(page, size, searchTerm, orderBy, descending).enqueue(new Callback<DataResponse<List<GetArtistsListDto>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetArtistsListDto>>> call, Response<DataResponse<List<GetArtistsListDto>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<GetArtistsListDto>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetArtistDetailsDto>> getArtistDetails(int artistId) {
        final MutableLiveData<DataResponse<GetArtistDetailsDto>> data = new MutableLiveData<>();
        artistApiService.getArtistDetails(artistId).enqueue(new Callback<DataResponse<GetArtistDetailsDto>>() {
            @Override
            public void onResponse(Call<DataResponse<GetArtistDetailsDto>> call, Response<DataResponse<GetArtistDetailsDto>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<GetArtistDetailsDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<CreateArtistDto>> createArtist(CreateArtistDto createArtistDto) {
        final MutableLiveData<DataResponse<CreateArtistDto>> data = new MutableLiveData<>();
        artistApiService.createArtist(createArtistDto).enqueue(new Callback<DataResponse<CreateArtistDto>>() {
            @Override
            public void onResponse(Call<DataResponse<CreateArtistDto>> call, Response<DataResponse<CreateArtistDto>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<CreateArtistDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<EditArtistDto>> updateArtist(EditArtistDto editArtistDto) {
        final MutableLiveData<DataResponse<EditArtistDto>> data = new MutableLiveData<>();
        artistApiService.updateArtist(editArtistDto).enqueue(new Callback<DataResponse<EditArtistDto>>() {
            @Override
            public void onResponse(Call<DataResponse<EditArtistDto>> call, Response<DataResponse<EditArtistDto>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<EditArtistDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> deleteArtist(int artistId) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        artistApiService.deleteArtist(artistId).enqueue(new Callback<DataResponse<Boolean>>() {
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
}
