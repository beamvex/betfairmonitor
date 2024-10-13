package com.beamvex.utils;

import org.springframework.stereotype.Service;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

@Service
public class TimeComvertorService {

    // Method to convert time string to Date object
    public Date convertTimeToDate(String timeString) throws ParseException {

        // Define the time format
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");

        // Parse the time string into a Date object
        Calendar parsedTime = Calendar.getInstance();

        parsedTime.setTime(timeFormat.parse(timeString));

        // Get the current date and time in the current time zone
        Calendar calendar = Calendar.getInstance();

        // Set the time from the parsed time
        calendar.set(Calendar.HOUR_OF_DAY, parsedTime.get(Calendar.HOUR_OF_DAY));
        calendar.set(Calendar.MINUTE, parsedTime.get(Calendar.MINUTE));
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        // Return the updated Date object representing today at the specified time
        return calendar.getTime();
    }
}