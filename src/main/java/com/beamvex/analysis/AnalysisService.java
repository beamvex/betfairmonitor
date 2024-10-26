package com.beamvex.analysis;

import com.beamvex.model.Race;
import com.beamvex.model.Runner;
import com.beamvex.model.RunnerDetails;
import com.beamvex.repository.RaceRepository;
import com.beamvex.repository.RunnerDetailsRepository;
import com.beamvex.repository.RunnerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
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


    public void analyse() {

        List<Race> races = raceRepository.findAll();

        int winnerCount = 0;
        int loserCount = 0;

        double win = 0.0;
        double bank = 100.0;
        int loss = 0;

        for (Race race : races) {

            List<Runner> runners = runnerRepository.findByUrl(race.getUrl());

            if (!runners.isEmpty()) {
                logger.debug("race {}", race.getDate());

                Calendar cal = Calendar.getInstance();

                cal.setTime(race.getDate());

                cal.add(Calendar.MINUTE, -1);

                LocalDateTime maxDate = cal.getTime().toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDateTime();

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

                if (null != highest) {
                    logger.debug("runner {}", highest.getRunnerName());

                    if (winner != null && winner.getRunnerName().equals(highest.getRunnerName())) {

                        winnerCount++;
                        win += highest.getPrice() - 1;
                        bank += highest.getPrice() - 1;
                        logger.info("WINNER!!! {} {} {} £{}", race.getDate(), highest.getRunnerName(), highest.getPrice(), bank);
                    } else {
                        loserCount++;
                        loss -= 1;
                        bank--;
                    }
                }
            }

        }

        logger.info("Winners {} v {} £{} £{} {}", winnerCount, loserCount, win, loss, bank);

    }
}
