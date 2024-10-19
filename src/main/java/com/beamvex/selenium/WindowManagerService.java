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

    public void init() {

        WebDriver driver = browserService.getWebDriver();

        Set<String> windows = driver.getWindowHandles();

        mainWindow = driver.getWindowHandle();

        int width = driver.manage().window().getSize().getWidth();

        driver.manage().window().setPosition(new Point(0, 0));

        if (windows.size() > 1) {
            for (String handle: windows) {
                if (!handle.equals(mainWindow)) {
                    driver.switchTo().window(handle);
                    driver.close();

                }
            }
        }

        driver.switchTo().window(mainWindow);

        String utilWindow = driver.switchTo().newWindow(WindowType.WINDOW).getWindowHandle();

        driver.manage().window().setPosition(new Point(width, 0));

        driver.get("http://localhost:8080");

        driver.switchTo().window(mainWindow);

    }

}
