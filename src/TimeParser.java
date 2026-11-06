package src;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

public class TimeParser {

    private static final DateTimeFormatter[] FORMATS = {
        DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH),
        DateTimeFormatter.ofPattern("h a", Locale.ENGLISH)
    };

    public static LocalTime parse(String input) {
        for (DateTimeFormatter format : FORMATS) {
            try {
                return LocalTime.parse(input.trim().toUpperCase(), format);
            } catch (DateTimeParseException ignored) {
                // Try the next format.
            }
        }

        throw new IllegalArgumentException(
                "Invalid time. Example: 9:30 AM or 2 PM."
        );
    }

    public static int toMinutes(String input) {
        LocalTime time = parse(input);
        return time.getHour() * 60 + time.getMinute();
    }
}
