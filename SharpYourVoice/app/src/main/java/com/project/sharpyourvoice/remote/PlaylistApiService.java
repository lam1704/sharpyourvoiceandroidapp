package com.project.sharpyourvoice.remote;

import com.project.sharpyourvoice.dto.playlist.AddTrackToPlaylistDto;
import com.project.sharpyourvoice.dto.playlist.CreatePlaylistDto;
import com.project.sharpyourvoice.dto.playlist.EditPlaylistDto;
import com.project.sharpyourvoice.dto.playlist.GetPlaylistByUserId;
import com.project.sharpyourvoice.dto.playlist.GetPlaylistDetailsDto;
import com.project.sharpyourvoice.dto.playlist.GetPlaylistListDto;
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

public interface PlaylistApiService {

    @GET("api/playlists")
    Call<DataResponse<List<GetPlaylistListDto>>> getPlaylistLists(
            @Query("page") int page,
            @Query("size") int size,
            @Query("searchTerm") String searchTerm,
            @Query("orderBy") String orderBy,
            @Query("descending") boolean descending
    );

    @GET("api/playlists/user")
    Call<DataResponse<List<GetPlaylistByUserId.GPBUIDResponse>>> getPlaylistByUserId(
            @Query("userID") String userID,
            @Query("page") int page,
            @Query("size") int size,
            @Query("searchTerm") String searchTerm,
            @Query("orderBy") String orderBy,
            @Query("descending") boolean descending
    );

    @GET("api/playlists/{playlistId}")
    Call<DataResponse<GetPlaylistDetailsDto>> getPlaylistDetails(@Path("playlistId") int playlistId);

    @POST("api/playlists/create")
    Call<DataResponse<Object>> createPlaylist(@Body CreatePlaylistDto createPlaylistDto);

    @POST("api/playlists/add")
    Call<DataResponse<Object>> addTrackToPlaylist(@Body AddTrackToPlaylistDto addTrackToPlaylistDto);

    @DELETE("api/playlists/{playlistId}/{trackId}")
    Call<DataResponse<Object>> deleteTrackFromPlaylist(@Path("playlistId") int playlistId, @Path("trackId") int trackId);

    @DELETE("api/playlists/{playlistId}")
    Call<DataResponse<Object>> deletePlaylist(@Path("playlistId") int playlistId);

    @PUT("api/playlists")
    Call<DataResponse<Object>> editPlaylistInfo(@Body EditPlaylistDto editPlaylistDto);
}
