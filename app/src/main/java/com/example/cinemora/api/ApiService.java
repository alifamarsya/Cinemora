package com.example.cinemora.api;

import com.example.cinemora.model.MovieResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {

    @GET("movie/popular")
    Call<MovieResponse> getPopularMovies(
            @Query("b737fb642b99d1b40f1236abd51be4b7") String apiKey
    );

    @GET("movie/top_rated")
    Call<MovieResponse> getTopRatedMovies(
            @Query("b737fb642b99d1b40f1236abd51be4b7") String apiKey
    );

    @GET("movie/upcoming")
    Call<MovieResponse> getUpcomingMovies(
            @Query("b737fb642b99d1b40f1236abd51be4b7") String apiKey
    );

    @GET("trending/movie/day")
    Call<MovieResponse> getTrendingMovies(
            @Query("b737fb642b99d1b40f1236abd51be4b7") String apiKey
    );

    @GET("search/movie")
    Call<MovieResponse> searchMovies(
            @Query("b737fb642b99d1b40f1236abd51be4b7") String apiKey,
            @Query("query") String query
    );
}
