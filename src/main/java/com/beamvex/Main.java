package com.beamvex;

import com.beamvex.analysis.AnalysisService;
import com.beamvex.repository.RaceResultRepository;
import com.beamvex.scheduler.GetRacesJob;
import com.beamvex.scheduler.H2BackupJob;
import com.beamvex.scheduler.JobSchedulerService;
import com.beamvex.scheduler.MyJob;
import com.beamvex.selenium.BrowserService;
import com.beamvex.selenium.WindowManagerService;
import com.beamvex.utils.ExceptionService;
import jakarta.annotation.PreDestroy;
import org.quartz.JobDataMap;
import org.quartz.SchedulerException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Date;

@SpringBootApplication
public class Main implements CommandLineRunner {

    // Get the SLF4J logger interface, default Logback, a SLF4J implementation
    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    private static ApplicationContext context;

    @Autowired
    AnalysisService analysisService;
    @Autowired
    RaceResultRepository raceResultRepository;
    @Autowired
    private JobSchedulerService jobSchedulerService;
    @Autowired
    private WindowManagerService windowManagerService;
    @Autowired
    private BrowserService browserService;
    @Autowired
    private ExceptionService exceptionService;
    @Value("${com.beamvex.betfairmonitor.analysismode}")
    private boolean analysismode;
    @Value("${com.beamvex.betfairmonitor.testmode}")
    private boolean testmode;
    @Value("${com.beamvex.betfairmonitor.testurl}")
    private String testurl;

    public static void main(String[] args) {

        context = SpringApplication.run(Main.class, args);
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

        try {
            if (analysismode) {

                raceResultRepository.deleteAll();
                analysisService.analyse();


            } else if (testmode) {
                JobDataMap jobDataMap = new JobDataMap();

                jobDataMap.put("race.url", testurl);
                jobDataMap.put("race.name", "test job");

                jobSchedulerService.scheduleJob(MyJob.class, new Date(), "GetRaces", "Job", jobDataMap);

            } else {

                windowManagerService.init();

                JobDataMap jobDataMap = new JobDataMap();
                jobSchedulerService.scheduleJob(GetRacesJob.class, new Date(), "GetRaces", "Job", jobDataMap);

                jobSchedulerService.scheduleJob(GetRacesJob.class, "0 23 8 * * ?", "GetRaces", "Job", jobDataMap);

                jobSchedulerService.scheduleJob(H2BackupJob.class, new Date(), "Backup", "Backup", jobDataMap);

                jobSchedulerService.scheduleJob(H2BackupJob.class, "0 52 * * * ?", "Backup", "Backup", jobDataMap);

                jobSchedulerService.listSchedule();
            }
        } catch (SchedulerException e) {
            exceptionService.soften(e);
        }

    }
}
