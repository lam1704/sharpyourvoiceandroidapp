package com.project.sharpyourvoice.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.project.sharpyourvoice.dto.user.BulkImportResultDto;
import com.project.sharpyourvoice.dto.user.CreateUserDto;
import com.project.sharpyourvoice.dto.user.UserDetailsDto;
import com.project.sharpyourvoice.dto.user.UserListDto;
import com.project.sharpyourvoice.repository.ManagementRepository;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

import okhttp3.MultipartBody;

public class ManagementViewModel extends AndroidViewModel {

    private final ManagementRepository managementRepository;

    public ManagementViewModel(@NonNull Application application) {
        super(application);
        this.managementRepository = new ManagementRepository();
    }

    public LiveData<DataResponse<List<UserListDto>>> getUsers(int page, int size, String searchTerm, String orderBy, boolean descending) {
        return managementRepository.getUsers(page, size, searchTerm, orderBy, descending);
    }

    public LiveData<DataResponse<UserDetailsDto>> getUserById(String id) {
        return managementRepository.getUserById(id);
    }

    public LiveData<DataResponse<Boolean>> addUser(CreateUserDto createUserDto) {
        return managementRepository.addUser(createUserDto);
    }

    public LiveData<DataResponse<BulkImportResultDto>> importUsers(MultipartBody.Part file) {
        return managementRepository.importUsers(file);
    }

    public LiveData<DataResponse<Boolean>> activateUser(String id) {
        return managementRepository.activateUser(id);
    }

    public LiveData<DataResponse<Boolean>> inactivateUser(String id) {
        return managementRepository.inactivateUser(id);
    }

    public LiveData<DataResponse<Boolean>> deleteUser(String id) {
        return managementRepository.deleteUser(id);
    }
}
