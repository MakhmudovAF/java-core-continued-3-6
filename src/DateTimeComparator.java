import java.util.Comparator;

public class DateTimeComparator implements Comparator<DateTime> {

    @Override
    public int compare(DateTime dt1, DateTime dt2) {
        int yearCompare = Integer.compare(dt1.year, dt2.year);
        if (yearCompare != 0) return yearCompare;

        int monthCompare = Integer.compare(dt1.month, dt2.month);
        if (monthCompare != 0) return monthCompare;

        int dayCompare = Integer.compare(dt1.day, dt2.day);
        if (dayCompare != 0) return dayCompare;

        int hoursCompare = Integer.compare(dt1.hours, dt2.hours);
        if (hoursCompare != 0) return hoursCompare;

        int minutesCompare = Integer.compare(dt1.minutes, dt2.minutes);
        if (minutesCompare != 0) return minutesCompare;

        return Integer.compare(dt1.seconds, dt2.seconds);
    }
}