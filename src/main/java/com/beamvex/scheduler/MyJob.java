package com.beamvex.scheduler;

import com.beamvex.model.Runner;
import com.beamvex.model.RunnerDetails;
import com.beamvex.repository.RunnerDetailsRepository;
import com.beamvex.repository.RunnerRepository;
import com.beamvex.selenium.Browser;
import com.beamvex.selenium.BrowserFactoryService;
import com.beamvex.utils.ExceptionService;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class MyJob extends QuartzJobBean {

    // Get the SLF4J logger interface, default Logback, a SLF4J implementation
    private static final Logger logger = LoggerFactory.getLogger(MyJob.class);

    @Autowired
    private ExceptionService exceptionService;

    @Autowired
    private RunnerRepository runnerRepository;

    @Autowired
    private RunnerDetailsRepository runnerDetailsRepository;

    @Autowired
    private BrowserFactoryService browserFactoryService;

    private String getRunnerName(WebElement runnerElement) {
        WebElement h3 = runnerElement.findElement(By.cssSelector("h3.runner-name"));


        String runnerName = h3.getText();

        logger.debug("Runner Name: {}", runnerName);

        logger.debug("--------------------");
        return runnerName;
    }

    private void getPriceData(WebElement runnerElement, String url, String runnerName) {
        List<WebElement> priceButtons = runnerElement.findElements(By.tagName("ours-price-button"));

        for (WebElement priceButton : priceButtons) {
            String type = priceButton.getAttribute("type");
            List<WebElement> buttons = priceButton.findElements(By.tagName("button"));
            if (!buttons.isEmpty()) {
                WebElement button = buttons.getFirst();
                String strIsBest = button.getAttribute("is-best-selection");
                logger.debug("isBest: {}", strIsBest);
                boolean isBest = Boolean.parseBoolean(strIsBest);
                if ("back".equals(type) && isBest) {
                    List<WebElement> labels = button.findElements(By.tagName("label"));
                    double price = 0.0;
                    if (!labels.isEmpty()) {
                        String priceText = labels.getFirst().getText();
                        if (!priceText.isEmpty()) {
                            price = Double.parseDouble(priceText);

                            double size = 0.0;
                            if (labels.size() > 1) {
                                String sizeText = labels.get(1).getText();
                                if (!sizeText.isEmpty()) {
                                    size = Double.parseDouble(sizeText.substring(1));

                                    logger.debug("  Price: {} {}", price, size);
                                    RunnerDetails runnerDetails = new RunnerDetails(url, runnerName, LocalDateTime.now(), price, size);

                                    runnerDetailsRepository.save(runnerDetails);
                                }


                            }
                        }

                    }

                }
            }


        }
    }

    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {

        JobDataMap dataMap = context.getJobDetail().getJobDataMap();

        String raceUrl = dataMap.getString("race.url");

        logger.info("Executing Job at {}", new java.util.Date());
        logger.info("race.name={}", dataMap.get("race.name"));
        logger.info("race.url={}", raceUrl);

        Browser browser = browserFactoryService.newBrowser();

        WebDriver driver = browser.getWebDriver();

        getRaceData(driver, raceUrl);

        driver.quit();
    }

    private void getRaceData(WebDriver driver, String raceUrl) {
        driver.get(raceUrl);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("tr.runner-line")));

        List<WebElement> runners = driver.findElements(By.cssSelector("tr.runner-line"));

        boolean hasFinished = false;


        while (!hasFinished) {
            // Print the href and text of each anchor element
            try {
                for (WebElement runnerElement : runners) {

                    if (getRunnerData(raceUrl, runnerElement)) {
                        hasFinished = true;
                    }
                }
            } catch (StaleElementReferenceException e) {
                logger.error("Failed with stale element; continue till winner");
                logger.debug("Failed with stale element; continue till winner", e);
            }
            if (!hasFinished) {
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    private boolean getRunnerData(String raceUrl, WebElement runnerElement) {
        String runnerName = getRunnerName(runnerElement);

        Runner runner = new Runner(raceUrl, runnerName);

        boolean isFinished = false;

        if (!runnerElement.findElements(By.cssSelector("div.runner-winner-label")).isEmpty()) {
            WebElement winner = runnerElement.findElement(By.cssSelector("div.runner-winner-label"));
            boolean isWinner = false;
            isWinner = winner.getText().equals("Winner");
            runner.setWinner(isWinner);

            if (isWinner) {
                isFinished = true;
            } else if (winner.getText().equals("Vacant Trap")) {
                isFinished = true;
            }

        }
        runnerRepository.save(runner);

        getPriceData(runnerElement, raceUrl, runnerName);

        return isFinished;
    }
}
