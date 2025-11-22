package com.project.sharpyourvoice.remote;

import com.project.sharpyourvoice.dto.genre.CreateGenreDto;
import com.project.sharpyourvoice.dto.genre.EditGenreDto;
import com.project.sharpyourvoice.dto.genre.GetGenreDetailsDto;
import com.project.sharpyourvoice.dto.genre.GetGenresListDto;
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

public interface GenreApiService {

    @GET("api/genres")
    Call<DataResponse<List<GetGenresListDto>>> getGenreList(
            @Query("page") int page,
            @Query("size") int size,
            @Query("searchTerm") String searchTerm,
            @Query("orderBy") String orderBy,
            @Query("descending") boolean descending
    );

    @GET("api/genres/{genreId}")
    Call<DataResponse<GetGenreDetailsDto>> getGenreDetails(@Path("genreId") int genreId);

    @POST("api/genres")
    Call<DataResponse<CreateGenreDto.Request>> createGenre(@Body CreateGenreDto.Request createGenreDto);

    @PUT("api/genres")
    Call<DataResponse<EditGenreDto>> updateGenre(@Body EditGenreDto editGenreDto);

    @DELETE("api/genres/{genreId}")
    Call<DataResponse<Boolean>> deleteGenre(@Path("genreId") int genreId);
}
