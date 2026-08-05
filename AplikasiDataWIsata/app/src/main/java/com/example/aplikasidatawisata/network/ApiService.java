package com.example.aplikasidatawisata.network;

import com.example.aplikasidatawisata.data.ApiResponse;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {

    // Menampilkan semua wisata
    @GET("wisata/read.php")
    Call<ApiResponse> getWisata();

    // Pencarian wisata
    @GET("wisata/search.php")
    Call<ApiResponse> searchWisata(
            @Query("keyword") String keyword
    );

    // Tambah wisata
    @FormUrlEncoded
    @POST("wisata/create.php")
    Call<ApiResponse> tambahWisata(
            @Field("nama_tempat") String namaTempat,
            @Field("kota") String kota,
            @Field("harga_tiket") int hargaTiket,
            @Field("jam_operasional") String jamOperasional,
            @Field("deskripsi") String deskripsi
    );

    // Update wisata
    @FormUrlEncoded
    @POST("wisata/update.php")
    Call<ApiResponse> updateWisata(
            @Field("id") int id,
            @Field("nama_tempat") String namaTempat,
            @Field("kota") String kota,
            @Field("harga_tiket") int hargaTiket,
            @Field("jam_operasional") String jamOperasional,
            @Field("deskripsi") String deskripsi
    );

    // Hapus wisata
    @FormUrlEncoded
    @POST("wisata/delete.php")
    Call<ApiResponse> hapusWisata(
            @Field("id") int id
    );
}