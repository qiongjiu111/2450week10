package com.example.exerciseweek10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private List<Movie> movieList;

    // Constructor to initialize the movie list
    public MovieAdapter(List<Movie> movieList) {
        this.movieList = movieList;
    }

    public void updateMovies(List<Movie> newMovies) {
        this.movieList = newMovies;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movieList.get(position);
        holder.bind(movie);
    }

    @Override
    public int getItemCount() {
        return (movieList == null) ? 0 : movieList.size();
    }

    // ViewHolder class to hold views for each movie item
    static class MovieViewHolder extends RecyclerView.ViewHolder {
        ImageView posterImageView;
        TextView titleTextView;
        TextView yearTextView;
        TextView genreTextView;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            // Find item views by their IDs
            posterImageView = itemView.findViewById(R.id.posterImageView);
            titleTextView   = itemView.findViewById(R.id.titleTextView);
            yearTextView    = itemView.findViewById(R.id.yearTextView);
            genreTextView   = itemView.findViewById(R.id.genreTextView);
        }

        // Bind movie data to the views
        public void bind(Movie movie) {
            if (movie.getPosterResId() == 0) {
                posterImageView.setVisibility(View.GONE);
            } else {
                posterImageView.setVisibility(View.VISIBLE);
                posterImageView.setImageResource(movie.getPosterResId());
            }

            // Set the movie title
            titleTextView.setText(movie.getTitle());
            // Set the movie year; if 0, show "Unknown Year"
            if (movie.getYear() == 0) {
                yearTextView.setText("Unknown Year");
            } else {
                yearTextView.setText(String.valueOf(movie.getYear()));
            }
            // Set the movie genre
            genreTextView.setText(movie.getGenre());
        }
    }
}
