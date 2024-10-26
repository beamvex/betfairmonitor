package com.beamvex.model;

public class RaceResult {

    private final String name;
    private final String url;

    private final String winner;

    private final double price;


    public RaceResult(String name, String url, String winner, double price) {
        this.name = name;
        this.url = url;
        this.winner = winner;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getWinner() {
        return winner;
    }

    public String getUrl() {
        return url;
    }

    public String getName() {
        return name;
    }
}
