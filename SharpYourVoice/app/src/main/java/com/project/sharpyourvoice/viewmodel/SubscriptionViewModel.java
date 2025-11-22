package com.project.sharpyourvoice.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.project.sharpyourvoice.dto.subscription.*;
import com.project.sharpyourvoice.repository.SubscriptionRepository;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

public class SubscriptionViewModel extends AndroidViewModel {

    private final SubscriptionRepository subscriptionRepository;

    // Constructor
    public SubscriptionViewModel(@NonNull Application application) {
        super(application);
        this.subscriptionRepository = new SubscriptionRepository();
    }

    public LiveData<DataResponse<List<GetAllSubscriptionPlansDTO>>> getAllPlans() {
        return subscriptionRepository.getAllPlans();
    }

    public LiveData<DataResponse<GetSubscriptionPlanByIdDTO>> getPlanById(int planId) {
        return subscriptionRepository.getPlanById(planId);
    }

    public LiveData<DataResponse<GetSubscriptionPlanByIdDTO>> createPlan(CreateSubscriptionPlanDTO createPlanDto) {
        return subscriptionRepository.createPlan(createPlanDto);
    }

    public LiveData<DataResponse<GetSubscriptionPlanByIdDTO>> updatePlan(UpdateSubscriptionPlanDTO updatePlanDto) {
        return subscriptionRepository.updatePlan(updatePlanDto);
    }

    public LiveData<DataResponse<DeleteSubscriptionPlanDTO>> deletePlan(int planId) {
        return subscriptionRepository.deletePlan(planId);
    }

    public LiveData<DataResponse<List<GetUserSubscriptionsDTO>>> getUserSubscriptions(String userId) {
        return subscriptionRepository.getUserSubscriptions(userId);
    }

    public LiveData<DataResponse<GetUserSubscriptionByIdDTO>> getSubscriptionById(int subscriptionId) {
        return subscriptionRepository.getSubscriptionById(subscriptionId);
    }

    public LiveData<DataResponse<GetUserSubscriptionByIdDTO>> createUserSubscription(CreateUserSubscriptionDTO createUserSubscriptionDto) {
        return subscriptionRepository.createUserSubscription(createUserSubscriptionDto);
    }

    public LiveData<DataResponse<GetUserSubscriptionByIdDTO>> updateUserSubscription(UpdateUserSubscriptionDTO updateUserSubscriptionDto) {
        return subscriptionRepository.updateUserSubscription(updateUserSubscriptionDto);
    }

    public LiveData<DataResponse<DeleteUserSubscriptionDTO>> deleteUserSubscription(int subscriptionId) {
        return subscriptionRepository.deleteUserSubscription(subscriptionId);
    }
}
