package com.project.sharpyourvoice.remote;

import com.project.sharpyourvoice.dto.practice.*;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface PracticeApiService {

    @GET("api/practices")
    Call<DataResponse<List<GetPracticesListDto>>> getPracticesList(
            @Query("page") int page,
            @Query("size") int size,
            @Query("searchTerm") String searchTerm,
            @Query("orderBy") String orderBy,
            @Query("descending") boolean descending
    );

    @GET("api/practices/{practiceId}")
    Call<DataResponse<GetPracticeDetailsDto>> getPracticeDetails(@Path("practiceId") int practiceId);

    @POST("api/practices")
    Call<DataResponse<Object>> createPractice(@Body CreatePracticeDto createPracticeDto);

    @PUT("api/practices")
    Call<DataResponse<Object>> editPractice(@Body EditPracticeDto editPracticeDto);

    @GET("api/practices/sessions")
    Call<DataResponse<List<GetPracticeSessionDto>>> getPracticeSessions(
            @Query("page") int page,
            @Query("size") int size,
            @Query("searchTerm") String searchTerm,
            @Query("orderBy") String orderBy,
            @Query("descending") boolean descending
    );

    @GET("api/practices/sessions/{sessionId}")
    Call<DataResponse<GetPracticeSessionDetailDto.GPSDResponse>> getPracticeSessionDetail(@Path("sessionId") int sessionId);

    @POST("api/practices/sessions")
    Call<DataResponse<Object>> createPracticeSession(@Body CreatePracticeSessionDto practiceSessionDto);
}
