package com.beamvex.model;

import java.time.LocalDate;

public class GameResult {
    private LocalDate date;
    private int winnerCount;
    private int loserCount;
    private double win;
    private double bank;
    private int loss;

    // Constructor
    public GameResult(LocalDate date, int winnerCount, int loserCount, double win, double bank, int loss) {
        this.date = date;
        this.winnerCount = winnerCount;
        this.loserCount = loserCount;
        this.win = win;
        this.bank = bank;
        this.loss = loss;
    }

    // Default Constructor
    public GameResult() {
    }

    // Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getWinnerCount() {
        return winnerCount;
    }

    public void setWinnerCount(int winnerCount) {
        this.winnerCount = winnerCount;
    }

    public int getLoserCount() {
        return loserCount;
    }

    public void setLoserCount(int loserCount) {
        this.loserCount = loserCount;
    }

    public double getWin() {
        return win;
    }

    public void setWin(double win) {
        this.win = win;
    }

    public double getBank() {
        return bank;
    }

    public void setBank(double bank) {
        this.bank = bank;
    }

    public int getLoss() {
        return loss;
    }

    public void setLoss(int loss) {
        this.loss = loss;
    }

    @Override
    public String toString() {
        return "GameResult{" +
                "date=" + date +
                ", winnerCount=" + winnerCount +
                ", loserCount=" + loserCount +
                ", win=" + win +
                ", bank=" + bank +
                ", loss=" + loss +
                '}';
    }

    public void addWinnerCount() {
        winnerCount++;
    }

    public void addLoserCount() {
        loserCount++;
    }

    public void incrementWin(double v) {

        win += v;

    }

    public void incrementBank(double v) {
        bank += v;
    }

    public void incrementLoss(int i) {
        loss += i;
    }
}
