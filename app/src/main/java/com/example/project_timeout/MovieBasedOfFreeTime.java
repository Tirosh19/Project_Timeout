package com.example.project_timeout;

import java.io.Serializable;

public class MovieBasedOfFreeTime implements Serializable {
    private String id;
    private String ageRating;
    private String imageURL;
    private String movieTitle;
    private double movieRating;
    private String movieGenre;
    private String movieDescription;

    /** Creates an empty movie object. */
    public MovieBasedOfFreeTime(){}

    /** Creates a movie with its basic details. */
    public MovieBasedOfFreeTime(String ageRating, String movieTitle, double movieRating, String movieGenre, String movieDescription) {
        this.ageRating = ageRating;
        this.movieTitle = movieTitle;
        this.movieRating = movieRating;
        this.movieGenre = movieGenre;
        this.movieDescription = movieDescription;
    }

    /** Returns the movie ID. */
    public String getId() {
        return id;
    }

    /** Sets the movie ID. */
    public void setId(String id) {
        this.id = id;
    }

    /** Returns the movie age rating. */
    public String getAgeRating() {
        return ageRating;
    }

    /** Sets the movie age rating. */
    public void setAgeRating(String ageRating) {
        this.ageRating = ageRating;
    }

    /** Returns the movie image URL. */
    public String getImageURL() {
        return imageURL;
    }

    /** Sets the movie image URL. */
    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }

    /** Returns the movie title. */
    public String getMovieTitle() {
        return movieTitle;
    }

    /** Sets the movie title. */
    public void setMovieTitle(String movieTitle) {
        this.movieTitle = movieTitle;
    }

    /** Returns the movie rating. */
    public double getMovieRating() {
        return movieRating;
    }

    /** Sets the movie rating. */
    public void setMovieRating(double movieRating) {
        this.movieRating = movieRating;
    }

    /** Returns the movie genre. */
    public String getMovieGenre() {
        return movieGenre;
    }

    /** Sets the movie genre. */
    public void setMovieGenre(String movieGenre) {
        this.movieGenre = movieGenre;
    }

    /** Returns the movie description. */
    public String getMovieDescription() {
        return movieDescription;
    }

    /** Sets the movie description. */
    public void setMovieDescription(String movieDescription) {
        this.movieDescription = movieDescription;
    }
}