package com.kelbytes.bookwise;

import com.kelbytes.bookwise.auth.LoginRequest;
import com.kelbytes.bookwise.auth.LoginResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiClientInterface {
    @GET("health")
    Call<Health> checkApiHealth();

    @POST("auth/login")
    Call<LoginResponse> login(@Body LoginRequest loginRequestBody);

    @GET("books")
    Call<BookResponse> getBooks();
}