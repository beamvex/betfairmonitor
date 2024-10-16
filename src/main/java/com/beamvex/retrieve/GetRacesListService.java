package com.beamvex.retrieve;

import com.beamvex.model.Race;
import com.beamvex.selenium.BrowserService;
import com.beamvex.utils.ExceptionService;
import com.beamvex.utils.RaceMatcher;
import com.beamvex.utils.TimeComvertorService;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Service
public class GetRacesListService {

    @Autowired
    private ExceptionService exceptionService;

    @Autowired
    private TimeComvertorService timeComvertorService;

    // Get the SLF4J logger interface, default Logback, a SLF4J implementation
    private static final Logger logger = LoggerFactory.getLogger(GetRacesListService.class);

    @Autowired
    private BrowserService browserService;

    @Autowired
    private RaceMatcher raceMatcher = null;

    public List<Race> getRaceData() {

        List<Race> races = new ArrayList<>();

        WebDriver driver = browserService.getWebDriver();

        // todo externalise this
        driver.get("https://www.betfair.com/exchange/plus/en/greyhound-racing-betting-4339");

        // Wait for the page to fully load by waiting for the presence of a specific element
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("a.race-link")));

        // Optionally, you can wait for the document ready state to be 'complete'
        wait.until(webDriver -> ( ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState")).equals("complete"));

        // Get all anchor elements
        List<WebElement> anchorElements = driver.findElements(By.cssSelector("a.race-link"));

        logger.info("Size {}", anchorElements.size());

        // Print the href and text of each anchor element
        for (WebElement anchor : anchorElements) {
            String href = anchor.getAttribute("href");
            String linkText = anchor.getText();
            String[] matches = raceMatcher.matchRaceTime(linkText);
            if (matches != null) {
                try {
                    races.add(new Race(linkText, href, timeComvertorService.convertTimeToDate(linkText)));
                } catch (ParseException e) {
                    exceptionService.soften(e);
                }
                logger.debug("Link Text: {}",  linkText);
                logger.debug("Href: {}" , href);
                logger.debug("--------------------");
            }
        }

        return races;

    }

}
