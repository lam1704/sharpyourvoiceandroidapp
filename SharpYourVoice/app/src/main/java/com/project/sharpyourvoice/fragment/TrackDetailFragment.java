package com.project.sharpyourvoice.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.project.sharpyourvoice.R;
import com.project.sharpyourvoice.dto.track.GetTrackByIdDto;
import com.project.sharpyourvoice.viewmodel.TrackViewModel;

import java.util.stream.Collectors;

public class TrackDetailFragment extends Fragment {

    // Key for passing the track ID as an argument
    private static final String ARG_TRACK_ID = "track_id";

    private TrackViewModel trackViewModel;
    private int trackId;

    // UI Components
    private ImageView trackCover;
    private ImageView backArrow;
    private TextView trackTitle;
    private TextView artistName;
    private SeekBar seekBar;
    private TextView timeCurrent;
    private TextView timeTotal;

    public static TrackDetailFragment newInstance(int trackId) {
        TrackDetailFragment fragment = new TrackDetailFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_TRACK_ID, trackId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            trackId = getArguments().getInt(ARG_TRACK_ID);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_track_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        trackViewModel = new ViewModelProvider(this).get(TrackViewModel.class);
        findViews(view);
        setupClickListeners();
        setupObserver();
        if (trackId > 0) {
            trackViewModel.getTrackDetails(trackId);
        }
    }

    private void findViews(View view) {
        trackCover = view.findViewById(R.id.track_cover);
        backArrow = view.findViewById(R.id.detail_back_arrow);
        trackTitle = view.findViewById(R.id.player_track_title);
        artistName = view.findViewById(R.id.player_artist);
        seekBar = view.findViewById(R.id.track_seek_bar);
        timeCurrent = view.findViewById(R.id.time_current);
        timeTotal = view.findViewById(R.id.time_total);
    }

    private void setupClickListeners() {
        backArrow.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });

        // add button (play, skip, previous, next, shuffle, repeat after)
    }

    private void setupObserver() {
        trackViewModel.getTrackDetails(trackId).observe(getViewLifecycleOwner(), response -> {
            if (response != null && response.isSuccess() && response.getData() != null) {
                updateUi(response.getData());
            } else {
                if (getContext() != null) {
                    Toast.makeText(getContext(), "Failed to load track details", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void updateUi(GetTrackByIdDto.GetTrackByIdResponse track) {
        trackTitle.setText(track.getOriginalTitle());

        if (track.getTrackArtists() != null && !track.getTrackArtists().isEmpty()) {
            String artists = track.getTrackArtists().stream()
                    .map(GetTrackByIdDto.GetTrackByIdArtist::getName)
                    .collect(Collectors.joining(", "));
            artistName.setText(artists);
        } else {
            artistName.setText("Unknown Artist");
        }

        if (getContext() != null) {
            Glide.with(getContext())
                    .load(track.getCoverImageURL())
                    .placeholder(R.drawable.ic_image_placeholder_large)
                    .error(R.drawable.ic_image_placeholder_large)
                    .into(trackCover);
        }

    }
}
