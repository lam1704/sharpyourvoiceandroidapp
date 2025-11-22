package com.project.sharpyourvoice.remote;

import com.project.sharpyourvoice.dto.response.AccessTokenResponse;
import com.project.sharpyourvoice.dto.user.GetUserProfileDto;
import com.project.sharpyourvoice.dto.user.GoogleLoginDto;
import com.project.sharpyourvoice.dto.user.LoginDto;
import com.project.sharpyourvoice.dto.user.RegisterDto;
import com.project.sharpyourvoice.response.DataResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface UserApiService {

    @POST("api/users/register")
    Call<DataResponse<Object>> register(@Body RegisterDto registerDto);

    @POST("api/users/login")
    Call<AccessTokenResponse> login(@Body LoginDto loginDto);

    @POST("api/users/logout")
    Call<Void> logout();

    @POST("api/users/google-login")
    Call<AccessTokenResponse> googleLogin(@Body GoogleLoginDto googleLoginDto);

    @GET("api/users")
    Call<DataResponse<GetUserProfileDto.GUPResponse>> getUserProfile();
}
