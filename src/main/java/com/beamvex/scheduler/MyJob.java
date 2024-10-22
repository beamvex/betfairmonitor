package com.beamvex.scheduler;

import com.beamvex.selenium.Browser;
import com.beamvex.selenium.BrowserFactoryService;
import com.beamvex.selenium.BrowserService;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;

@Component
public class MyJob extends QuartzJobBean {

    @Autowired
    private BrowserFactoryService browserFactoryService;

    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {

        JobDataMap dataMap = context.getJobDetail().getJobDataMap();
        // Define the job's logic here
        System.out.println("Executing Job at " + new java.util.Date());
        System.out.println("race.name=" + dataMap.get("race.name"));
        System.out.println("race.url=" + dataMap.get("race.url"));


        Browser browser = browserFactoryService.newBrowser();


        browser.getWebDriver().get(dataMap.getString("race.url"));

        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        browser.getWebDriver().quit();;
    }
}
