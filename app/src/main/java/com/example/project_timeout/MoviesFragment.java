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

public class MoviesFragment extends Fragment {



    private RecyclerView recyclerViewMovies;

    private  MovieBasedOfFreeTimeAdapter movieBasedOfFreeTimeAdapter;

    private List<MovieBasedOfFreeTime> movieBasedOfFreeTimesList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_movies, container, false);

        recyclerViewMovies = view.findViewById(R.id.rvMovies);

        recyclerViewMovies.setLayoutManager(new LinearLayoutManager(getContext()));

        movieBasedOfFreeTimesList = createSampleData();

        movieBasedOfFreeTimeAdapter = new MovieBasedOfFreeTimeAdapter(getContext(), movieBasedOfFreeTimesList);

        recyclerViewMovies.setAdapter(movieBasedOfFreeTimeAdapter);
        return view;
    }

    private List<MovieBasedOfFreeTime> createSampleData() {
        List<MovieBasedOfFreeTime> movies = new ArrayList<>();

        MovieBasedOfFreeTime movie1 = new MovieBasedOfFreeTime("13+", "The Dark Knight", 9.0, "Action / Crime", "Batman faces the Joker, a criminal mastermind who wants to plunge Gotham into chaos.");
        movie1.setImageURL("the_dark_knight");
        movies.add(movie1);

        MovieBasedOfFreeTime movie2 = new MovieBasedOfFreeTime("13+", "Interstellar", 8.7, "Sci-Fi / Adventure", "A team of explorers travels through a wormhole in search of a new home for humanity.");
        movie2.setImageURL("interstellar");
        movies.add(movie2);

        MovieBasedOfFreeTime movie3 = new MovieBasedOfFreeTime("16+", "The Wolf of Wall Street", 8.2, "Comedy / Crime", "A stockbroker rises to wealth and success through corruption and excessive ambition.");
        movie3.setImageURL("the_wolf_of_wall_street");
        movies.add(movie3);

        MovieBasedOfFreeTime movie4 = new MovieBasedOfFreeTime("13+", "The Truman Show", 8.2, "Drama / Sci-Fi", "A man discovers that his entire life may be part of a television show.");
        movie4.setImageURL("the_truman_show");
        movies.add(movie4);

        MovieBasedOfFreeTime movie5 = new MovieBasedOfFreeTime("13+", "Back to the Future", 8.5, "Sci-Fi / Comedy", "A teenager accidentally travels back in time and must find a way to return to the future.");
        movie5.setImageURL("back_to_the_future");
        movies.add(movie5);

        MovieBasedOfFreeTime movie6 = new MovieBasedOfFreeTime("16+", "The Godfather", 9.2, "Crime / Drama", "The aging patriarch of a powerful crime family transfers control of his empire to his reluctant son." );
        movie6.setImageURL("the_god_father");
        movies.add(movie6);

        return movies;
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