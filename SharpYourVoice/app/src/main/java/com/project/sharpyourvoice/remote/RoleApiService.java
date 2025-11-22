package com.project.sharpyourvoice.remote;

import com.project.sharpyourvoice.dto.role.*;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface RoleApiService {

    @POST("api/roles")
    Call<DataResponse<Object>> addRole(@Body AddRoleDto addRoleDto);

    @GET("api/roles")
    Call<DataResponse<List<GetAllRoleDto>>> getAllRoles();

    @POST("api/roles/feature")
    Call<DataResponse<Object>> addRoleFeature(@Body AddRoleFeatureDto addRoleFeatureDto);

    @POST("api/roles/feature/inactive")
    Call<DataResponse<Object>> inactiveRoleFeature(@Body InactiveRoleFeatureDto inactiveRoleFeatureDto);

    @POST("api/roles/feature/remove")
    Call<DataResponse<Object>> removeRoleFeature(@Body InactiveRoleFeatureDto inactiveRoleFeatureDto);

    @GET("api/roles/feature")
    Call<DataResponse<List<GetRoleClaimsDto.Response>>> getRoleClaims(@Query("roleId") int roleId);
}
