package com.project.sharpyourvoice.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.project.sharpyourvoice.dto.artist.CreateArtistDto;
import com.project.sharpyourvoice.dto.artist.EditArtistDto;
import com.project.sharpyourvoice.dto.artist.GetArtistDetailsDto;
import com.project.sharpyourvoice.dto.artist.GetArtistsListDto;
import com.project.sharpyourvoice.repository.ArtistRepository;
import com.project.sharpyourvoice.response.DataResponse;

import java.util.List;

public class ArtistViewModel extends AndroidViewModel {

    private final ArtistRepository artistRepository;
    public ArtistViewModel(@NonNull Application application) {
        super(application);
        this.artistRepository = new ArtistRepository();
    }

    public LiveData<DataResponse<List<GetArtistsListDto>>> getArtistList(int page, int size, String searchTerm, String orderBy, boolean descending) {
        return artistRepository.getArtistList(page, size, searchTerm, orderBy, descending);
    }

    public LiveData<DataResponse<GetArtistDetailsDto>> getArtistDetails(int artistId) {
        return artistRepository.getArtistDetails(artistId);
    }

    public LiveData<DataResponse<CreateArtistDto>> createArtist(CreateArtistDto createArtistDto) {
        return artistRepository.createArtist(createArtistDto);
    }

    public LiveData<DataResponse<EditArtistDto>> updateArtist(EditArtistDto editArtistDto) {
        return artistRepository.updateArtist(editArtistDto);
    }

    public LiveData<DataResponse<Boolean>> deleteArtist(int artistId) {
        return artistRepository.deleteArtist(artistId);
    }
}
