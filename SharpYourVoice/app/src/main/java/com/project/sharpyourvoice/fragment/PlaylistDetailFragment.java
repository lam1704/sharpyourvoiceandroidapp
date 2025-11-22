package com.project.sharpyourvoice.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.project.sharpyourvoice.R;
import com.project.sharpyourvoice.adapter.TrackAdapter;
// Import the DTO and Response classes to handle the data correctly
import com.project.sharpyourvoice.dto.playlist.GetPlaylistDetailsDto;
import com.project.sharpyourvoice.response.DataResponse;
import com.project.sharpyourvoice.viewmodel.PlaylistViewModel;

public class PlaylistDetailFragment extends Fragment {

    public static final String ARG_PLAYLIST_ID = "playlist_id";

    private PlaylistViewModel playlistViewModel;
    private TrackAdapter trackAdapter;

    private ImageView backArrow;
    private ImageView playlistCover;
    private TextView playlistNameHeader;
    private RecyclerView recyclerViewTracks;

    private int playlistId;

    public static PlaylistDetailFragment newInstance(int playlistId) {
        PlaylistDetailFragment fragment = new PlaylistDetailFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_PLAYLIST_ID, playlistId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            playlistId = getArguments().getInt(ARG_PLAYLIST_ID);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_playlist_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        playlistViewModel = new ViewModelProvider(this).get(PlaylistViewModel.class);

        findViews(view);
        setupRecyclerView();
        setupClickListeners();
        setupObservers();

        if (playlistId > 0) {
            playlistViewModel.getPlaylistDetails(playlistId);
        } else {
            Toast.makeText(getContext(), "Error: Playlist ID not found.", Toast.LENGTH_SHORT).show();
        }
    }

    private void findViews(View view) {
        backArrow = view.findViewById(R.id.detail_back_arrow);
        playlistCover = view.findViewById(R.id.playlist_cover);
        playlistNameHeader = view.findViewById(R.id.playlist_name_header);
        recyclerViewTracks = view.findViewById(R.id.rv_playlist_tracks);
    }

    private void setupRecyclerView() {
        trackAdapter = new TrackAdapter();
        recyclerViewTracks.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewTracks.setAdapter(trackAdapter);
    }

    private void setupClickListeners() {
        backArrow.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });
    }

// In PlaylistDetailFragment.java

    private void setupObservers() {
        playlistViewModel.getPlaylistDetails(playlistId).observe(getViewLifecycleOwner(), response -> {
            if (response != null && response.isSuccess() && response.getData() != null) {
                GetPlaylistDetailsDto detailsDto = response.getData();
                GetPlaylistDetailsDto.PlaylistDto playlistData = detailsDto.getPlaylist();

                if (playlistData != null) {
                    if (playlistNameHeader != null) {
                        playlistNameHeader.setText(playlistData.getName());
                    }
                    Glide.with(this)
                            .load(playlistData.getCoverImageURL())
                            .placeholder(R.drawable.ic_image_placeholder_large)
                            .error(R.drawable.ic_image_placeholder_large)
                            .into(playlistCover);

                    if (playlistData.getTracks() != null) {
                        // Your TrackAdapter needs to be adapted to handle GetPlaylistDetailsDto.TrackDto
                        // You might need a conversion method here if your adapter expects a different TrackDto.
                        // trackAdapter.submitList(playlistData.getTracks());
                    }
                } else {
                    Toast.makeText(getContext(), "Playlist data is empty.", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(getContext(), "Failed to load playlist details.", Toast.LENGTH_SHORT).show();
            }
        });
    }

}
