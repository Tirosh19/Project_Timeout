package com.example.project_timeout;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import java.util.ArrayList;
import java.util.List;

public class GamesFragment extends Fragment {
    private RecyclerView recyclerViewGames;

    private  GameBasedOfFreeTimeAdapter adapter;

    private List<GameBasedOfFreeTime> gameBasedOfFreeTimesList;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_games, container, false);

        recyclerViewGames = view.findViewById(R.id.rvGames);

        recyclerViewGames.setLayoutManager(new LinearLayoutManager(getContext()));

        gameBasedOfFreeTimesList = createSampleData();

        adapter = new GameBasedOfFreeTimeAdapter(getContext(), gameBasedOfFreeTimesList);

        recyclerViewGames.setAdapter(adapter);

        return view;
    }

    private List<GameBasedOfFreeTime> createSampleData() {
        List<GameBasedOfFreeTime> games = new ArrayList<>();
        GameBasedOfFreeTime game1 = new GameBasedOfFreeTime("12+", "Minecraft", 8.5, "Sandbox", "Explore, build and survive in a world made of blocks.");
        game1.setImageURL("minecraft");
        games.add(game1);

        GameBasedOfFreeTime game2 = new GameBasedOfFreeTime("12+", "The Legend of Zelda: Breath of the Wild", 9.7, "Adventure", "Explore a vast open world and uncover the secrets of Hyrule.");
        game2.setImageURL("breath_of_the_wild");
        games.add(game2);

        GameBasedOfFreeTime game3 = new GameBasedOfFreeTime("7+", "Mario Kart 8 Deluxe", 9.0, "Racing", "Race against friends and characters from the Mario universe.");
        game3.setImageURL("mario_kart_8_deluxe");
        games.add(game3);

        GameBasedOfFreeTime game4 = new GameBasedOfFreeTime("16+", "Cyberpunk 2077", 8.6, "RPG", "Explore a futuristic open world filled with choices and adventures.");
        game4.setImageURL("cyberpunk_2077");
        games.add(game4);

        GameBasedOfFreeTime game5 = new GameBasedOfFreeTime("12+", "Stardew Valley", 9.0, "Simulation", "Build a farm, meet new people and enjoy peaceful countryside life.");
        game5.setImageURL("stardew_valley");
        games.add(game5);

        return games;
    }

    private void loadFragment(Fragment fragment) {
        // Get the manager responsible for handling the activity's fragments
        FragmentManager fragmentManager = getActivity().getSupportFragmentManager();

        // Start a new transaction (a group of fragment changes)
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        // Remove the current fragment from the container and put the new one in its place
        transaction.replace(R.id.fragmentContainer, fragment);

        // Apply the changes
        transaction.commit();
    }
}