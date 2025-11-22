package com.project.sharpyourvoice.remote;

import com.project.sharpyourvoice.dto.subscription.*;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface SubscriptionApiService {

    @GET("api/subscriptions/plans")
    Call<DataResponse<List<GetAllSubscriptionPlansDTO>>> getAllPlans();

    @GET("api/subscriptions/plans/{planId}")
    Call<DataResponse<GetSubscriptionPlanByIdDTO>> getPlanById(@Path("planId") int planId);

    @POST("api/subscriptions/plans")
    Call<DataResponse<GetSubscriptionPlanByIdDTO>> createPlan(@Body CreateSubscriptionPlanDTO createPlanDto);

    @PUT("api/subscriptions/plans")
    Call<DataResponse<GetSubscriptionPlanByIdDTO>> updatePlan(@Body UpdateSubscriptionPlanDTO updatePlanDto);

    @DELETE("api/subscriptions/plans/{planId}")
    Call<DataResponse<DeleteSubscriptionPlanDTO>> deletePlan(@Path("planId") int planId);

    @GET("api/subscriptions/users/{userId}/subscriptions")
    Call<DataResponse<List<GetUserSubscriptionsDTO>>> getUserSubscriptions(@Path("userId") String userId);

    @GET("api/subscriptions/subscriptions/{subscriptionId}")
    Call<DataResponse<GetUserSubscriptionByIdDTO>> getSubscriptionById(@Path("subscriptionId") int subscriptionId);

    @POST("api/subscriptions/subscriptions")
    Call<DataResponse<GetUserSubscriptionByIdDTO>> createUserSubscription(@Body CreateUserSubscriptionDTO createUserSubscriptionDto);

    @PUT("api/subscriptions/subscriptions")
    Call<DataResponse<GetUserSubscriptionByIdDTO>> updateUserSubscription(@Body UpdateUserSubscriptionDTO updateUserSubscriptionDto);

    @DELETE("api/subscriptions/subscriptions/{subscriptionId}")
    Call<DataResponse<DeleteUserSubscriptionDTO>> deleteUserSubscription(@Path("subscriptionId") int subscriptionId);
}
