package com.kelbytes.bookwise;

import androidx.annotation.NonNull;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class AuthInterceptor implements Interceptor {

    @NonNull
    @Override
    public Response intercept(Chain chain) throws IOException {
        Request originalRequest = chain.request();

        // 1. Fetch token from your preference storage utility
        String token = PreferenceManager.getAccessToken();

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

