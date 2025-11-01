package javaEight.dateTimeApi;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class ZoneExample {
    public static void zonedTimeAndDate() {
        ZonedDateTime  currentZone = ZonedDateTime.now();
        System.out.println("The current zone is: "+currentZone.getZone());

        ZoneId tokyo = ZoneId.of("Asia/Tokyo");
        ZonedDateTime tokyoZone = currentZone.withZoneSameInstant(tokyo);
        System.out.println("Tokyo time zone is: "+ tokyoZone);

        DateTimeFormatter format = DateTimeFormatter.ofPattern("YYYY-MM-dd HH:mm:ss");
        String formatedDateTime = tokyoZone.format(format);
        System.out.println("Formated Date and Time: "+ formatedDateTime);


    }

    public static void main(String[] args) {
        zonedTimeAndDate();
    }
}
