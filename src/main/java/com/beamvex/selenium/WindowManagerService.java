package com.beamvex.selenium;

import com.beamvex.Constants;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class WindowManagerService {

    // Get the SLF4J logger interface, default Logback, a SLF4J implementation
    private static final Logger logger = LoggerFactory.getLogger(WindowManagerService.class);

    @Autowired
    private BrowserService browserService;

    private String mainWindow;
    private String utilWindow;

    public void init() {

        WebDriver driver = browserService.getWebDriver();

        Set<String> windows = driver.getWindowHandles();

        int width = 0;

        if (windows.size() > 1) {
            for (String handle : windows) {
                driver.switchTo().window(handle);
                //

                String current = driver.getCurrentUrl();

                logger.error("checking {} and {}", handle, current);

                if (Constants.URL.equals(current)) {
                    logger.error("found current");
                    mainWindow = handle;


                } else if (Constants.DASH_URL.equals(current)) {
                    logger.error("found util");
                    utilWindow = handle;
                } else {
                    logger.error("closing tab");
                    driver.close();
                }
            }
        }

        switchToMain();

        width = driver.manage().window().getSize().getWidth();

        if (null == utilWindow) {
            utilWindow = driver.switchTo().newWindow(WindowType.WINDOW).getWindowHandle();
        }
        driver.manage().window().setPosition(new Point(width, 0));
        driver.get(Constants.DASH_URL);

        switchToMain();

        driver.manage().window().setPosition(new Point(0, 0));

    }

    public void switchToMain() {
        WebDriver driver = browserService.getWebDriver();

        if (null == mainWindow) {

            mainWindow = driver.getWindowHandle();
        } else {
            driver.switchTo().window(mainWindow);
        }

    }

    public void switchToUtil() {
        WebDriver driver = browserService.getWebDriver();

        if (null == utilWindow) {
            throw new RuntimeException("not right");
        } else {
            driver.switchTo().window(utilWindow);
        }

    }


}
