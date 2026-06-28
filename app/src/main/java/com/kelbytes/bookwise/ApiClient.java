package com.kelbytes.bookwise;

import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    static Retrofit retrofit = new Retrofit.Builder()
            .baseUrl("http://192.168.0.4:3000")
            .addConverterFactory(GsonConverterFactory.create())
            .build();

    public static ApiClientInterface apiClient = retrofit.create(ApiClientInterface.class);
}
