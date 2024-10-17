package com.beamvex.scheduler;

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
    private BrowserService browserService;

    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {

        JobDataMap dataMap = context.getJobDetail().getJobDataMap();
        // Define the job's logic here
        System.out.println("Executing Job at " + new java.util.Date());
        System.out.println("race.name=" + dataMap.get("race.name"));
        System.out.println("race.url=" + dataMap.get("race.url"));

        System.out.println("title=" + browserService.getWebDriver().getTitle());

    }
}
