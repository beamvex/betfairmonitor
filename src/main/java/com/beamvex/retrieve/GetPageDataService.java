package com.beamvex.retrieve;

import com.beamvex.selenium.BrowserComponent;
import com.beamvex.selenium.BrowserFactoryService;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GetPageDataService {
    
    @Autowired
    private BrowserFactoryService browserFactoryService;
    
    public String getPageTitle(String url) {

        BrowserComponent browser = browserFactoryService.newBrowser();

        WebDriver driver = browser.getWebDriver();
        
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
