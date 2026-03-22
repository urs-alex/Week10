package com.example.week10;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.viewholder> {

    List<Movie> movies = new ArrayList<>();

    public MovieAdapter(List<Movie> movies){
        this.movies = movies;
    }

    @NonNull
    @Override
    public viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View item = LayoutInflater.from(parent.getContext()).inflate(R.layout.child_item,parent, false);
        return new viewholder(item);
    }

    @Override
    public void onBindViewHolder(@NonNull viewholder holder, int position) {
        Movie movie = movies.get(position);

        holder.title.setText(movie.getTitle());
        holder.year.setText(String.valueOf(movie.getYear()));
        holder.genre.setText(movie.getGenre());
        holder.poster.setImageResource(
                movie.getPosterResource(holder.itemView.getContext())
        );

    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    public class viewholder extends RecyclerView.ViewHolder{

        TextView title, year, genre;
        ImageView poster;

        public viewholder(@NonNull View itemView){
            super(itemView);

            title = itemView.findViewById(R.id.textTitle);
            year = itemView.findViewById(R.id.textYear);
            genre = itemView.findViewById(R.id.textGenre);
            poster = itemView.findViewById(R.id.imagePoster);
        }
    }
}
