package javaEight.dateTimeApi;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class PeriodAndDuration {
    public static void checkingPeriod() {
        LocalDate date1 = LocalDate.now();
        LocalDate date2 = LocalDate.of(2002, 03, 18);

        Period gap = Period.between(date1, date2);
        System.out.println("Gap between date1 and date2 is: " + gap);
    }

    public static void checkingDuration() {
        LocalTime time1 = LocalTime.now();
        LocalTime time2 = time1.plus(5, ChronoUnit.HOURS);

        Duration gap = Duration.between(time1, time2);
        System.out.println("Duration between time2 and time2: " + gap);
    }
    public static void main(String[] args) {
        checkingPeriod();
        checkingDuration();
    }
}
