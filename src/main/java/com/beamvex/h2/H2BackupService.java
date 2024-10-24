package com.beamvex.h2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class H2BackupService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void backupDatabase(String backupFilePath) {
        String sql = String.format("BACKUP TO '%s'", backupFilePath);
        jdbcTemplate.execute(sql);
        System.out.println("Database backup created at: " + backupFilePath);
    }

    public void scriptBackupDatabase(String backupFilePath) {
        String sql = String.format("SCRIPT TO '%s'", backupFilePath);
        jdbcTemplate.execute(sql);
        System.out.println("Database backup created at: " + backupFilePath);
    }
}
