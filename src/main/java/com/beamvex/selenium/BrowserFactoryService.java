package com.beamvex.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Service;

@Service
public abstract class BrowserFactoryService {

    public BrowserFactoryService() {
        // Set up ChromeDriver using WebDriver Manager (automatically manages drivers)
        io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();

    }

    @Lookup
    public abstract BrowserComponent newBrowser();

    public String getPageTitle(String url) {



        // Navigate to the given URL
        driver.get(url);

        // Get the title of the webpage
        String pageTitle = driver.getTitle();

        try {
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // Close the browser
        driver.quit();

        // Return the page title as the response
        return "Page Title: " + pageTitle;
    }
}


