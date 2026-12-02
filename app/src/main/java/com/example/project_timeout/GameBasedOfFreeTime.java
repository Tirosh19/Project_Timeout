package com.example.project_timeout;

import java.io.Serializable;

public class GameBasedOfFreeTime implements Serializable {
    private String id;
    private String ageRating;
    private String imageURL;
    private String gameTitle;
    private double gameRating;
    private String gameGenre;
    private String gameDescription;

    /** Creates an empty game object. */
    public GameBasedOfFreeTime(){}

    /** Creates a game with its basic details. */
    public GameBasedOfFreeTime(String ageRating, String gameTitle, double gameRating, String gameGenre, String gameDescription) {
        this.ageRating = ageRating;
        this.gameTitle = gameTitle;
        this.gameRating = gameRating;
        this.gameGenre = gameGenre;
        this.gameDescription = gameDescription;
    }

    /** Returns the game ID. */
    public String getId() {
        return id;
    }

    /** Sets the game ID. */
    public void setId(String id) {
        this.id = id;
    }

    /** Returns the age rating. */
    public String getAgeRating() {
        return ageRating;
    }

    /** Sets the age rating. */
    public void setAgeRating(String ageRating) {
        this.ageRating = ageRating;
    }

    /** Returns the game's image URL. */
    public String getImageURL() {
        return imageURL;
    }

    /** Sets the game's image URL. */
    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }

    /** Returns the game title. */
    public String getGameTitle() {
        return gameTitle;
    }

    /** Sets the game title. */
    public void setGameTitle(String gameTitle) {
        this.gameTitle = gameTitle;
    }

    /** Returns the game's rating. */
    public double getGameRating() {
        return gameRating;
    }

    /** Sets the game's rating. */
    public void setGameRating(double gameRating) {
        this.gameRating = gameRating;
    }

    /** Returns the game genre. */
    public String getGameGenre() {
        return gameGenre;
    }

    /** Sets the game genre. */
    public void setGameGenre(String gameGenre) {
        this.gameGenre = gameGenre;
    }

    /** Returns the game description. */
    public String getGameDescription() {
        return gameDescription;
    }

    /** Sets the game description. */
    public void setGameDescription(String gameDescription) {
        this.gameDescription = gameDescription;
    }
}