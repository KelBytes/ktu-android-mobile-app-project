package com.kelbytes.bookwise;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class GenreRowsAdapter extends RecyclerView.Adapter<GenreRowsAdapter.GenreRowsViewHolder> {
    private List<GenreRows> genreRowsList;
    private RecyclerView.RecycledViewPool viewPool = new RecyclerView.RecycledViewPool();

    public GenreRowsAdapter(List<GenreRows> genreRowsList) {
        this.genreRowsList = genreRowsList;
    }

    @NonNull
    @Override
    public GenreRowsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.genre_item, parent, false);
        return new GenreRowsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GenreRowsViewHolder holder, int position) {
        GenreRows genreRows = genreRowsList.get(position);
        holder.textView.setText(genreRows.getGenre());
        LinearLayoutManager layoutManager = new LinearLayoutManager(holder.bookRecyclerView.getContext(),
                LinearLayoutManager.HORIZONTAL,
                false
        );
        layoutManager.setInitialPrefetchItemCount(genreRows.getBooks().size());

        BookAdapter bookAdapter = new BookAdapter(genreRows.getBooks());
        holder.bookRecyclerView.setLayoutManager(layoutManager);
        holder.bookRecyclerView.setAdapter(bookAdapter);
        holder.bookRecyclerView.setRecycledViewPool(viewPool);
    }

    @Override
    public int getItemCount() {
        return genreRowsList.size();
    }

    public static class GenreRowsViewHolder extends RecyclerView.ViewHolder {
        TextView textView;
        RecyclerView bookRecyclerView;

        public GenreRowsViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.genre_text);
            bookRecyclerView = itemView.findViewById(R.id.books_recycler_view);
        }
    }
}
