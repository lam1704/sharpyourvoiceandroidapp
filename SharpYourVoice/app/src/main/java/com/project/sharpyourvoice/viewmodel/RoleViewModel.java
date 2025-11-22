package com.project.sharpyourvoice.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.project.sharpyourvoice.dto.role.*;
import com.project.sharpyourvoice.repository.RoleRepository;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

public class RoleViewModel extends AndroidViewModel {

    private final RoleRepository roleRepository;

    public RoleViewModel(@NonNull Application application) {
        super(application);
        this.roleRepository = new RoleRepository();
    }

    public LiveData<DataResponse<Object>> addRole(AddRoleDto addRoleDto) {
        return roleRepository.addRole(addRoleDto);
    }

    public LiveData<DataResponse<List<GetAllRoleDto>>> getAllRoles() {
        return roleRepository.getAllRoles();
    }

    public LiveData<DataResponse<Object>> addRoleFeature(AddRoleFeatureDto addRoleFeatureDto) {
        return roleRepository.addRoleFeature(addRoleFeatureDto);
    }

    public LiveData<DataResponse<Object>> inactiveRoleFeature(InactiveRoleFeatureDto inactiveRoleFeatureDto) {
        return roleRepository.inactiveRoleFeature(inactiveRoleFeatureDto);
    }

    public LiveData<DataResponse<Object>> removeRoleFeature(InactiveRoleFeatureDto inactiveRoleFeatureDto) {
        return roleRepository.removeRoleFeature(inactiveRoleFeatureDto);
    }

    public LiveData<DataResponse<List<GetRoleClaimsDto.Response>>> getRoleClaims(int roleId) {
        return roleRepository.getRoleClaims(roleId);
    }
}
