package com.beamvex.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.ColumnDefault;

import java.util.Date;

@Entity
@Table(name = "raceResult")
public class RaceResult {

    private Date date;

    private String name;

    @Id
    private String url;

    private String winner;

    private double price;

    @ColumnDefault(value = "0")
    private double profit;

    private boolean didWin;

    public RaceResult() {
    }

    public RaceResult(Date date, String name, String url, String winner, double price, boolean didWin, double profit) {
        this.date = date;
        this.name = name;
        this.url = url;
        this.winner = winner;
        this.price = price;
        this.didWin = didWin;
        this.profit = profit;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getWinner() {
        return winner;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isDidWin() {
        return didWin;
    }

    public void setDidWin(boolean didWin) {
        this.didWin = didWin;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getProfit() {
        return profit;
    }

    public void setProfit(double profit) {
        this.profit = profit;
    }
}
