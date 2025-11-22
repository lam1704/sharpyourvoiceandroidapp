package com.project.sharpyourvoice.remote;

import com.project.sharpyourvoice.dto.artist.CreateArtistDto;
import com.project.sharpyourvoice.dto.artist.EditArtistDto;
import com.project.sharpyourvoice.dto.artist.GetArtistDetailsDto;
import com.project.sharpyourvoice.dto.artist.GetArtistsListDto;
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

public interface ArtistApiService {

    @GET("api/artists")
    Call<DataResponse<List<GetArtistsListDto>>> getArtistList(
            @Query("page") int page,
            @Query("size") int size,
            @Query("searchTerm") String searchTerm,
            @Query("orderBy") String orderBy,
            @Query("descending") boolean descending
    );

    @GET("api/artists/{artistId}")
    Call<DataResponse<GetArtistDetailsDto>> getArtistDetails(@Path("artistId") int artistId);

    @POST("api/artists")
    Call<DataResponse<CreateArtistDto>> createArtist(@Body CreateArtistDto createArtistDto);

    @PUT("api/artists")
    Call<DataResponse<EditArtistDto>> updateArtist(@Body EditArtistDto editArtistDto);

    @DELETE("api/artists/{artistId}")
    Call<DataResponse<Boolean>> deleteArtist(@Path("artistId") int artistId);
}
