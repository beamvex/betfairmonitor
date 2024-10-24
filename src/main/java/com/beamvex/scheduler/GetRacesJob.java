package com.beamvex.scheduler;

import com.beamvex.model.Race;
import com.beamvex.repository.RaceRepository;
import com.beamvex.retrieve.GetRacesListService;
import com.beamvex.utils.ExceptionService;
import com.beamvex.utils.JSONService;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.SchedulerException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;

import java.util.Calendar;
import java.util.Comparator;
import java.util.List;

@Component
public class GetRacesJob extends QuartzJobBean {

    // Get the SLF4J logger interface, default Logback, a SLF4J implementation
    private static final Logger logger = LoggerFactory.getLogger(GetRacesJob.class);

    @Autowired
    private JobSchedulerService jobSchedulerService;
    @Autowired
    private GetRacesListService raceService;
    @Autowired
    private RaceRepository raceRepository;
    @Autowired
    private JSONService jsonService;
    @Autowired
    private ExceptionService exceptionService;

    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {
        List<Race> races = raceService.getRaceData();

        races.sort(Comparator.comparing(Race::getDate));

        logger.debug(jsonService.stringify(races));

        for (Race race : races) {
            raceRepository.save(race);
            try {

                JobDataMap jobDataMap = new JobDataMap();
                jobDataMap.put("race.url", race.getUrl());
                jobDataMap.put("race.name", race.getName());

                Calendar cal = Calendar.getInstance();
                cal.setTime(race.getDate());
                cal.add(Calendar.MINUTE, -5);

                jobSchedulerService.scheduleJob(MyJob.class, cal.getTime(), race.getName(), "Job", jobDataMap);
            } catch (SchedulerException e) {
                exceptionService.soften(e);
            }
        }

        jobSchedulerService.listSchedule();

    }
}
