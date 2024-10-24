package com.beamvex.scheduler;

import com.beamvex.h2.H2BackupService;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class H2BackupJob implements Job {

    @Autowired
    private H2BackupService h2BackupService;

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        // Get the backup file path from job data
        String backupFilePath = (String) context.getMergedJobDataMap().get("backupFilePath");
        if (backupFilePath == null || backupFilePath.isEmpty()) {
            backupFilePath = "./backup.zip"; // Default backup file path
        }

        // Perform the backup
        h2BackupService.backupDatabase(backupFilePath);

        String scriptBackupFilePath = "./backup.sql";
        h2BackupService.scriptBackupDatabase(scriptBackupFilePath);
    }
}
