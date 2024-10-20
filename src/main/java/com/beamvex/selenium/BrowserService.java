package com.beamvex.selenium;

import com.beamvex.net.PortCheckerService;
import com.beamvex.utils.BatchScriptService;
import jakarta.annotation.PostConstruct;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BrowserService {

    // Get the SLF4J logger interface, default Logback, a SLF4J implementation
    private static final Logger logger = LoggerFactory.getLogger(BrowserService.class);

    @Autowired
    private PortCheckerService portCheckerService;

    @Autowired
    private BatchScriptService batchScriptService;

    private WebDriver webDriver;

    public BrowserService() {

    }

    @PostConstruct
    private void postConstruct() {

        Process batch = null;
        logger.info("checking for remote debugging chrome...");
        while (!portCheckerService.isPortListening("127.0.0.1", 9222, 1000)) {
            logger.info("not running");
            if (null == batch) {
                logger.info("starting");
                batch = batchScriptService.executeBatchScript("runchromedebug.bat");
            }
        }

        // Set up ChromeDriver using WebDriver Manager (automatically manages drivers)
        io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();

        ChromeOptions chromeOptions = new ChromeOptions();

        chromeOptions.setExperimentalOption("debuggerAddress", "127.0.0.1:9222");

        // Initialize ChromeDriver
        webDriver = new ChromeDriver(chromeOptions);
    }

    public WebDriver getWebDriver() {
        return webDriver;
    }

}


