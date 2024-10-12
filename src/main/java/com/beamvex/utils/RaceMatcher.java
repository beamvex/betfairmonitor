package com.beamvex.utils;

import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class RaceMatcher {

    // Regular expression pattern with groups
    String raceTime = "(\\d{2})\\:(\\d{2})";

    // Compile the pattern
    Pattern pattern = Pattern.compile(raceTime);

    public String[] matchRaceTime(String linkText) {
        Matcher matches = pattern.matcher(linkText);

        if (matches.find()) {
            return new String[]{matches.group(1), matches.group(2)};
        }
        return null;
    }

}
