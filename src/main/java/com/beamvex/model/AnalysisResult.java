package com.beamvex.model;

import java.util.ArrayList;
import java.util.List;

public class AnalysisResult {

    private final List<GameResult> results = new ArrayList<>();
    private final List<RaceResult> raceResults = new ArrayList<>();
    private GameResult overall;

    public List<GameResult> getResults() {
        return results;
    }

    public GameResult getOverall() {
        return overall;
    }

    public void setOverall(GameResult overall) {
        this.overall = overall;
    }

    public List<RaceResult> getRaceResults() {
        return raceResults;
    }
}
