package com.project.sharpyourvoice.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.genre.CreateGenreDto;
import com.project.sharpyourvoice.dto.genre.EditGenreDto;
import com.project.sharpyourvoice.dto.genre.GetGenreDetailsDto;
import com.project.sharpyourvoice.dto.genre.GetGenresListDto;
import com.project.sharpyourvoice.remote.GenreApiService;
import com.project.sharpyourvoice.remote.RetrofitClient;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GenreRepository {

    private final GenreApiService genreApiService;

    public GenreRepository() {
        genreApiService = RetrofitClient.getClient().create(GenreApiService.class);
    }

    public LiveData<DataResponse<List<GetGenresListDto>>> getGenreList(int page, int size, String searchTerm, String orderBy, boolean descending) {
        final MutableLiveData<DataResponse<List<GetGenresListDto>>> data = new MutableLiveData<>();
        genreApiService.getGenreList(page, size, searchTerm, orderBy, descending).enqueue(new Callback<DataResponse<List<GetGenresListDto>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetGenresListDto>>> call, Response<DataResponse<List<GetGenresListDto>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<GetGenresListDto>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetGenreDetailsDto>> getGenreDetails(int genreId) {
        final MutableLiveData<DataResponse<GetGenreDetailsDto>> data = new MutableLiveData<>();
        genreApiService.getGenreDetails(genreId).enqueue(new Callback<DataResponse<GetGenreDetailsDto>>() {
            @Override
            public void onResponse(Call<DataResponse<GetGenreDetailsDto>> call, Response<DataResponse<GetGenreDetailsDto>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<GetGenreDetailsDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<CreateGenreDto.Request>> createGenre(CreateGenreDto.Request createGenreDto) {
        final MutableLiveData<DataResponse<CreateGenreDto.Request>> data = new MutableLiveData<>();
        genreApiService.createGenre(createGenreDto).enqueue(new Callback<DataResponse<CreateGenreDto.Request>>() {
            @Override
            public void onResponse(Call<DataResponse<CreateGenreDto.Request>> call, Response<DataResponse<CreateGenreDto.Request>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<CreateGenreDto.Request>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<EditGenreDto>> updateGenre(EditGenreDto editGenreDto) {
        final MutableLiveData<DataResponse<EditGenreDto>> data = new MutableLiveData<>();
        genreApiService.updateGenre(editGenreDto).enqueue(new Callback<DataResponse<EditGenreDto>>() {
            @Override
            public void onResponse(Call<DataResponse<EditGenreDto>> call, Response<DataResponse<EditGenreDto>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<EditGenreDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> deleteGenre(int genreId) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        genreApiService.deleteGenre(genreId).enqueue(new Callback<DataResponse<Boolean>>() {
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
