package com.beamvex;

import com.beamvex.retrieve.GetRacesListService;
import com.beamvex.selenium.BrowserComponent;
import com.beamvex.selenium.BrowserFactoryService;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main implements CommandLineRunner {

    @Autowired
    private BrowserFactoryService browserFactoryService = null;

    @Autowired
    private GetRacesListService raceService;

    // Get the SLF4J logger interface, default Logback, a SLF4J implementation
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) {
        logger.info("hellow");

        BrowserComponent browser = browserFactoryService.newBrowser();

        WebDriver driver = browser.getWebDriver();

        raceService.getRaceData(browser);

        driver.quit();
    }
}
