package com.project.sharpyourvoice.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.response.AccessTokenResponse;
import com.project.sharpyourvoice.dto.user.GetUserProfileDto;
import com.project.sharpyourvoice.dto.user.GoogleLoginDto;
import com.project.sharpyourvoice.dto.user.LoginDto;
import com.project.sharpyourvoice.dto.user.RegisterDto;
import com.project.sharpyourvoice.remote.RetrofitClient;
import com.project.sharpyourvoice.remote.UserApiService;
import com.project.sharpyourvoice.response.DataResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserRepository {

    private final UserApiService userApiService;

    public UserRepository() {
        userApiService = RetrofitClient.getClient().create(UserApiService.class);
    }

    public LiveData<AccessTokenResponse> login(LoginDto loginDto) {
        final MutableLiveData<AccessTokenResponse> data = new MutableLiveData<>();
        userApiService.login(loginDto).enqueue(new Callback<AccessTokenResponse>() {
            @Override
            public void onResponse(Call<AccessTokenResponse> call, Response<AccessTokenResponse> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }
            @Override
            public void onFailure(Call<AccessTokenResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Object>> register(RegisterDto registerDto) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        userApiService.register(registerDto).enqueue(new Callback<DataResponse<Object>>() {
            @Override
            public void onResponse(Call<DataResponse<Object>> call, Response<DataResponse<Object>> response) {
                // Return the whole DataResponse so the UI can check the success flag and error code
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Object>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<AccessTokenResponse> googleLogin(GoogleLoginDto googleLoginDto) {
        final MutableLiveData<AccessTokenResponse> data = new MutableLiveData<>();
        userApiService.googleLogin(googleLoginDto).enqueue(new Callback<AccessTokenResponse>() {
            @Override
            public void onResponse(Call<AccessTokenResponse> call, Response<AccessTokenResponse> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<AccessTokenResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetUserProfileDto.GUPResponse>> getUserProfile() {
        final MutableLiveData<DataResponse<GetUserProfileDto.GUPResponse>> data = new MutableLiveData<>();
        userApiService.getUserProfile().enqueue(new Callback<DataResponse<GetUserProfileDto.GUPResponse>>() {
            @Override
            public void onResponse(Call<DataResponse<GetUserProfileDto.GUPResponse>> call, Response<DataResponse<GetUserProfileDto.GUPResponse>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<GetUserProfileDto.GUPResponse>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Boolean> logout() {
        final MutableLiveData<Boolean> data = new MutableLiveData<>();
        userApiService.logout().enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                data.setValue(response.isSuccessful());
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                data.setValue(false);
            }
        });
        return data;
    }
}
