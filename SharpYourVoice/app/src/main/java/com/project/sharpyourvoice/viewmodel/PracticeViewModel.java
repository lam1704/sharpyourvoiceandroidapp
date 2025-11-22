package com.project.sharpyourvoice.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.project.sharpyourvoice.dto.practice.*;
import com.project.sharpyourvoice.repository.PracticeRepository;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

public class PracticeViewModel extends AndroidViewModel {

    private final PracticeRepository practiceRepository;
    public PracticeViewModel(@NonNull Application application) {
        super(application);
        this.practiceRepository = new PracticeRepository();
    }

    public LiveData<DataResponse<List<GetPracticesListDto>>> getPracticesList(int page, int size, String searchTerm, String orderBy, boolean descending) {
        return practiceRepository.getPracticesList(page, size, searchTerm, orderBy, descending);
    }

    public LiveData<DataResponse<GetPracticeDetailsDto>> getPracticeDetails(int practiceId) {
        return practiceRepository.getPracticeDetails(practiceId);
    }

    public LiveData<DataResponse<Object>> createPractice(CreatePracticeDto createPracticeDto) {
        return practiceRepository.createPractice(createPracticeDto);
    }

    public LiveData<DataResponse<Object>> editPractice(EditPracticeDto editPracticeDto) {
        return practiceRepository.editPractice(editPracticeDto);
    }

    public LiveData<DataResponse<List<GetPracticeSessionDto>>> getPracticeSessions(int page, int size, String searchTerm, String orderBy, boolean descending) {
        return practiceRepository.getPracticeSessions(page, size, searchTerm, orderBy, descending);
    }

    public LiveData<DataResponse<GetPracticeSessionDetailDto.GPSDResponse>> getPracticeSessionDetail(int sessionId) {
        return practiceRepository.getPracticeSessionDetail(sessionId);
    }

    public LiveData<DataResponse<Object>> createPracticeSession(CreatePracticeSessionDto practiceSessionDto) {
        return practiceRepository.createPracticeSession(practiceSessionDto);
    }
}
