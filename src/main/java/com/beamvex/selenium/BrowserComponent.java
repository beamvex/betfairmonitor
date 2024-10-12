package com.beamvex.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.stereotype.Component;

@Component
public class BrowserComponent {

    private final WebDriver webDriver;

    public BrowserComponent() {
        // Initialize ChromeDriver
        webDriver = new ChromeDriver();
    }

    public WebDriver getWebDriver() {
        return webDriver;
    }
}
