package com.project.sharpyourvoice.remote;

import com.project.sharpyourvoice.dto.thread.*;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ThreadApiService {

    // --- Threads ---

    @GET("api/threads")
    Call<DataResponse<List<GetAllThreadsDTO>>> getAllThreads();

    @GET("api/threads/{id}")
    Call<DataResponse<GetThreadByIdDTO>> getThreadById(@Path("id") int id);

    @POST("api/threads")
    Call<DataResponse<CreateThreadDTO>> createThread(@Body CreateThreadDTO createThreadDto);

    @PUT("api/threads")
    Call<DataResponse<UpdateThreadDTO>> updateThread(@Body UpdateThreadDTO updateThreadDto);

    @DELETE("api/threads/{id}")
    Call<DataResponse<Boolean>> deleteThread(@Path("id") int id);

    // --- Replies ---

    @GET("api/threads/replies/{id}")
    Call<DataResponse<GetReplyByIdDTO>> getReplyById(@Path("id") int id);

    @POST("api/threads/replies")
    Call<DataResponse<CreateReplyDTO>> createReply(@Body CreateReplyDTO createReplyDto);

    @PUT("api/threads/replies")
    Call<DataResponse<UpdateReplyDTO>> updateReply(@Body UpdateReplyDTO updateReplyDto);

    @DELETE("api/threads/replies/{id}")
    Call<DataResponse<Boolean>> deleteReply(@Path("id") int id);

    // --- Votes ---

    @GET("api/threads/{threadId}/votes/{userId}")
    Call<DataResponse<GetThreadVoteDTO>> getThreadVote(@Path("threadId") int threadId, @Path("userId") String userId);

    @POST("api/threads/votes")
    Call<DataResponse<AddThreadVoteDTO>> addThreadVote(@Body AddThreadVoteDTO addThreadVoteDto);

    @PUT("api/threads/votes")
    Call<DataResponse<UpdateThreadVoteDTO>> updateThreadVote(@Body UpdateThreadVoteDTO updateThreadVoteDto);

    @POST("api/threads/replies/votes")
    Call<DataResponse<AddReplyVoteDTO>> addReplyVote(@Body AddReplyVoteDTO addReplyVoteDto);
}
