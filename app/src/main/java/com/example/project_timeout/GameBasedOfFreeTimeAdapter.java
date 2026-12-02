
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

public class GameBasedOfFreeTimeAdapter extends RecyclerView.Adapter<GameBasedOfFreeTimeAdapter.GameBasedOfFreeTimeViewHolder> {

    private Context context;
    private List<GameBasedOfFreeTime> gameBasedOfFreeTimeList;

    public GameBasedOfFreeTimeAdapter(Context context, List<GameBasedOfFreeTime> gameBasedOfFreeTimeList) {
        this.context = context;
        this.gameBasedOfFreeTimeList = gameBasedOfFreeTimeList;
    }

    @NonNull
    @Override
    public GameBasedOfFreeTimeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // הפוך את ה-XML ל-View
        View itemView = LayoutInflater.from(context).inflate(R.layout.item_game, parent, false);

        // צור ViewHolder חדש
        return new GameBasedOfFreeTimeViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull GameBasedOfFreeTimeViewHolder holder, int position) {
        // קבל את המשחק הנוכחי
        GameBasedOfFreeTime currentGame = gameBasedOfFreeTimeList.get(position);

        // מלא את הנתונים
        holder.ageRating.setText(currentGame.getAgeRating());
        holder.gameTitle.setText(currentGame.getGameTitle());
        holder.gameRating.setText(String.valueOf(currentGame.getGameRating()));
        holder.gameGenres.setText(currentGame.getGameGenre());
        holder.gameDescription.setText(currentGame.getGameDescription());

        // טען את התמונה מתוך drawable
        int imageResId = context.getResources().getIdentifier(currentGame.getImageURL(), "drawable", context.getPackageName());

        holder.gamePoster.setImageDrawable(null);

        if (imageResId != 0) {Glide.with(context).load(imageResId).into(holder.gamePoster);}
    }

    @Override
    public int getItemCount() {
        return gameBasedOfFreeTimeList.size();
    }

    public static class GameBasedOfFreeTimeViewHolder extends RecyclerView.ViewHolder {

        // הצהרת משתנים לכל הרכיבים
        TextView ageRating;
        ImageView gamePoster;
        TextView gameTitle;
        TextView gameRating;
        TextView gameGenres;
        TextView gameDescription;

        public GameBasedOfFreeTimeViewHolder(View itemView) {
            super(itemView);

            // חיבור כל רכיב לפי ID
            ageRating = itemView.findViewById(R.id.tvAgeBadge);
            gamePoster = itemView.findViewById(R.id.ivGamePoster);
            gameTitle = itemView.findViewById(R.id.tvGameTitle);
            gameRating = itemView.findViewById(R.id.tvGameRating);
            gameGenres = itemView.findViewById(R.id.tvGameGenres);
            gameDescription = itemView.findViewById(R.id.tvGameDescription);
        }
    }
}
