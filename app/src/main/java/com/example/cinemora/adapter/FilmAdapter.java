package com.example.cinemora.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.cinemora.R;
import com.example.cinemora.model.Film;

import java.util.List;

public class FilmAdapter extends RecyclerView.Adapter<FilmAdapter.ViewHolder> {

    private List<Film> filmList;
    private boolean isGridMode = true;

    // Constructor taking only the list to match ExploreFragment usage
    public FilmAdapter(List<Film> filmList) {
        this.filmList = filmList;
    }

    public void setGridMode(boolean gridMode) {
        isGridMode = gridMode;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layoutRes = isGridMode ? R.layout.item_film : R.layout.item_film_list;
        View view = LayoutInflater.from(parent.getContext()).inflate(layoutRes, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Film film = filmList.get(position);

        holder.tvJudul.setText(film.getJudul());
        
        if (holder.tvSub != null) {
            holder.tvSub.setText(film.getTahun());
        }
        
        if (holder.tvRating != null) {
            holder.tvRating.setText(String.valueOf(film.getRating()));
        }
        
        if (holder.tvDurasi != null) {
            holder.tvDurasi.setText(film.getDurasi());
        }

        // Handle both drawable resources and TMDB URLs
        if (film.getPosterRes() != 0) {
            holder.ivFilm.setImageResource(film.getPosterRes());
        } else if (film.getPoster() != null) {
            Glide.with(holder.itemView.getContext())
                    .load("https://image.tmdb.org/t/p/w500" + film.getPoster())
                    .into(holder.ivFilm);
        }
    }

    @Override
    public int getItemCount() {
        return filmList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJudul, tvSub, tvRating, tvDurasi;
        ImageView ivFilm;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvJudul = itemView.findViewById(R.id.tvJudul);
            tvSub = itemView.findViewById(R.id.tvSub);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvDurasi = itemView.findViewById(R.id.tvDurasi);
            ivFilm = itemView.findViewById(R.id.ivFilm);
        }
    }
}
