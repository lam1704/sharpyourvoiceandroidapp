package com.project.sharpyourvoice.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.user.BulkImportResultDto;
import com.project.sharpyourvoice.dto.user.CreateUserDto;
import com.project.sharpyourvoice.dto.user.UserDetailsDto;
import com.project.sharpyourvoice.dto.user.UserListDto;
import com.project.sharpyourvoice.remote.ManagementApiService;
import com.project.sharpyourvoice.remote.RetrofitClient;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ManagementRepository {

    private final ManagementApiService managementApiService;

    public ManagementRepository() {
        managementApiService = RetrofitClient.getClient().create(ManagementApiService.class);
    }

    public LiveData<DataResponse<List<UserListDto>>> getUsers(int page, int size, String searchTerm, String orderBy, boolean descending) {
        final MutableLiveData<DataResponse<List<UserListDto>>> data = new MutableLiveData<>();
        managementApiService.getUsers(page, size, searchTerm, orderBy, descending).enqueue(new Callback<DataResponse<List<UserListDto>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<UserListDto>>> call, Response<DataResponse<List<UserListDto>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<UserListDto>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<UserDetailsDto>> getUserById(String id) {
        final MutableLiveData<DataResponse<UserDetailsDto>> data = new MutableLiveData<>();
        managementApiService.getUserById(id).enqueue(new Callback<DataResponse<UserDetailsDto>>() {
            @Override
            public void onResponse(Call<DataResponse<UserDetailsDto>> call, Response<DataResponse<UserDetailsDto>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<UserDetailsDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> addUser(CreateUserDto createUserDto) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        managementApiService.addUser(createUserDto).enqueue(new Callback<DataResponse<Boolean>>() {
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

    public LiveData<DataResponse<BulkImportResultDto>> importUsers(MultipartBody.Part file) {
        final MutableLiveData<DataResponse<BulkImportResultDto>> data = new MutableLiveData<>();
        managementApiService.importUsers(file).enqueue(new Callback<DataResponse<BulkImportResultDto>>() {
            @Override
            public void onResponse(Call<DataResponse<BulkImportResultDto>> call, Response<DataResponse<BulkImportResultDto>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<BulkImportResultDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> activateUser(String id) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        managementApiService.activateUser(id).enqueue(new Callback<DataResponse<Boolean>>() {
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
    public LiveData<DataResponse<Boolean>> inactivateUser(String id) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        managementApiService.inactivateUser(id).enqueue(new Callback<DataResponse<Boolean>>() {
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

    public LiveData<DataResponse<Boolean>> deleteUser(String id) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        managementApiService.deleteUser(id).enqueue(new Callback<DataResponse<Boolean>>() {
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
