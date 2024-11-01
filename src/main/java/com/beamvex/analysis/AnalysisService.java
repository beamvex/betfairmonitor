package com.beamvex.analysis;

import com.beamvex.model.*;
import com.beamvex.repository.RaceRepository;
import com.beamvex.repository.RaceResultRepository;
import com.beamvex.repository.RunnerDetailsRepository;
import com.beamvex.repository.RunnerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class AnalysisService {

    // Get the SLF4J logger interface, default Logback, a SLF4J implementation
    private static final Logger logger = LoggerFactory.getLogger(AnalysisService.class);

    @Autowired
    RaceRepository raceRepository;

    @Autowired
    RunnerRepository runnerRepository;

    @Autowired
    RunnerDetailsRepository runnerDetailsRepository;

    @Autowired
    RaceResultRepository raceResultRepository;

    private static LocalDateTime getMaxTime(Race race) {
        logger.debug("race {}", race.getDate());

        Calendar cal = Calendar.getInstance();

        cal.setTime(race.getDate());

        cal.add(Calendar.MINUTE, -1);

        LocalDateTime maxDate = cal.getTime().toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
        return maxDate;
    }

    public AnalysisResult analyse() {

        AnalysisResult result = new AnalysisResult();

        calcRaceDate();

        return result;

    }

    private void calcRaceDate() {
        Date start = new Date(0L);

        List<Race> races = getRaces(start);

        for (Race race : races) {

            List<Runner> runners = runnerRepository.findByUrl(race.getUrl());

            if (!runners.isEmpty()) {
                LocalDateTime maxDate = getMaxTime(race);

                WinnerAndHighest winnerAndHighest = getWinnerAndHighest(race, runners, maxDate);

                determineWinLoss(race, winnerAndHighest);
            }

        }
    }

    private void determineWinLoss(Race race, WinnerAndHighest winnerAndHighest) {
        if (null != winnerAndHighest.highest() && winnerAndHighest.winner() != null) {
            logger.debug("runner {}", winnerAndHighest.highest().getRunnerName());

            if (winnerAndHighest.winner().getRunnerName().equals(winnerAndHighest.highest().getRunnerName())) {

                logger.debug("WINNER!!! {} {} {}", race.getDate(), winnerAndHighest.highest().getRunnerName(), winnerAndHighest.highest().getPrice());
                RaceResult raceResult = new RaceResult(race.getDate(), race.getName(), race.getUrl(), winnerAndHighest.winner().getRunnerName(), winnerAndHighest.highest().getPrice() - 1, true);
                raceResultRepository.save(raceResult);
            } else {
                RaceResult raceResult = new RaceResult(race.getDate(), race.getName(), race.getUrl(), winnerAndHighest.winner().getRunnerName(), -1, false);
                raceResultRepository.save(raceResult);
            }
        }
    }

    private WinnerAndHighest getWinnerAndHighest(Race race, List<Runner> runners, LocalDateTime maxDate) {
        RunnerDetails highest = null;
        Runner winner = null;

        for (Runner runner : runners) {
            if (runner.isWinner()) {
                logger.debug("runner {} {}", runner.getRunnerName(), runner.isWinner() ? "winner" : "");
                winner = runner;
            }
            List<RunnerDetails> prices = runnerDetailsRepository.findByUrlAndRunnerNameOrderByTimeAsc(race.getUrl(), runner.getRunnerName());

            for (RunnerDetails detail : prices) {
                if (detail.getTime().isAfter(maxDate)) {
                    if (highest == null || (highest != null && detail.getPrice() > highest.getPrice())) {
                        highest = detail;
                    }
                }
            }

        }
        return new WinnerAndHighest(highest, winner);
    }

    private List<Race> getRaces(Date start) {
        Pageable pageable = PageRequest.of(1, 10);

        Page<RaceResult> results = raceResultRepository.findByDateAfterOrderByDateDesc(start, pageable);

        if (!results.isEmpty()) {
            start = results.getContent().getFirst().getDate();
        }

        List<Race> races = raceRepository.findByDateAfterOrderByDateDesc(start);
        return races;
    }

    private record WinnerAndHighest(RunnerDetails highest, Runner winner) {
    }
}
