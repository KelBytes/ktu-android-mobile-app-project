package com.kelbytes.bookwise.auth;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.Gson;
import com.kelbytes.bookwise.ApiClient;
import com.kelbytes.bookwise.Constants;
import com.kelbytes.bookwise.MainActivity;
import com.kelbytes.bookwise.R;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // LoginActivity.java - first thing in onCreate
        SharedPreferences sharedPref = getSharedPreferences(getString(R.string.preference_file_key), Context.MODE_PRIVATE);
        String token = sharedPref.getString(Constants.PREF_ACCESS_TOKEN, null);

        if (token != null) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialButton submitButton = findViewById(R.id.submit_button);
        TextInputLayout emailTextFieldLayout = findViewById(R.id.emailTextFieldLayout);
        TextInputEditText emailTextField = findViewById(R.id.emailTextField);
        TextInputLayout passwordTextFieldLayout = findViewById(R.id.passwordTextFieldLayout);
        TextInputEditText passwordTextField = findViewById(R.id.passwordTextField);
        CircularProgressIndicator loadingIndicator = findViewById(R.id.loading_indicator);



        submitButton.setOnClickListener(view -> login(emailTextField, passwordTextField, emailTextFieldLayout, passwordTextFieldLayout, submitButton, loadingIndicator));
    }

    private void login(TextInputEditText email, TextInputEditText password, TextInputLayout emailLayout, TextInputLayout passwordLayout, MaterialButton submitButton, CircularProgressIndicator loadingIndicator) {
        String userEmail = String.valueOf(email.getText());
        String userPassword = String.valueOf(password.getText());

        emailLayout.setError(null);
        passwordLayout.setError(null);

        if (userEmail.isEmpty()) {
            emailLayout.setError("Email is required");
            return;
        }

        if (userPassword.isEmpty()) {
            passwordLayout.setError("Password is required");
            return;
        }


        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail(userEmail);
        loginRequest.setPassword(userPassword);

        submitButton.setEnabled(false);
        submitButton.setText("");
        loadingIndicator.setVisibility(View.VISIBLE);

        ApiClient.apiClient.login(loginRequest).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(@NonNull Call<LoginResponse> call, @NonNull Response<LoginResponse> response) {
                SharedPreferences sharedPreferences;
                LoginResponse loginResponse = response.body();
                if(response.isSuccessful() && loginResponse != null) {
                    sharedPreferences = getSharedPreferences(getString(R.string.preference_file_key), Context.MODE_PRIVATE);
                    SharedPreferences.Editor sharedPrefEditor = sharedPreferences.edit();

                    sharedPrefEditor.putString(Constants.PREF_ACCESS_TOKEN, loginResponse.getAccessToken());

                    // to save our data with key and value.
                    sharedPrefEditor.apply();

                    startActivity(new Intent(LoginActivity.this, MainActivity.class));
                    finish();
                } else {
                    String message = "Something went wrong, please try again";

                    try(ResponseBody errorBody = response.errorBody()) {
                        if(errorBody != null) {

                            String errorJson = errorBody.string();
                            LoginResponse errorResponse = new Gson().fromJson(errorJson, LoginResponse.class);
                            if (errorResponse != null && errorResponse.getMessage() != null) {
                                message = errorResponse.getMessage();
                            }
                    }
                    } catch (Exception e) {
                        Log.e("LoginActivity", "Failed to parse error body", e);
                    }



                    passwordLayout.setError(message);
                }

                submitButton.setEnabled(true);
                submitButton.setText(R.string.action_log_in_short);
                loadingIndicator.setVisibility(View.GONE);
            }

            @Override
            public void onFailure(@NonNull Call<LoginResponse> call, @NonNull Throwable t) {
                passwordLayout.setError("Something went wrong, please try again");
                submitButton.setEnabled(true);
                submitButton.setText(R.string.action_log_in_short);
                loadingIndicator.setVisibility(View.GONE);
            }
        });
    }
}


//    private void checkApiHealthStatus() {
//        ApiClient.apiClient.checkApiHealth().enqueue(new Callback<Health>() {
//            @Override
//            public void onResponse(Call<Health> call, Response<Health> response) {
//                if (response.isSuccessful() && response.body() != null) {
//                    Health healthStatus = response.body();
//                    Toast.makeText(LoginActivity.this, healthStatus.getMessage(), Toast.LENGTH_SHORT).show();
//                } else {
//                    // The server responded, but with an error code (e.g., 404 or 500)
//                    Toast.makeText(LoginActivity.this, "Server error: " + response.code(), Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<Health> call, Throwable t) {
//                Toast.makeText(LoginActivity.this, t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
//            }
//        });