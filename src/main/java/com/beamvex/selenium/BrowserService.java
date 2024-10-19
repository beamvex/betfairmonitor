package com.beamvex.selenium;

import com.beamvex.net.PortCheckerService;
import com.beamvex.utils.BatchScriptService;
import jakarta.annotation.PostConstruct;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BrowserService {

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
        while(!portCheckerService.isPortListening("127.0.0.1", 9222, 1)) {
            if (null == batch) {
                batch = batchScriptService.executeBatchScript("runchromedebug.bat");
            }
        };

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


