package com.example.exerciseweek10;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {

    public static List<Movie> loadMoviesFromJson(Context context) {
        List<Movie> movieList = new ArrayList<>();
        InputStream inputStream = null;
        BufferedReader reader = null;

        try {
            // 1. Open the movies.json file from res/raw
            inputStream = context.getResources().openRawResource(R.raw.movies);

            // 2. Read the file content into a StringBuilder
            reader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder jsonBuilder = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                jsonBuilder.append(line);
            }
            String jsonString = jsonBuilder.toString();

            // 3. Parse the JSON array from the string
            JSONArray jsonArray = new JSONArray(jsonString);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject movieObj = jsonArray.getJSONObject(i);

                String title = null;
                if (movieObj.has("title") && !movieObj.isNull("title")) {
                    title = movieObj.optString("title", "Unknown Title");
                }

                int year = 0;
                if (movieObj.has("year")) {
                    try {
                        year = movieObj.getInt("year");
                    } catch (Exception e) {
                        Log.e("JsonUtils", "Invalid year format for movie: " + title, e);
                    }
                }

                String genre = null;
                if (movieObj.has("genre") && !movieObj.isNull("genre")) {
                    genre = movieObj.optString("genre", "Unknown Genre");
                }

                int posterResId = 0;
                if (movieObj.has("poster") && !movieObj.isNull("poster")) {
                    String posterName = movieObj.optString("poster", null);
                    if (posterName != null) {
                        int resId = context.getResources().getIdentifier(
                                posterName, "drawable", context.getPackageName());
                        if (resId != 0) {
                            posterResId = resId;
                        }
                    }
                }

                Movie movie = new Movie(title, year, genre, posterResId);
                movieList.add(movie);
            }

        } catch (Resources.NotFoundException e) {
            // Handle the case where the JSON file is not found
            Log.e("JsonUtils", "movies.json not found", e);
        } catch (JSONException e) {
            // Handle JSON parsing errors
            Log.e("JsonUtils", "JSON parsing error", e);
        } catch (IOException e) {
            // Handle IO errors
            Log.e("JsonUtils", "IO error", e);
        } finally {
            // Close the reader and input stream
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    Log.e("JsonUtils", "Error closing reader", e);
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    Log.e("JsonUtils", "Error closing inputStream", e);
                }
            }
        }

        return movieList;
    }
}
