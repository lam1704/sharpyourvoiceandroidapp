package com.project.sharpyourvoice.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.project.sharpyourvoice.dto.genre.CreateGenreDto;
import com.project.sharpyourvoice.dto.genre.EditGenreDto;
import com.project.sharpyourvoice.dto.genre.GetGenreDetailsDto;
import com.project.sharpyourvoice.dto.genre.GetGenresListDto;
import com.project.sharpyourvoice.repository.GenreRepository;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

public class GenreViewModel extends AndroidViewModel {

    private final GenreRepository genreRepository;

    public GenreViewModel(@NonNull Application application) {
        super(application);
        this.genreRepository = new GenreRepository();
    }

    public LiveData<DataResponse<List<GetGenresListDto>>> getGenreList(int page, int size, String searchTerm, String orderBy, boolean descending) {
        return genreRepository.getGenreList(page, size, searchTerm, orderBy, descending);
    }

    public LiveData<DataResponse<GetGenreDetailsDto>> getGenreDetails(int genreId) {
        return genreRepository.getGenreDetails(genreId);
    }

    public LiveData<DataResponse<CreateGenreDto.Request>> createGenre(CreateGenreDto.Request createGenreDto) {
        return genreRepository.createGenre(createGenreDto);
    }

    public LiveData<DataResponse<EditGenreDto>> updateGenre(EditGenreDto editGenreDto) {
        return genreRepository.updateGenre(editGenreDto);
    }

    public LiveData<DataResponse<Boolean>> deleteGenre(int genreId) {
        return genreRepository.deleteGenre(genreId);
    }
}
