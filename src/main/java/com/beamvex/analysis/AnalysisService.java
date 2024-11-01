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

import java.time.LocalDate;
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

    public AnalysisResult analyse() {

        Date start = new Date(0L);

        AnalysisResult result = new AnalysisResult();

        Pageable pageable = PageRequest.of(1, 10);

        Page<RaceResult> results = raceResultRepository.findByDateAfterOrderByDateDesc(start, pageable);

        if (!results.isEmpty()) {
            start = results.getContent().getFirst().getDate();
        }

        List<Race> races = raceRepository.findByDateAfterOrderByDateDesc(start);

        GameResult overall = new GameResult();

        List<GameResult> dates = result.getResults();

        overall.setBank(100);

        GameResult current = new GameResult();

        current.setBank(overall.getBank());

        LocalDate lastDate = races.getFirst().getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        current.setDate(lastDate);

        for (Race race : races) {

            LocalDate currentDate = race.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

            if (lastDate.isBefore(currentDate)) {
                dates.add(current);
                lastDate = currentDate;
                current = new GameResult();
                current.setDate(currentDate);
                current.setBank(overall.getBank());
            }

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

                if (null != highest && winner != null) {
                    logger.debug("runner {}", highest.getRunnerName());

                    if (winner.getRunnerName().equals(highest.getRunnerName())) {

                        overall.addWinnerCount();
                        overall.incrementWin(highest.getPrice() - 1);
                        overall.incrementBank(highest.getPrice() - 1);

                        current.addWinnerCount();
                        current.incrementWin(highest.getPrice() - 1);
                        current.incrementBank(highest.getPrice() - 1);

                        logger.info("WINNER!!! {} {} {} £{}", race.getDate(), highest.getRunnerName(), highest.getPrice(), overall.getBank());
                        RaceResult raceResult = new RaceResult(race.getDate(), race.getName(), race.getUrl(), winner.getRunnerName(), highest.getPrice() - 1, true);
                        raceResultRepository.save(raceResult);
                    } else {
                        overall.addLoserCount();
                        overall.incrementLoss(1);
                        overall.incrementBank(-1);

                        current.addLoserCount();
                        current.incrementLoss(1);
                        current.incrementBank(-1);
                        RaceResult raceResult = new RaceResult(race.getDate(), race.getName(), race.getUrl(), winner.getRunnerName(), highest.getPrice() - 1, true);
                        raceResultRepository.save(raceResult);
                    }
                }
            }

        }

        dates.add(current);

        for (GameResult res : dates) {
            logger.info("Date: {} Winners {} v {} £{} £{} {}", res.getDate(), res.getWinnerCount(), res.getLoserCount(), res.getWin(), res.getLoss(), res.getBank());

        }

        logger.info("Winners {} v {} £{} £{} {}", overall.getWinnerCount(), overall.getLoserCount(), overall.getWin(), overall.getLoss(), overall.getBank());

        result.setOverall(overall);

        return result;

    }
}
