package com.beamvex.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name = "raceResult")
public class RaceResult {

    private final Date date;
    private final String name;

    @Id
    private final String url;

    private final String winner;

    private final double price;

    private final boolean didWin;

    public RaceResult(Date date, String name, String url, String winner, double price, boolean didWin) {
        this.date = date;
        this.name = name;
        this.url = url;
        this.winner = winner;
        this.price = price;
        this.didWin = didWin;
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

    public boolean isDidWin() {
        return didWin;
    }

    public Date getDate() {
        return date;
    }
}
