package com.beamvex;

import com.beamvex.retrieve.GetPageDataService;
import com.beamvex.selenium.BrowserFactoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main implements CommandLineRunner {

    @Autowired
    private GetPageDataService pageService;

    // Get the SLF4J logger interface, default Logback, a SLF4J implementation
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        logger.info("hellow");
        logger.info(pageService.getPageTitle("https://www.betfair.com/exchange/plus/greyhound-racing/market/1.234296007"));
    }
}
