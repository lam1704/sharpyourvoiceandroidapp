package com.project.sharpyourvoice.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.payment.CreatePaymentLinkResultDto;
import com.project.sharpyourvoice.dto.payment.CreateSubscriptionPaymentRequestDto;
import com.project.sharpyourvoice.dto.payment.PaymentWebhookDto;
import com.project.sharpyourvoice.dto.payment.TransactionDto;
import com.project.sharpyourvoice.remote.PaymentApiService;
import com.project.sharpyourvoice.remote.RetrofitClient;
import com.project.sharpyourvoice.response.DataResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PaymentRepository {

    private final PaymentApiService paymentApiService;

    public PaymentRepository() {
        paymentApiService = RetrofitClient.getClient().create(PaymentApiService.class);
    }

    public LiveData<DataResponse<CreatePaymentLinkResultDto>> createSubscriptionLink(CreateSubscriptionPaymentRequestDto requestDto) {
        final MutableLiveData<DataResponse<CreatePaymentLinkResultDto>> data = new MutableLiveData<>();
        paymentApiService.createSubscriptionLink(requestDto).enqueue(new Callback<DataResponse<CreatePaymentLinkResultDto>>() {
            @Override
            public void onResponse(Call<DataResponse<CreatePaymentLinkResultDto>> call, Response<DataResponse<CreatePaymentLinkResultDto>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<CreatePaymentLinkResultDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }


    public LiveData<DataResponse<Boolean>> payOSWebhook(PaymentWebhookDto webhookBody) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        paymentApiService.payOSWebhook(webhookBody).enqueue(new Callback<DataResponse<Boolean>>() {
            @Override
            public void onResponse(Call<DataResponse<Boolean>> call, Response<DataResponse<Boolean>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Boolean>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<TransactionDto>> getTransaction(long id) {
        final MutableLiveData<DataResponse<TransactionDto>> data = new MutableLiveData<>();
        paymentApiService.getTransaction(id).enqueue(new Callback<DataResponse<TransactionDto>>() {
            @Override
            public void onResponse(Call<DataResponse<TransactionDto>> call, Response<DataResponse<TransactionDto>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<TransactionDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> cancelPayOS(long id, String reason) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        paymentApiService.cancelPayOS(id, reason).enqueue(new Callback<DataResponse<Boolean>>() {
            @Override
            public void onResponse(Call<DataResponse<Boolean>> call, Response<DataResponse<Boolean>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Boolean>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Boolean>> confirmWebhook(String url) {
        final MutableLiveData<DataResponse<Boolean>> data = new MutableLiveData<>();
        PaymentApiService.ConfirmWebhookRequest request = new PaymentApiService.ConfirmWebhookRequest(url);
        paymentApiService.confirmWebhook(request).enqueue(new Callback<DataResponse<Boolean>>() {
            @Override
            public void onResponse(Call<DataResponse<Boolean>> call, Response<DataResponse<Boolean>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Boolean>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }
}
