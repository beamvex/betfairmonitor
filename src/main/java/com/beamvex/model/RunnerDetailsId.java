package com.beamvex.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class RunnerDetailsId implements Serializable {

    private String url;
    private String runnerName;
    private LocalDateTime time;

    // No-argument constructor
    public RunnerDetailsId() {
    }

    // Parameterized constructor
    public RunnerDetailsId(String url, String runnerName, LocalDateTime time) {
        this.url = url;
        this.runnerName = runnerName;
        this.time = time;
    }

    // Getters and Setters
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

    // Override equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RunnerDetailsId that = (RunnerDetailsId) o;
        return Objects.equals(url, that.url) &&
                Objects.equals(runnerName, that.runnerName) &&
                Objects.equals(time, that.time);
    }

    @Override
    public int hashCode() {
        return Objects.hash(url, runnerName, time);
    }
}
