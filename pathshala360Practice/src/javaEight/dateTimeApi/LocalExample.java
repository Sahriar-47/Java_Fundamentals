package javaEight.dateTimeApi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;

public class LocalExample {
    public static void localDateTimeApi() {
        LocalDate date = LocalDate.now();
        System.out.println("The current date is: "+date);

        LocalTime time = LocalTime.now();
        System.out.println("The current time is: " +time);

        LocalDateTime current = LocalDateTime.now();
        System.out.println("Current date and time: "+ current);

        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-mm-yy hh:mm:ss");
        String formattedDateTime = current.format(format);
        System.out.println("In formatted manner: "+formattedDateTime);


        Month month = current.getMonth();
        int day = current.getDayOfMonth();
        int seconds = current.getSecond();
        System.out.println("Month: "+month+" day: "+day+" seconds: "+seconds);

        LocalDate date2 = LocalDate.of(2002,03,18);
        System.out.println("date of birth: "+date2);

        LocalDateTime specificDate = current.withDayOfMonth(18).withYear(2002);
        System.out.println("Specific date with current time: "+specificDate);
    }

    public static void main(String[] args) {
        localDateTimeApi();
    }
}
