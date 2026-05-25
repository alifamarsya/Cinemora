package com.example.cinemora.ui;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.cinemora.R;
import com.example.cinemora.adapter.FilmAdapter;
import com.example.cinemora.api.ApiClient;
import com.example.cinemora.api.ApiService;
import com.example.cinemora.model.Film;
import com.example.cinemora.model.MovieResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeFragment extends Fragment {

    RecyclerView recyclerView;

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Menggunakan ID yang ada di fragment_home.xml (rvMostWatched)
        recyclerView = view.findViewById(R.id.rvMostWatched);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));

        getMovies();

        return view;
    }

    private void getMovies() {

        ApiService apiService = ApiClient.getClient().create(ApiService.class);

        // Pastikan API_KEY_KAMU diganti dengan key asli dari TMDB jika ingin data tampil
        Call<MovieResponse> call =
                apiService.getPopularMovies("b737fb642b99d1b40f1236abd51be4b7");


        call.enqueue(new Callback<MovieResponse>() {
            @Override
            public void onResponse(Call<MovieResponse> call,
                                   Response<MovieResponse> response) {

                if (response.isSuccessful() && response.body() != null) {

                    List<Film> films = response.body().getResults();

                    // Constructor FilmAdapter hanya menerima 1 parameter (List<Film>)
                    FilmAdapter adapter = new FilmAdapter(films);

                    recyclerView.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<MovieResponse> call, Throwable t) {

                if (getContext() != null) {
                    Toast.makeText(getContext(),
                            "Gagal mengambil data",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
