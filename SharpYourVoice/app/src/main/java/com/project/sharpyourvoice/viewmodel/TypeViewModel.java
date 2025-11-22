package com.project.sharpyourvoice.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.project.sharpyourvoice.dto.type.AddTypeDto;
import com.project.sharpyourvoice.dto.type.GetAllTypesDto;
import com.project.sharpyourvoice.dto.type.GetTypeByIdDto;
import com.project.sharpyourvoice.dto.type.UpdateTypeDto;
import com.project.sharpyourvoice.repository.TypeRepository;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

public class TypeViewModel extends AndroidViewModel {

    private final TypeRepository typeRepository;

    public TypeViewModel(@NonNull Application application) {
        super(application);
        this.typeRepository = new TypeRepository();
    }

    public LiveData<DataResponse<List<GetAllTypesDto>>> getAllTypes(int page, int size, String searchTerm, String orderBy, boolean descending) {
        return typeRepository.getAllTypes(page, size, searchTerm, orderBy, descending);
    }

    public LiveData<DataResponse<GetTypeByIdDto.GTBIResponse>> getTypeById(int typeId) {
        return typeRepository.getTypeById(typeId);
    }

    public LiveData<DataResponse<Object>> createType(AddTypeDto createTypeDto) {
        return typeRepository.createType(createTypeDto);
    }

    public LiveData<DataResponse<Object>> updateType(UpdateTypeDto updateTypeDto) {
        return typeRepository.updateType(updateTypeDto);
    }

    public LiveData<DataResponse<Object>> deleteType(int typeId) {
        return typeRepository.deleteType(typeId);
    }
}
