package com.example.exerciseweek10;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView movieRecyclerView;
    private TextView errorTextView;
    private MovieAdapter movieAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find views from the layout
        movieRecyclerView = findViewById(R.id.movieRecyclerView);
        errorTextView = findViewById(R.id.errorTextView);

        // Set a LinearLayoutManager for the RecyclerView
        movieRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Load and display movie data from the JSON file
        loadMovies();
    }

    // Load movies and update the UI
    private void loadMovies() {
        List<Movie> movies = JsonUtils.loadMoviesFromJson(this);

        if (movies != null && !movies.isEmpty()) {
            // If data is available, set up the adapter and show the RecyclerView
            movieAdapter = new MovieAdapter(movies);
            movieRecyclerView.setAdapter(movieAdapter);

            movieRecyclerView.setVisibility(View.VISIBLE);
            errorTextView.setVisibility(View.GONE);
        } else {
            // If no data or error occurs, show an error message
            movieRecyclerView.setVisibility(View.GONE);
            errorTextView.setVisibility(View.VISIBLE);
            errorTextView.setText("Failed to load movies or no data available.");
        }
    }
}
