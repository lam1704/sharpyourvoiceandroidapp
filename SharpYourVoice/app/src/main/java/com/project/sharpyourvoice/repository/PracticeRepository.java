package com.project.sharpyourvoice.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.practice.*;
import com.project.sharpyourvoice.remote.PracticeApiService;
import com.project.sharpyourvoice.remote.RetrofitClient;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PracticeRepository {

    private final PracticeApiService practiceApiService;

    public PracticeRepository() {
        practiceApiService = RetrofitClient.getClient().create(PracticeApiService.class);
    }

    public LiveData<DataResponse<List<GetPracticesListDto>>> getPracticesList(int page, int size, String searchTerm, String orderBy, boolean descending) {
        final MutableLiveData<DataResponse<List<GetPracticesListDto>>> data = new MutableLiveData<>();
        practiceApiService.getPracticesList(page, size, searchTerm, orderBy, descending).enqueue(new Callback<DataResponse<List<GetPracticesListDto>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetPracticesListDto>>> call, Response<DataResponse<List<GetPracticesListDto>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<GetPracticesListDto>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetPracticeDetailsDto>> getPracticeDetails(int practiceId) {
        final MutableLiveData<DataResponse<GetPracticeDetailsDto>> data = new MutableLiveData<>();
        practiceApiService.getPracticeDetails(practiceId).enqueue(new Callback<DataResponse<GetPracticeDetailsDto>>() {
            @Override
            public void onResponse(Call<DataResponse<GetPracticeDetailsDto>> call, Response<DataResponse<GetPracticeDetailsDto>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<GetPracticeDetailsDto>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Object>> createPractice(CreatePracticeDto createPracticeDto) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        practiceApiService.createPractice(createPracticeDto).enqueue(new Callback<DataResponse<Object>>() {
            @Override
            public void onResponse(Call<DataResponse<Object>> call, Response<DataResponse<Object>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Object>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Object>> editPractice(EditPracticeDto editPracticeDto) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        practiceApiService.editPractice(editPracticeDto).enqueue(new Callback<DataResponse<Object>>() {
            @Override
            public void onResponse(Call<DataResponse<Object>> call, Response<DataResponse<Object>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Object>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<List<GetPracticeSessionDto>>> getPracticeSessions(int page, int size, String searchTerm, String orderBy, boolean descending) {
        final MutableLiveData<DataResponse<List<GetPracticeSessionDto>>> data = new MutableLiveData<>();
        practiceApiService.getPracticeSessions(page, size, searchTerm, orderBy, descending).enqueue(new Callback<DataResponse<List<GetPracticeSessionDto>>>() {
            @Override
            public void onResponse(Call<DataResponse<List<GetPracticeSessionDto>>> call, Response<DataResponse<List<GetPracticeSessionDto>>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<List<GetPracticeSessionDto>>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<GetPracticeSessionDetailDto.GPSDResponse>> getPracticeSessionDetail(int sessionId) {
        final MutableLiveData<DataResponse<GetPracticeSessionDetailDto.GPSDResponse>> data = new MutableLiveData<>();
        practiceApiService.getPracticeSessionDetail(sessionId).enqueue(new Callback<DataResponse<GetPracticeSessionDetailDto.GPSDResponse>>() {
            @Override
            public void onResponse(Call<DataResponse<GetPracticeSessionDetailDto.GPSDResponse>> call, Response<DataResponse<GetPracticeSessionDetailDto.GPSDResponse>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<DataResponse<GetPracticeSessionDetailDto.GPSDResponse>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<DataResponse<Object>> createPracticeSession(CreatePracticeSessionDto practiceSessionDto) {
        final MutableLiveData<DataResponse<Object>> data = new MutableLiveData<>();
        practiceApiService.createPracticeSession(practiceSessionDto).enqueue(new Callback<DataResponse<Object>>() {
            @Override
            public void onResponse(Call<DataResponse<Object>> call, Response<DataResponse<Object>> response) {
                data.setValue(response.body());
            }

            @Override
            public void onFailure(Call<DataResponse<Object>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }
}
