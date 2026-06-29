package com.kelbytes.bookwise;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.auth0.android.jwt.Claim;
import com.auth0.android.jwt.JWT;
import com.kelbytes.bookwise.auth.LoginActivity;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences sharedPref = getSharedPreferences(getString(R.string.preference_file_key), Context.MODE_PRIVATE);
        String token = sharedPref.getString(Constants.PREF_ACCESS_TOKEN, null);

        if (token == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView greetingText = findViewById(R.id.custom_greeting);
        JWT jwt = new JWT(token);
        Claim userName = jwt.getClaim("name");
        String userFirstName = Utils.getFirstName(userName.asString());
        greetingText.setText(
                getString(R.string.greeting, userFirstName)
        );

        RecyclerView bookGenreRecyclerView = findViewById(R.id.book_genres);
        bookGenreRecyclerView.setLayoutManager(new LinearLayoutManager(this));


        ApiClient.apiClient.getBooks().enqueue(new Callback<BookResponse>() {
            @Override
            public void onResponse(@NonNull Call<BookResponse> call, @NonNull Response<BookResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    BookResponse bookResponse = response.body();
                    List<GenreRows> genreRows = bookResponse.getData();

                    if (genreRows != null && !genreRows.isEmpty()) {
                        Book featuredBook = genreRows.get(0).getBooks().get(0);
                        // set up featured book UI here

                        GenreRowsAdapter genreRowsAdapter = new GenreRowsAdapter(genreRows);

                        bookGenreRecyclerView.setAdapter(genreRowsAdapter);
                    }
                } else {
                    // handle error
                }
            }

            @Override
            public void onFailure(@NonNull Call<BookResponse> call, @NonNull Throwable t) {
                Log.e("HomeFragment", "Failed to fetch books", t);
            }
        });
    }
}