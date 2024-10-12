package com.beamvex.selenium;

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


}


