package com.project.sharpyourvoice.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.project.sharpyourvoice.dto.response.AccessTokenResponse;
import com.project.sharpyourvoice.dto.user.GetUserProfileDto;
import com.project.sharpyourvoice.dto.user.GoogleLoginDto;
import com.project.sharpyourvoice.dto.user.LoginDto;
import com.project.sharpyourvoice.dto.user.RegisterDto;
import com.project.sharpyourvoice.remote.UserApiService;
import com.project.sharpyourvoice.repository.UserRepository;
import com.project.sharpyourvoice.response.DataResponse;

public class UserViewModel extends AndroidViewModel {

    private final UserRepository userRepository;
    private final MutableLiveData<AccessTokenResponse> loginResult = new MutableLiveData<>();
    private final MutableLiveData<DataResponse<Object>> registerResult = new MutableLiveData<>();
    private final MutableLiveData<DataResponse<GetUserProfileDto.GUPResponse>> userProfile = new MutableLiveData<>();


    public UserViewModel(@NonNull Application application) {
        super(application);
        this.userRepository = new UserRepository();
    }
    public void login(LoginDto loginDto) {
        userRepository.login(loginDto).observeForever(loginResult::setValue);
    }
    public void register(RegisterDto registerDto) {
        userRepository.register(registerDto).observeForever(registerResult::setValue);
    }

    public LiveData<DataResponse<GetUserProfileDto.GUPResponse>> getUserProfile() {
        return userProfile;
    }

    public void fetchUserProfile(String userId) {
        userRepository.getUserProfile().observeForever(response -> {
            userProfile.postValue(response);
        });
    }

    public LiveData<AccessTokenResponse> getLoginResult() {
        return loginResult;
    }
    public LiveData<DataResponse<Object>> getRegisterResult() {
        return registerResult;
    }
    public LiveData<Boolean> logout() {
        return userRepository.logout();
    }
}
