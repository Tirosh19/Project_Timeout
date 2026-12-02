package com.example.project_timeout;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class MovieBasedOfFreeTimeAdapter extends RecyclerView.Adapter<MovieBasedOfFreeTimeAdapter.MovieBasedOfFreeTimeViewHolder>{

    private Context context;
    private List<MovieBasedOfFreeTime> movieBasedOfFreeTimesList;

    public MovieBasedOfFreeTimeAdapter(Context context, List<MovieBasedOfFreeTime> movieBasedOfFreeTimesList) {
        this.context = context;
        this.movieBasedOfFreeTimesList = movieBasedOfFreeTimesList;
    }

    @NonNull
    @Override
    public MovieBasedOfFreeTimeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // הפוך את ה-XML ל-View
        View itemView = LayoutInflater.from(context).inflate(R.layout.item_movie, parent, false);

        // צור ViewHolder חדש
        return new MovieBasedOfFreeTimeViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieBasedOfFreeTimeViewHolder holder, int position) {
        // קבל את הפריט הנוכחי
        MovieBasedOfFreeTime currentMovie = movieBasedOfFreeTimesList.get(position);

        // מלא את הנתונים
        holder.ageRating.setText(currentMovie.getAgeRating());
        holder.movieTitle.setText(currentMovie.getMovieTitle());
        holder.movieRating.setText(String.valueOf(currentMovie.getMovieRating()));
        holder.movieGenres.setText(currentMovie.getMovieGenre());
        holder.movieDescription.setText(currentMovie.getMovieDescription());


        // טען את התמונה מתוך drawable
        int imageResId = context.getResources().getIdentifier(currentMovie.getImageURL(), "drawable", context.getPackageName());

        if (imageResId != 0) {Glide.with(context).load(imageResId).into(holder.moviePoster);}

        Glide.with(context).load(imageResId).into(holder.moviePoster);

    }

    @Override
    public int getItemCount() {
        return movieBasedOfFreeTimesList.size();
    }

    public static class MovieBasedOfFreeTimeViewHolder extends RecyclerView.ViewHolder {

        // הצהרת משתנים לכל הרכיבים
        TextView ageRating;
        ImageView moviePoster;
        TextView movieTitle;
        TextView movieRating;
        TextView movieGenres;
        TextView movieDescription;

        public MovieBasedOfFreeTimeViewHolder(View itemView) {
            super(itemView);

            // חיבור כל רכיב לפי ID
            ageRating = itemView.findViewById(R.id.tvAgeBadge);
            moviePoster = itemView.findViewById(R.id.ivMoviePoster);
            movieTitle = itemView.findViewById(R.id.tvMovieTitle);
            movieRating = itemView.findViewById(R.id.tvMovieRating);
            movieGenres = itemView.findViewById(R.id.tvMovieGenres);
            movieDescription = itemView.findViewById(R.id.tvMatchReason);





        }
    }
}

