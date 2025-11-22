package com.project.sharpyourvoice.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.subscription.*;
import com.project.sharpyourvoice.remote.RetrofitClient;
import com.project.sharpyourvoice.remote.SubscriptionApiService;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SubscriptionRepository {

    private final SubscriptionApiService subscriptionApiService;

    public SubscriptionRepository() {
        subscriptionApiService = RetrofitClient.getClient().create(SubscriptionApiService.class);
    }

    public LiveData<DataResponse<List<GetAllSubscriptionPlansDTO>>> getAllPlans() {
        final MutableLiveData<DataResponse<List<GetAllSubscriptionPlansDTO>>> data = new MutableLiveData<>();
        subscriptionApiService.getAllPlans().enqueue(new Callback<DataResponse<List<GetAllSubscriptionPlansDTO>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetAllSubscriptionPlansDTO>>> call, Response<DataResponse<List<GetAllSubscriptionPlansDTO>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<GetAllSubscriptionPlansDTO>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetSubscriptionPlanByIdDTO>> getPlanById(int planId) {
        final MutableLiveData<DataResponse<GetSubscriptionPlanByIdDTO>> data = new MutableLiveData<>();
        subscriptionApiService.getPlanById(planId).enqueue(new Callback<DataResponse<GetSubscriptionPlanByIdDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<GetSubscriptionPlanByIdDTO>> call, Response<DataResponse<GetSubscriptionPlanByIdDTO>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<GetSubscriptionPlanByIdDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetSubscriptionPlanByIdDTO>> createPlan(CreateSubscriptionPlanDTO createPlanDto) {
        final MutableLiveData<DataResponse<GetSubscriptionPlanByIdDTO>> data = new MutableLiveData<>();
        subscriptionApiService.createPlan(createPlanDto).enqueue(new Callback<DataResponse<GetSubscriptionPlanByIdDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<GetSubscriptionPlanByIdDTO>> call, Response<DataResponse<GetSubscriptionPlanByIdDTO>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<GetSubscriptionPlanByIdDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetSubscriptionPlanByIdDTO>> updatePlan(UpdateSubscriptionPlanDTO updatePlanDto) {
        final MutableLiveData<DataResponse<GetSubscriptionPlanByIdDTO>> data = new MutableLiveData<>();
        subscriptionApiService.updatePlan(updatePlanDto).enqueue(new Callback<DataResponse<GetSubscriptionPlanByIdDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<GetSubscriptionPlanByIdDTO>> call, Response<DataResponse<GetSubscriptionPlanByIdDTO>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<GetSubscriptionPlanByIdDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<DeleteSubscriptionPlanDTO>> deletePlan(int planId) {
        final MutableLiveData<DataResponse<DeleteSubscriptionPlanDTO>> data = new MutableLiveData<>();
        subscriptionApiService.deletePlan(planId).enqueue(new Callback<DataResponse<DeleteSubscriptionPlanDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<DeleteSubscriptionPlanDTO>> call, Response<DataResponse<DeleteSubscriptionPlanDTO>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<DeleteSubscriptionPlanDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<List<GetUserSubscriptionsDTO>>> getUserSubscriptions(String userId) {
        final MutableLiveData<DataResponse<List<GetUserSubscriptionsDTO>>> data = new MutableLiveData<>();
        subscriptionApiService.getUserSubscriptions(userId).enqueue(new Callback<DataResponse<List<GetUserSubscriptionsDTO>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetUserSubscriptionsDTO>>> call, Response<DataResponse<List<GetUserSubscriptionsDTO>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<GetUserSubscriptionsDTO>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetUserSubscriptionByIdDTO>> getSubscriptionById(int subscriptionId) {
        final MutableLiveData<DataResponse<GetUserSubscriptionByIdDTO>> data = new MutableLiveData<>();
        subscriptionApiService.getSubscriptionById(subscriptionId).enqueue(new Callback<DataResponse<GetUserSubscriptionByIdDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<GetUserSubscriptionByIdDTO>> call, Response<DataResponse<GetUserSubscriptionByIdDTO>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<GetUserSubscriptionByIdDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetUserSubscriptionByIdDTO>> createUserSubscription(CreateUserSubscriptionDTO createUserSubscriptionDto) {
        final MutableLiveData<DataResponse<GetUserSubscriptionByIdDTO>> data = new MutableLiveData<>();
        subscriptionApiService.createUserSubscription(createUserSubscriptionDto).enqueue(new Callback<DataResponse<GetUserSubscriptionByIdDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<GetUserSubscriptionByIdDTO>> call, Response<DataResponse<GetUserSubscriptionByIdDTO>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<GetUserSubscriptionByIdDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetUserSubscriptionByIdDTO>> updateUserSubscription(UpdateUserSubscriptionDTO updateUserSubscriptionDto) {
        final MutableLiveData<DataResponse<GetUserSubscriptionByIdDTO>> data = new MutableLiveData<>();
        subscriptionApiService.updateUserSubscription(updateUserSubscriptionDto).enqueue(new Callback<DataResponse<GetUserSubscriptionByIdDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<GetUserSubscriptionByIdDTO>> call, Response<DataResponse<GetUserSubscriptionByIdDTO>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<GetUserSubscriptionByIdDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<DeleteUserSubscriptionDTO>> deleteUserSubscription(int subscriptionId) {
        final MutableLiveData<DataResponse<DeleteUserSubscriptionDTO>> data = new MutableLiveData<>();
        subscriptionApiService.deleteUserSubscription(subscriptionId).enqueue(new Callback<DataResponse<DeleteUserSubscriptionDTO>>() {
            @Override
            public void onResponse(Call<DataResponse<DeleteUserSubscriptionDTO>> call, Response<DataResponse<DeleteUserSubscriptionDTO>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<DeleteUserSubscriptionDTO>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }
}
