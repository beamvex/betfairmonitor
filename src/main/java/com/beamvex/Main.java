package com.beamvex;

import com.beamvex.model.Race;
import com.beamvex.retrieve.GetRacesListService;
import com.beamvex.scheduler.JobSchedulerService;
import com.beamvex.scheduler.MyJob;
import com.beamvex.selenium.BrowserComponent;
import com.beamvex.selenium.BrowserFactoryService;
import com.beamvex.utils.JSONService;
import org.openqa.selenium.WebDriver;
import org.quartz.SchedulerException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class Main implements CommandLineRunner {

    @Autowired
    private JobSchedulerService jobSchedulerService;

    @Autowired
    private JSONService jsonService;

    @Autowired
    private BrowserFactoryService browserFactoryService = null;

    @Autowired
    private GetRacesListService raceService;

    // Get the SLF4J logger interface, default Logback, a SLF4J implementation
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(Main.class, args);

        // Run indefinitely until 'q' is pressed
        System.out.println("Application is running. Press 'q' to quit.");

        Scanner reader = new Scanner(System.in);
        while (true) {
            String input = reader.nextLine();
            if ("q".equalsIgnoreCase(input)) {
                System.out.println("Quitting the application...");
                break;
            }
        }

        // Optionally, you can add any cleanup code here if needed
        SpringApplication.exit(context);
    }

    @Override
    public void run(String... args) {

        BrowserComponent browser = browserFactoryService.newBrowser();

        WebDriver driver = browser.getWebDriver();

        List<Race> races = raceService.getRaceData(browser);

        races.sort(Comparator.comparing(Race::getDate));

        logger.info(jsonService.stringify(races));

        for (Race race : races) {
            try {
                jobSchedulerService.scheduleJob(MyJob.class, race.getDate(), race.getName(), "Job");
            } catch (SchedulerException e) {
                throw new RuntimeException(e);
            }
        }


        //driver.quit();
    }
}
