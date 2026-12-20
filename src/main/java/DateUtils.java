import java.time.YearMonth;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.Date;

public class DateUtils {

    public static int getMonth(Date date, String timeZone) {
        TimeZone tz = TimeZone.getTimeZone(timeZone);
        Calendar cal = Calendar.getInstance(tz);
        cal.setTime(date);
        return cal.get(Calendar.MONTH)+1;
    }

    public static int getYear(Date date, String timeZone) {
        TimeZone tz = TimeZone.getTimeZone(timeZone);
        Calendar cal = Calendar.getInstance(tz);
        cal.setTime(date);
        return cal.get(Calendar.YEAR);
    }

    public static int getDay(Date date, String timeZone) {
        TimeZone tz = TimeZone.getTimeZone(timeZone);
        Calendar cal = Calendar.getInstance(tz);
        cal.setTime(date);
        return cal.get(Calendar.DAY_OF_MONTH);
    }

    public static int daysInMonth(int year, int month) {
/*      Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.MONTH, month);
        return calendar.getActualMaximum(Calendar.DAY_OF_MONTH);*/
        return YearMonth.of(year, month).lengthOfMonth();
    }
}
