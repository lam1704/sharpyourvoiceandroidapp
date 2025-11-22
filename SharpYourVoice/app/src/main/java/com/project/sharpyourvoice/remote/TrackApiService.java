package com.project.sharpyourvoice.remote;

import com.project.sharpyourvoice.dto.track.*;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.HTTP;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface TrackApiService {

    @GET("api/tracks")
    Call<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> getAllTracks(
            @Query("page") int page,
            @Query("size") int size,
            @Query("searchTerm") String searchTerm,
            @Query("orderBy") String orderBy,
            @Query("descending") boolean descending
    );

    @GET("api/tracks/{trackId}")
    Call<DataResponse<GetTrackByIdDto.GetTrackByIdResponse>> getTrackDetails(@Path("trackId") int trackId);

    @GET("api/tracks/search/{trackName}")
    Call<DataResponse<List<TrackDto>>> searchTracks(@Path("trackName") String trackName);

    @POST("api/tracks/like")
    Call<DataResponse<Boolean>> likeTrack(@Body LikeTrackDto likeTrackDto);

    @HTTP(method = "DELETE", path = "api/tracks/unlike", hasBody = true)
    Call<DataResponse<Boolean>> unlikeTrack(@Body LikeTrackDto likeTrackDto);

    @POST("api/tracks")
    Call<DataResponse<Boolean>> createTrack(@Body CreateTrackDto.CTTrackDto createTrackDto);

    @HTTP(method = "DELETE", path = "api/tracks", hasBody = true)
    Call<DataResponse<Boolean>> deleteTrack(@Body DeleteTrackDto.DeleteTrackRequest deleteTrackRequest);

    @PUT("api/tracks")
    Call<DataResponse<Boolean>> editTrack(@Body UpdateTrackDto.UpdateTrackRequest editTrackDto);

    @POST("api/tracks/session")
    Call<DataResponse<Boolean>> startSession(@Body StartSessionDto startSessionDto);

    @POST("api/tracks/session/result")
    Call<DataResponse<SessionResultDto>> addSessionResult(@Body SessionResultDto sessionResultDto);

    @GET("api/tracks/artist")
    Call<DataResponse<List<GetTracksByArtistDto.GetTracksByArtistResponse>>> getTracksByArtist(
            @Query("artistId") int artistId,
            @Query("page") int page,
            @Query("size") int size,
            @Query("searchTerm") String searchTerm,
            @Query("orderBy") String orderBy,
            @Query("descending") boolean descending
    );

    @GET("api/tracks/genre")
    Call<DataResponse<List<GetTracksByGenreDto.GetTracksByGenreResponse>>> getTracksByGenre(
            @Query("genreId") int genreId,
            @Query("page") int page,
            @Query("size") int size,
            @Query("searchTerm") String searchTerm,
            @Query("orderBy") String orderBy,
            @Query("descending") boolean descending
    );

    @GET("api/tracks/recommended")
    Call<DataResponse<List<TrackDto>>> getRecommendedTracks(
            @Query("userId") String userId,
            @Query("page") int page,
            @Query("size") int size,
            @Query("searchTerm") String searchTerm,
            @Query("orderBy") String orderBy
    );

    @GET("api/tracks/most-liked")
    Call<DataResponse<List<GetAllTrackDto.GetAllTrackResponse>>> getMostLikedTracks(@Query("take") int take);

    @POST("api/tracks/singing")
    Call<DataResponse<SingingSessionDto.SingingSessionResponse>> singingSession(@Body SingingSessionDto.SingingSessionRequest request);
}
