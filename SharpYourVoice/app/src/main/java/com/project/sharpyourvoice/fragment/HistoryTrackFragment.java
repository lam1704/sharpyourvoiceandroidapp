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

import com.project.sharpyourvoice.R;
import com.project.sharpyourvoice.adapter.TrackAdapter;
import com.project.sharpyourvoice.dto.user.GetUserProfileDto;
import com.project.sharpyourvoice.dto.track.TrackDto;
import com.project.sharpyourvoice.utils.Converter;
import com.project.sharpyourvoice.viewmodel.UserViewModel;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HistoryTrackFragment extends Fragment {

    private UserViewModel userViewModel;

    private RecyclerView rv1DayAgo, rv2DaysAgo;
    private TextView header1DayAgo, header2DaysAgo;
    private TrackAdapter adapter1DayAgo, adapter2DaysAgo;
    private ImageView backArrow;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_track_history, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        userViewModel = new ViewModelProvider(requireActivity()).get(UserViewModel.class);
        findViews(view);
        setupRecyclerViews();
        setupClickListeners();
        setupObservers();

        userViewModel.fetchUserProfile("some_user_id");
    }

    private void findViews(View view) {
        backArrow = view.findViewById(R.id.detail_back_arrow);
        header1DayAgo = view.findViewById(R.id.header_1_day_ago);
        rv1DayAgo = view.findViewById(R.id.rv_1_day_ago);
        header2DaysAgo = view.findViewById(R.id.header_2_days_ago);
        rv2DaysAgo = view.findViewById(R.id.rv_2_days_ago);
    }

    private void setupRecyclerViews() {
        adapter1DayAgo = new TrackAdapter();
        rv1DayAgo.setLayoutManager(new LinearLayoutManager(getContext()));
        rv1DayAgo.setAdapter(adapter1DayAgo);

        adapter2DaysAgo = new TrackAdapter();
        rv2DaysAgo.setLayoutManager(new LinearLayoutManager(getContext()));
        rv2DaysAgo.setAdapter(adapter2DaysAgo);
    }

    private void setupClickListeners() {
        backArrow.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });
    }

    private void setupObservers() {
        userViewModel.getUserProfile().observe(getViewLifecycleOwner(), response -> {
            if (response != null && response.isSuccess() && response.getData() != null) {
                List<GetUserProfileDto.GUPHistory> history = response.getData().getListeningHistory();
                processAndDisplayHistory(history);
            } else {
                Toast.makeText(getContext(), "Failed to load history", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void processAndDisplayHistory(List<GetUserProfileDto.GUPHistory> history) {
        if (history == null || history.isEmpty()) {
            header1DayAgo.setVisibility(View.GONE);
            rv1DayAgo.setVisibility(View.GONE);
            header2DaysAgo.setVisibility(View.GONE);
            rv2DaysAgo.setVisibility(View.GONE);
            return;
        }

        LocalDate today = LocalDate.now();

        Map<Long, List<GetUserProfileDto.GUPHistory>> groupedByDaysAgo = history.stream()
                .collect(Collectors.groupingBy(h -> {
                    ZonedDateTime playedAt = ZonedDateTime.parse(h.getPlayedAt());
                    return ChronoUnit.DAYS.between(playedAt.toLocalDate(), today);
                }));

        List<GetUserProfileDto.GUPHistory> history1DayAgo = groupedByDaysAgo.get(1L);
        if (history1DayAgo != null && !history1DayAgo.isEmpty()) {
            header1DayAgo.setText("Yesterday");
            adapter1DayAgo.submitList(Converter.convertHistoryToTrackDto(history1DayAgo));
            header1DayAgo.setVisibility(View.VISIBLE);
            rv1DayAgo.setVisibility(View.VISIBLE);
        } else {
            header1DayAgo.setVisibility(View.GONE);
            rv1DayAgo.setVisibility(View.GONE);
        }

        List<GetUserProfileDto.GUPHistory> history2DaysAgo = groupedByDaysAgo.get(2L);
        if (history2DaysAgo != null && !history2DaysAgo.isEmpty()) {
            header2DaysAgo.setText("2 days ago");
            adapter2DaysAgo.submitList(Converter.convertHistoryToTrackDto(history2DaysAgo));
            header2DaysAgo.setVisibility(View.VISIBLE);
            rv2DaysAgo.setVisibility(View.VISIBLE);
        } else {
            header2DaysAgo.setVisibility(View.GONE);
            rv2DaysAgo.setVisibility(View.GONE);
        }

    }

}
