package com.project.sharpyourvoice.remote;

import com.project.sharpyourvoice.dto.type.AddTypeDto;
import com.project.sharpyourvoice.dto.type.GetAllTypesDto;
import com.project.sharpyourvoice.dto.type.GetTypeByIdDto;
import com.project.sharpyourvoice.dto.type.UpdateTypeDto;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface TypeApiService {

    @GET("api/types")
    Call<DataResponse<List<GetAllTypesDto>>> getAllTypes(
            @Query("page") int page,
            @Query("size") int size,
            @Query("searchTerm") String searchTerm,
            @Query("orderBy") String orderBy,
            @Query("descending") boolean descending
    );

    @GET("api/types/{typeId}")
    Call<DataResponse<GetTypeByIdDto.GTBIResponse>> getTypeById(@Path("typeId") int typeId);

    @POST("api/types")
    Call<DataResponse<Object>> createType(@Body AddTypeDto createTypeDto);

    @PUT("api/types")
    Call<DataResponse<Object>> updateType(@Body UpdateTypeDto updateTypeDto);



    @DELETE("api/types/{typeId}")
    Call<DataResponse<Object>> deleteType(@Path("typeId") int typeId);
}
