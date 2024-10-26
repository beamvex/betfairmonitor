package com.beamvex.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JSONService {

    @Autowired
    private ExceptionService exceptionService;

    public String stringify(Object myObject) {

        try {
            // Convert to JSON string using Jackson
            ObjectMapper objectMapper = new ObjectMapper();

            objectMapper.findAndRegisterModules();

            // Print the JSON string
            return (objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(myObject));
        } catch (Exception e) {
            exceptionService.soften(e);
            return null;
        }
    }
}
