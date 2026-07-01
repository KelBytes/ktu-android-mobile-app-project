package com.kelbytes.bookwise;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    static AuthInterceptor authInterceptor = new AuthInterceptor(PreferenceManager::getAccessToken);
    static HttpLoggingInterceptor logging = new HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.HEADERS);

    static OkHttpClient okHttpClient = new OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(logging)
            .build();
    static Retrofit retrofit = new Retrofit.Builder()
            .baseUrl("https://fullstack-library-zeta.vercel.app/api/mobile/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build();

    public static ApiClientInterface apiClient = retrofit.create(ApiClientInterface.class);
}
