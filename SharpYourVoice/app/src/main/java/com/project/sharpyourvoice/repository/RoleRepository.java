package com.project.sharpyourvoice.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.role.*;
import com.project.sharpyourvoice.remote.RoleApiService;
import com.project.sharpyourvoice.remote.RetrofitClient;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RoleRepository {

    private final RoleApiService roleApiService;

    public RoleRepository() {
        roleApiService = RetrofitClient.getClient().create(RoleApiService.class);
    }

    public LiveData<DataResponse<Object>> addRole(AddRoleDto addRoleDto) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        roleApiService.addRole(addRoleDto).enqueue(new Callback<DataResponse<Object>>() {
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

    public LiveData<DataResponse<List<GetAllRoleDto>>> getAllRoles() {
        final MutableLiveData<DataResponse<List<GetAllRoleDto>>> data = new MutableLiveData<>();
        roleApiService.getAllRoles().enqueue(new Callback<DataResponse<List<GetAllRoleDto>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetAllRoleDto>>> call, Response<DataResponse<List<GetAllRoleDto>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<GetAllRoleDto>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Object>> addRoleFeature(AddRoleFeatureDto addRoleFeatureDto) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        roleApiService.addRoleFeature(addRoleFeatureDto).enqueue(new Callback<DataResponse<Object>>() {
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

    public LiveData<DataResponse<Object>> inactiveRoleFeature(InactiveRoleFeatureDto inactiveRoleFeatureDto) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        roleApiService.inactiveRoleFeature(inactiveRoleFeatureDto).enqueue(new Callback<DataResponse<Object>>() {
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

    public LiveData<DataResponse<Object>> removeRoleFeature(InactiveRoleFeatureDto inactiveRoleFeatureDto) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        roleApiService.removeRoleFeature(inactiveRoleFeatureDto).enqueue(new Callback<DataResponse<Object>>() {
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

    public LiveData<DataResponse<List<GetRoleClaimsDto.Response>>> getRoleClaims(int roleId) {
        final MutableLiveData<DataResponse<List<GetRoleClaimsDto.Response>>> data = new MutableLiveData<>();
        roleApiService.getRoleClaims(roleId).enqueue(new Callback<DataResponse<List<GetRoleClaimsDto.Response>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetRoleClaimsDto.Response>>> call, Response<DataResponse<List<GetRoleClaimsDto.Response>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<GetRoleClaimsDto.Response>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }
}
