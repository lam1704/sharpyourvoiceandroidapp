package com.project.sharpyourvoice.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.project.sharpyourvoice.R;
import com.project.sharpyourvoice.dto.artist.GetArtistsListDto;
import com.project.sharpyourvoice.dto.track.TrackDto;

import java.util.List;
import java.util.stream.Collectors;

public class TrackAdapter extends ListAdapter<TrackDto, TrackAdapter.TrackViewHolder> {

    public TrackAdapter() {
        super(DIFF_CALLBACK);
    }
    @NonNull
    @Override
    public TrackViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_track_list_row, parent, false);
        return new TrackViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TrackViewHolder holder, int position) {
        TrackDto track = getItem(position);
        holder.bind(track);
    }

    public void setTracks(List<TrackDto> tracks) {
    }

    static class TrackViewHolder extends RecyclerView.ViewHolder {
        ImageView trackThumbnail;
        TextView trackTitle;
        TextView trackArtist;

        public TrackViewHolder(@NonNull View itemView) {
            super(itemView);
            trackThumbnail = itemView.findViewById(R.id.track_row_image);
            trackTitle = itemView.findViewById(R.id.track_row_title);
            trackArtist = itemView.findViewById(R.id.track_row_artist);
        }

        public void bind(TrackDto track) {
            trackTitle.setText(track.getOriginalTitle());

            if (track.getTrackArtists() != null && !track.getTrackArtists().isEmpty()) {
                String artistNames = track.getTrackArtists().stream()
                        .map(GetArtistsListDto::getName)
                        .collect(Collectors.joining(", "));
                trackArtist.setText(artistNames);
            } else {
                trackArtist.setText("Unknown Artist");
            }
            Glide.with(itemView.getContext())
                    .load(track.getCoverImageURL())
                    .placeholder(R.drawable.ic_image_placeholder_large)
                    .error(R.drawable.ic_image_placeholder_large)
                    .into(trackThumbnail);
        }
    }

    private static final DiffUtil.ItemCallback<TrackDto> DIFF_CALLBACK = new DiffUtil.ItemCallback<TrackDto>() {
        @Override
        public boolean areItemsTheSame(@NonNull TrackDto oldItem, @NonNull TrackDto newItem) {
            return oldItem.getTrackID() == newItem.getTrackID();
        }

        @Override
        public boolean areContentsTheSame(@NonNull TrackDto oldItem, @NonNull TrackDto newItem) {
            return oldItem.equals(newItem);
        }
    };
}
