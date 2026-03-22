package com.example.week10;

import android.content.Context;

public class Movie {
    private String title;
    private int year;
    private String genre;
    private String posterResource;

    Movie(String title, int year, String genre, String posterResource){
        this.title = title;
        this.year = year;
        this.genre = genre;
        this.posterResource = posterResource;
    }

    public String getTitle(){
        return this.title;
    }

    public int getYear(){
        return this.year;
    }

    public String getGenre(){
        return this.genre;
    }

    public int getPosterResource(Context context) {
        return context.getResources().getIdentifier(
                posterResource,
                "drawable",
                context.getPackageName()
        );
    }


}
