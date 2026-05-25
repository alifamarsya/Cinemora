package com.example.cinemora.model;

import com.google.gson.annotations.SerializedName;

public class Film {

    @SerializedName("title")
    private String judul;

    @SerializedName("overview")
    private String deskripsi;

    @SerializedName("poster_path")
    private String poster;

    private String tahun;
    private String genre;
    private int posterRes;
    private double rating;
    private String durasi;

    // Constructor kosong untuk GSON/Retrofit
    public Film() {}

    // Constructor lengkap untuk data manual di ExploreFragment
    public Film(String judul, String tahun, String genre, int posterRes, double rating, String durasi) {
        this.judul = judul;
        this.tahun = tahun;
        this.genre = genre;
        this.posterRes = posterRes;
        this.rating = rating;
        this.durasi = durasi;
    }

    public String getJudul() { return judul; }
    public String getDeskripsi() { return deskripsi; }
    public String getPoster() { return poster; }
    public String getTahun() { return tahun; }
    public String getGenre() { return genre; }
    public int getPosterRes() { return posterRes; }
    public double getRating() { return rating; }
    public String getDurasi() { return durasi; }
}