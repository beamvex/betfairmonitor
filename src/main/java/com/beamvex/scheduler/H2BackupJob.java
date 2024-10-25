package com.beamvex.scheduler;

import com.beamvex.h2.H2BackupService;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class H2BackupJob implements Job {

    @Autowired
    private H2BackupService h2BackupService;

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {

        System.out.println("Running Backup Job");
        
        String dateTimeSuffix = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmm"));
        String backupFilePath = String.format("%s/backup_%s.zip", ".", dateTimeSuffix);

        // Perform the backup
        h2BackupService.backupDatabase(backupFilePath);

        String scriptBackupFilePath = String.format("%s/backup_%s.sql", ".", dateTimeSuffix);
        h2BackupService.scriptBackupDatabase(scriptBackupFilePath);
    }
}
