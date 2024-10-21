package com.beamvex;

import com.beamvex.model.Race;
import com.beamvex.repository.RaceRepository;
import com.beamvex.retrieve.GetRacesListService;
import com.beamvex.scheduler.JobSchedulerService;
import com.beamvex.scheduler.MyJob;
import com.beamvex.selenium.BrowserService;
import com.beamvex.selenium.WindowManagerService;
import com.beamvex.utils.JSONService;
import jakarta.annotation.PreDestroy;
import org.quartz.SchedulerException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Comparator;
import java.util.List;

@SpringBootApplication
public class Main implements CommandLineRunner {

    // Get the SLF4J logger interface, default Logback, a SLF4J implementation
    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    @Autowired
    private JobSchedulerService jobSchedulerService;
    @Autowired
    private JSONService jsonService;
    @Autowired
    private GetRacesListService raceService;
    @Autowired
    private WindowManagerService windowManagerService;
    @Autowired
    private BrowserService browserService;
    @Autowired
    private RaceRepository raceRepository;

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(Main.class, args);


    }

    @PreDestroy
    public void onExit() {
        logger.info("###STOPing###");
        try {
            Thread.sleep(2 * 1000);
        } catch (InterruptedException e) {
            logger.error("", e);
        }
        browserService.getWebDriver().quit();
        logger.info("###STOP FROM THE LIFECYCLE###");
    }

    @Override
    public void run(String... args) {

        windowManagerService.init();

        List<Race> races = raceService.getRaceData();

        races.sort(Comparator.comparing(Race::getDate));


        logger.debug(jsonService.stringify(races));

        for (Race race : races) {
            raceRepository.save(race);
            try {
                jobSchedulerService.scheduleJob(MyJob.class, race.getDate(), race.getName(), "Job", race);
            } catch (SchedulerException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
