package com.kelbytes.bookwise;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiClientInterface {
    @GET("/api/mobile/health")
    Call<Health> checkApiHealth();

    @POST("/api/mobile/auth/login")
    Call<LoginResponse> login(@Body LoginRequest loginRequestBody);
}