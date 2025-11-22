package com.project.sharpyourvoice.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.type.AddTypeDto;
import com.project.sharpyourvoice.dto.type.GetAllTypesDto;
import com.project.sharpyourvoice.dto.type.GetTypeByIdDto;
import com.project.sharpyourvoice.dto.type.UpdateTypeDto;
import com.project.sharpyourvoice.remote.RetrofitClient;
import com.project.sharpyourvoice.remote.TypeApiService;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TypeRepository {

    private final TypeApiService typeApiService;

    public TypeRepository() {
        typeApiService = RetrofitClient.getClient().create(TypeApiService.class);
    }

    public LiveData<DataResponse<List<GetAllTypesDto>>> getAllTypes(int page, int size, String searchTerm, String orderBy, boolean descending) {
        final MutableLiveData<DataResponse<List<GetAllTypesDto>>> data = new MutableLiveData<>();
        typeApiService.getAllTypes(page, size, searchTerm, orderBy, descending).enqueue(new Callback<DataResponse<List<GetAllTypesDto>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetAllTypesDto>>> call, Response<DataResponse<List<GetAllTypesDto>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<GetAllTypesDto>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetTypeByIdDto.GTBIResponse>> getTypeById(int typeId) {
        final MutableLiveData<DataResponse<GetTypeByIdDto.GTBIResponse>> data = new MutableLiveData<>();
        typeApiService.getTypeById(typeId).enqueue(new Callback<DataResponse<GetTypeByIdDto.GTBIResponse>>() {
            @Override
            public void onResponse(Call<DataResponse<GetTypeByIdDto.GTBIResponse>> call, Response<DataResponse<GetTypeByIdDto.GTBIResponse>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<GetTypeByIdDto.GTBIResponse>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Object>> createType(AddTypeDto createTypeDto) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        typeApiService.createType(createTypeDto).enqueue(new Callback<DataResponse<Object>>() {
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

    public LiveData<DataResponse<Object>> updateType(UpdateTypeDto updateTypeDto) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        typeApiService.updateType(updateTypeDto).enqueue(new Callback<DataResponse<Object>>() {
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

    public LiveData<DataResponse<Object>> deleteType(int typeId) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        typeApiService.deleteType(typeId).enqueue(new Callback<DataResponse<Object>>() {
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
