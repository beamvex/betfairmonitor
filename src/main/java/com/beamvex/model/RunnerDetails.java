package com.beamvex.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "RunnerDetails")
@IdClass(RunnerDetailsId.class)
public class RunnerDetails {

    @Id
    private String url;

    @Id
    private String runnerName;

    @Id
    private LocalDateTime time;

    private double price;
    private double stake;

    // No-argument constructor
    public RunnerDetails() {
    }

    // Parameterized constructor
    public RunnerDetails(String url, String runnerName, LocalDateTime time, double price, double stake) {
        this.url = url;
        this.runnerName = runnerName;
        this.time = time;
        this.price = price;
        this.stake = stake;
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

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getStake() {
        return stake;
    }

    public void setStake(double stake) {
        this.stake = stake;
    }

    @Override
    public String toString() {
        return "RunnerDetails{" +
                "url='" + url + '\'' +
                ", runnerName='" + runnerName + '\'' +
                ", time=" + time +
                ", price=" + price +
                ", stake=" + stake +
                '}';
    }
}
