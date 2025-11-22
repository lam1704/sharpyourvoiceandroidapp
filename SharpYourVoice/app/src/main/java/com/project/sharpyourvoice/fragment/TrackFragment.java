package com.project.sharpyourvoice.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.project.sharpyourvoice.R;
import com.project.sharpyourvoice.adapter.TrackAdapter;
import com.project.sharpyourvoice.viewmodel.TrackViewModel;

public class TrackFragment extends Fragment {

    private TrackViewModel trackViewModel;
    private RecyclerView rvFeatureTrack, rvReleaseTrack, rvRecentlyPlayed;
    private TrackAdapter featureAdapter, releaseAdapter, historyAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_track, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        trackViewModel = new ViewModelProvider(this).get(TrackViewModel.class);
        setupRecyclerViews(view);
        setupObservers();
        fetchData();
    }

    private void setupRecyclerViews(View view) {

        rvFeatureTrack = view.findViewById(R.id.rv_feature_track);
        featureAdapter = new TrackAdapter();
        rvFeatureTrack.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvFeatureTrack.setAdapter(featureAdapter);
        rvReleaseTrack = view.findViewById(R.id.rv_release_track);
        releaseAdapter = new TrackAdapter();
        rvReleaseTrack.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvReleaseTrack.setAdapter(releaseAdapter);
        rvRecentlyPlayed = view.findViewById(R.id.rv_recently_played);
        historyAdapter = new TrackAdapter();
        rvRecentlyPlayed.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvRecentlyPlayed.setAdapter(historyAdapter);
    }

    private void setupObservers() {
        trackViewModel.getRecommendedTracks().observe(getViewLifecycleOwner(), tracks -> {
            if (tracks != null) {
                featureAdapter.setTracks(tracks);
            }
        });

        trackViewModel.getNewReleaseTracks().observe(getViewLifecycleOwner(), tracks -> {
            if (tracks != null) {
                releaseAdapter.setTracks(tracks);
            }
        });
        trackViewModel.getHistoryTracks().observe(getViewLifecycleOwner(), tracks -> {
            if (tracks != null) {
                historyAdapter.setTracks(tracks);
            }
        });
    }

    private void fetchData() {
        trackViewModel.fetchRecommendedTracks("CURRENT_USER_ID", 1, 9);
        trackViewModel.fetchNewReleaseTracks(1, 9);
        trackViewModel.fetchHistoryTracks(9);
    }
}
