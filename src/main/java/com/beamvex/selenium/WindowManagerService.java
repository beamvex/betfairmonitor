package com.beamvex.selenium;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class WindowManagerService {

    @Autowired
    private BrowserService browserService;

    private String mainWindow;
    private String utilWindow;

    public void init() {

        switchToMain();

        WebDriver driver = browserService.getWebDriver();

        Set<String> windows = driver.getWindowHandles();

        int width = driver.manage().window().getSize().getWidth();

        driver.manage().window().setPosition(new Point(0, 0));

        if (windows.size() > 1) {
            for (String handle : windows) {
                if (!handle.equals(mainWindow)) {
                    driver.switchTo().window(handle);
                    driver.close();

                }
            }
        }

        switchToMain();

        utilWindow = driver.switchTo().newWindow(WindowType.WINDOW).getWindowHandle();

        driver.manage().window().setPosition(new Point(width, 0));

        driver.get("http://localhost:8080");

        switchToMain();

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
