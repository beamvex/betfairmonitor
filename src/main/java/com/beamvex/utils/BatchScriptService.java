package com.beamvex.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class BatchScriptService {

    @Autowired
    private ExceptionService exceptionService;

    public Process executeBatchScript(String scriptPath) {
        try {
            // Create a ProcessBuilder to start the batch script
            ProcessBuilder processBuilder = new ProcessBuilder("cmd.exe", "/c", scriptPath);

            // Start the process
            return processBuilder.start();

        } catch (IOException e) {
            exceptionService.soften(e);
            return null;
        }
    }
}
