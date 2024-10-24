package com.beamvex.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name="Runner")
@IdClass(RunnerId.class)
public class Runner {

    @Id
    private String url;

    @Id
    private String runnerName;

    private boolean winner;

    // No-argument constructor
    public Runner() {
    }

    // Parameterized constructor
    public Runner(String url, String runnerName) {
        this.url = url;
        this.runnerName = runnerName;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getRunnerName() {
        return runnerName;
    }

    public void setRunnerName(String runnerName) {
        this.runnerName = runnerName;
    }

    public boolean isWinner() {
        return winner;
    }

    public void setWinner(boolean winner) {
        this.winner = winner;
    }
}
