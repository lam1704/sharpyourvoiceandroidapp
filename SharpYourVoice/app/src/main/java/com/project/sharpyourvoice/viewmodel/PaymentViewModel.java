package com.project.sharpyourvoice.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.project.sharpyourvoice.dto.payment.CreatePaymentLinkResultDto;
import com.project.sharpyourvoice.dto.payment.CreateSubscriptionPaymentRequestDto;
import com.project.sharpyourvoice.dto.payment.PaymentWebhookDto;
import com.project.sharpyourvoice.dto.payment.TransactionDto;
import com.project.sharpyourvoice.dto.payment.PaymentWebhookDto;
import com.project.sharpyourvoice.remote.PaymentApiService;
import com.project.sharpyourvoice.repository.PaymentRepository;
import com.project.sharpyourvoice.response.DataResponse;

public class PaymentViewModel extends AndroidViewModel {

    private final PaymentRepository paymentRepository;

    public PaymentViewModel(@NonNull Application application) {
        super(application);
        this.paymentRepository = new PaymentRepository();
    }

    public LiveData<DataResponse<CreatePaymentLinkResultDto>> createSubscriptionLink(CreateSubscriptionPaymentRequestDto requestDto) {
        return paymentRepository.createSubscriptionLink(requestDto);
    }

    public LiveData<DataResponse<Boolean>> payOSWebhook(PaymentWebhookDto webhookBody) {
        return paymentRepository.payOSWebhook(webhookBody);
    }

    public LiveData<DataResponse<TransactionDto>> getTransaction(long id) {
        return paymentRepository.getTransaction(id);
    }

    public LiveData<DataResponse<Boolean>> cancelPayOS(long id, String reason) {
        return paymentRepository.cancelPayOS(id, reason);
    }

    public LiveData<DataResponse<Boolean>> confirmWebhook(String url) {
        return paymentRepository.confirmWebhook(url);
    }
}
