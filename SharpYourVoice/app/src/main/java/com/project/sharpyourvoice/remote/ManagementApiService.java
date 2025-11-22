package com.project.sharpyourvoice.remote;

import com.project.sharpyourvoice.dto.user.BulkImportResultDto;
import com.project.sharpyourvoice.dto.user.CreateUserDto;
import com.project.sharpyourvoice.dto.user.UserDetailsDto;
import com.project.sharpyourvoice.dto.user.UserListDto;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;
import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ManagementApiService {

    @GET("api/management/users")
    Call<DataResponse<List<UserListDto>>> getUsers(
            @Query("page") int page,
            @Query("size") int size,
            @Query("searchTerm") String searchTerm,
            @Query("orderBy") String orderBy,
            @Query("descending") boolean descending
    );

    @GET("api/management/users/{id}")
    Call<DataResponse<UserDetailsDto>> getUserById(@Path("id") String id);

    @POST("api/management/users")
    Call<DataResponse<Boolean>> addUser(@Body CreateUserDto createUserDto);

    @Multipart
    @POST("api/management/users/import")
    Call<DataResponse<BulkImportResultDto>> importUsers(@Part MultipartBody.Part file);

    @PATCH("api/management/users/activate/{id}")
    Call<DataResponse<Boolean>> activateUser(@Path("id") String id);

    @PATCH("api/management/users/deactivate/{id}")
    Call<DataResponse<Boolean>> inactivateUser(@Path("id") String id);

    @DELETE("api/management/users/{id}")
    Call<DataResponse<Boolean>> deleteUser(@Path("id") String id);
}
