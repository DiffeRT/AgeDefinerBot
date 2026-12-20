import java.util.Date;

public class AgeDefiner {

    private final String timeZone;

    public AgeDefiner(String timeZone) {
        this.timeZone = timeZone;
    }

    public AgeDuration Diff(Date date_2, Date date_1) {
        int year2  = DateUtils.getYear(date_2, timeZone);
        int month2 = DateUtils.getMonth(date_2, timeZone);
        int day2   = DateUtils.getDay(date_2, timeZone);
        int year1  = DateUtils.getYear(date_1, timeZone);
        int month1 = DateUtils.getMonth(date_1, timeZone);
        int day1   = DateUtils.getDay(date_1, timeZone);

        int days, months, years;

        if (date_2.compareTo(date_1) >= 0) {
            if (day2 >= day1) {
                days = day2 - day1;
            }
            else {
                int prevMontIndex = month2 > 1 ? month2 - 1 : 12;   // (m2 - 1) - is needed here
                month2--;
                days = (day2 + DateUtils.daysInMonth(year2, prevMontIndex) - day1);
            }
            if (month2 >= month1) {
                months = month2 - month1;
            }
            else {
                year2--;
                months = (month2 + 12) - month1;
            }
            years = year2 - year1;
            return new AgeDuration(years, months, days, false);
        }
        else {
            return Diff(date_1, date_2).unaryNegative();
        }
    }

    public AgeDuration Age(Date date) {
        Date today = new Date();
        return Diff(today, date);
    }
}
