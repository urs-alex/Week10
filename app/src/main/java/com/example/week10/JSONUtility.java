package com.example.week10;

import static android.content.ContentValues.TAG;

import android.content.Context;
import android.util.Log;

import java.util.List;
import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;


public class JSONUtility {
    static List<Movie> loadMoviesFromJson(Context context){
        List<Movie> movies = new ArrayList<>();
        try{
            String jsonString = readJSONFromAsset(context);
            JSONArray jsonArray = new JSONArray(jsonString);

            for(int i = 0; i < jsonArray.length(); i++){
                JSONObject jsonObject = jsonArray.getJSONObject(i);

                String title = jsonObject.optString("title", "Unknown");
                int year = jsonObject.optInt("year", 0);
                String genre = jsonObject.optString("genre", "Unknown");
                String posterResource = jsonObject.optString("poster", "Unknown");

                Movie movie = new Movie(title, year, genre, posterResource);
                movies.add(movie);
            }
        } catch (IOException e) {
            Log.e(TAG, "File not found.");
        } catch (JSONException e) {
            Log.e(TAG, "JSON parsing error: " + e.getMessage());
        } catch (Exception e) {
            Log.e(TAG, "Unexpected error: " + e.getMessage());
        }

        return movies;
    }

    private static String readJSONFromAsset(Context context) throws IOException {
        InputStream is = context.getAssets().open("movies.json");
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        StringBuilder builder = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            builder.append(line);
        }

        reader.close();
        return builder.toString();
    }

}
