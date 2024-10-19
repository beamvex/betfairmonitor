package com.beamvex.selenium;

import jakarta.annotation.PostConstruct;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.stereotype.Service;

@Service
public class BrowserService {

    private WebDriver webDriver;

    public BrowserService() {

    }

    @PostConstruct
    private void postConstruct() {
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


