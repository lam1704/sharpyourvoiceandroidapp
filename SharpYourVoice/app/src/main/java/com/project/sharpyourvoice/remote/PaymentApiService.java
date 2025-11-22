package com.project.sharpyourvoice.remote;

import com.project.sharpyourvoice.dto.payment.CreatePaymentLinkResultDto;
import com.project.sharpyourvoice.dto.payment.CreateSubscriptionPaymentRequestDto;
import com.project.sharpyourvoice.dto.payment.TransactionDto;
import com.project.sharpyourvoice.dto.payment.PaymentWebhookDto;
import com.project.sharpyourvoice.response.DataResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface PaymentApiService {

    @POST("api/payments/subscriptions/create-link")
    Call<DataResponse<CreatePaymentLinkResultDto>> createSubscriptionLink(@Body CreateSubscriptionPaymentRequestDto requestDto);

    @POST("api/payments/payos/webhook")
    Call<DataResponse<Boolean>> payOSWebhook(@Body PaymentWebhookDto webhookBody);

    @GET("api/payments/transactions/{id}")
    Call<DataResponse<TransactionDto>> getTransaction(@Path("id") long id);

    @POST("api/payments/payos/cancel/{id}")
    Call<DataResponse<Boolean>> cancelPayOS(@Path("id") long id, @Query("reason") String reason);

    class ConfirmWebhookRequest {
        public String url;
        public ConfirmWebhookRequest(String url) { this.url = url; }
    }
    @POST("api/payments/payos/confirm-webhook")
    Call<DataResponse<Boolean>> confirmWebhook(@Body ConfirmWebhookRequest request);

    @GET("api/payments/payos/link/{orderCode}")
    Call<Object> getLinkInfo(@Path("orderCode") long orderCode);
}
