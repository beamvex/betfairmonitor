package com.beamvex.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.stereotype.Service;

@Service
public class GetPageService {


    public String getPageTitle(String url) {
        // Set up ChromeDriver using WebDriver Manager (automatically manages drivers)
        io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();

        // Initialize ChromeDriver
        WebDriver driver = new ChromeDriver();

        // Navigate to the given URL
        driver.get(url);

        // Get the title of the webpage
        String pageTitle = driver.getTitle();

        // Close the browser
        driver.quit();

        // Return the page title as the response
        return "Page Title: " + pageTitle;
    }
}


