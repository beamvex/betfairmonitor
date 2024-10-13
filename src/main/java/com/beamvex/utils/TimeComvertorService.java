package com.beamvex.utils;

import org.springframework.stereotype.Service;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class TimeComvertorService {

    // Method to convert time string to Date object
    public Date convertTimeToDate(String timeString) throws ParseException {
        // Define the time format
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");

        // Parse the time string into a Date object
        return timeFormat.parse(timeString);
    }
}