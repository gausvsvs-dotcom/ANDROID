package com.example.crud_mysql_android.network;

import com.example.crud_mysql_android.data.ApiResponse;
import com.example.crud_mysql_android.data.Biodata;

import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.HTTP;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Query;

public interface ApiService {

    @GET("biodata/read.php")
    Call<List<Biodata>> getAllBiodata();

    @GET("biodata/read_one.php")
    Call<Biodata> getBiodataById(@Query("id") int id);

    @POST("biodata/create.php")
    Call<ApiResponse> createBiodata(@Body Biodata biodata);

    @PUT("biodata/update.php")
    Call<ApiResponse> updateBiodata(@Body Biodata biodata);

    @HTTP(
            method = "DELETE",
            path = "biodata/delete.php",
            hasBody = true
    )
    Call<ApiResponse> deleteBiodata(@Body Map<String, Integer> body);
}