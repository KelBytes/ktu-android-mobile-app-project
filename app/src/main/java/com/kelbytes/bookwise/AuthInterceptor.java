package com.kelbytes.bookwise;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import androidx.annotation.NonNull;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class AuthInterceptor implements Interceptor {
    public interface TokenProvider {
        String getToken();
    }

    private final TokenProvider tokenProvider;

    public AuthInterceptor(TokenProvider tokenProvider) {
        this.tokenProvider = tokenProvider;
    }

    @NonNull
    @Override
    public Response intercept(Chain chain) throws IOException {

        String token = tokenProvider.getToken();

        Request originalRequest = chain.request();

        // 1. Fetch token from your preference storage utility
        Log.d("AuthInterceptor", "Token: " + token);

        // 2. If token exists, clone request and inject header
        if (token != null && !token.isEmpty()) {
            Request newRequest = originalRequest.newBuilder()
                    .header("Authorization", "Bearer " + token)
                    .build();
            return chain.proceed(newRequest);
        }

        // 3. If no token (pre-login), proceed with the original request
        return chain.proceed(originalRequest);
    }
}

