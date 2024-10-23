package com.beamvex.scheduler;

import org.quartz.*;
import org.quartz.impl.matchers.GroupMatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class JobSchedulerService {

    // Get the SLF4J logger interface, default Logback, a SLF4J implementation
    private static final Logger logger = LoggerFactory.getLogger(JobSchedulerService.class);

    @Autowired
    private Scheduler scheduler;

    public void scheduleJob(Class<? extends Job> jobClass, Date startTime, String jobName, String jobGroup, JobDataMap jobDataMap) throws SchedulerException {

        JobDetail jobDetail = getJobDetail(jobClass, jobName, jobGroup, jobDataMap);

        checkAndRemoveJob(jobDetail);

        SimpleScheduleBuilder scheduleBuilder = SimpleScheduleBuilder.simpleSchedule().withMisfireHandlingInstructionFireNow();

        Trigger trigger = getTrigger(jobName, jobGroup, scheduleBuilder, startTime);

        scheduler.scheduleJob(jobDetail, trigger);
    }

    public void scheduleJob(Class<? extends Job> jobClass, String cronExpr, String jobName, String jobGroup, JobDataMap jobDataMap) throws SchedulerException {

        JobDetail jobDetail = getJobDetail(jobClass, jobName, jobGroup, jobDataMap);

        checkAndRemoveJob(jobDetail);

        CronScheduleBuilder scheduleBuilder = CronScheduleBuilder.cronSchedule(cronExpr);

        Trigger trigger = getTrigger(jobName, jobGroup, scheduleBuilder);

        scheduler.scheduleJob(jobDetail, trigger);
    }

    private <T extends Trigger> Trigger getTrigger(String jobName, String jobGroup, ScheduleBuilder<T> scheduleBuilder) {
        return getTrigger(jobName, jobGroup, scheduleBuilder, null);
    }

    private <T extends Trigger> Trigger getTrigger(String jobName, String jobGroup, ScheduleBuilder<T> scheduleBuilder, Date startTime) {
        TriggerBuilder<T> builder = TriggerBuilder.newTrigger()
                .withIdentity(jobName + "Trigger", jobGroup)
                .withSchedule(scheduleBuilder);

        if (null != startTime) {
            builder = builder.startAt(startTime);
        }

        return builder.build();
    }

    private void checkAndRemoveJob(JobDetail jobDetail) throws SchedulerException {
        if (scheduler.checkExists(jobDetail.getKey())) {
            scheduler.deleteJob(jobDetail.getKey());
        }
    }

    private JobDetail getJobDetail(Class<? extends Job> jobClass, String jobName, String jobGroup, JobDataMap jobDataMap) {
        return JobBuilder.newJob(jobClass)
                .withIdentity(jobName, jobGroup)
                .usingJobData(jobDataMap)

                .build();
    }

    public void listSchedule() {
        try {
            for (String groupName : scheduler.getJobGroupNames()) {

                for (JobKey jobKey : scheduler.getJobKeys(GroupMatcher.jobGroupEquals(groupName))) {

                    String jobName = jobKey.getName();
                    String jobGroup = jobKey.getGroup();

                    //get job's trigger
                    List<?> triggers = (List<?>) scheduler.getTriggersOfJob(jobKey);

                    if (triggers.getFirst() instanceof Trigger trigger) {
                        Date nextFireTime = trigger.getNextFireTime();

                        logger.info("[jobName] : {} [groupName] : {} - {}", jobName, jobGroup, nextFireTime);
                    }
                }

            }
        } catch (SchedulerException e) {
            throw new RuntimeException(e);
        }
    }
}
