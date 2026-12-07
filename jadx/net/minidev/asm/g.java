package net.minidev.asm;

import androidx.navigation.f3;
import com.amap.api.services.core.AMapException;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.TreeMap;

/* JADX INFO: compiled from: ConvertDate.java */
/* JADX INFO: loaded from: classes7.dex */
public class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static TimeZone f112340d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static TreeMap<String, Integer> f112337a = new TreeMap<>(new a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static TreeMap<String, Integer> f112338b = new TreeMap<>(new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static HashSet<String> f112339c = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static TreeMap<String, TimeZone> f112341e = new TreeMap<>();

    /* JADX INFO: compiled from: ConvertDate.java */
    public static class a implements Comparator<String> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str.compareToIgnoreCase(str2);
        }
    }

    static {
        f112339c.add("à");
        f112339c.add("at");
        f112339c.add("MEZ");
        f112339c.add("Uhr");
        f112339c.add("h");
        f112339c.add("pm");
        f112339c.add("PM");
        f112339c.add("am");
        f112339c.add("AM");
        f112339c.add("min");
        f112339c.add("um");
        f112339c.add("o'clock");
        for (String str : TimeZone.getAvailableIDs()) {
            f112341e.put(str, TimeZone.getTimeZone(str));
        }
        for (Locale locale : DateFormatSymbols.getAvailableLocales()) {
            if (!"ja".equals(locale.getLanguage()) && !"ko".equals(locale.getLanguage()) && !"zh".equals(locale.getLanguage())) {
                DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
                String[] months = dateFormatSymbols.getMonths();
                for (int i10 = 0; i10 < months.length; i10++) {
                    if (months[i10].length() != 0) {
                        d(f112337a, months[i10], Integer.valueOf(i10));
                    }
                }
                String[] shortMonths = dateFormatSymbols.getShortMonths();
                for (int i11 = 0; i11 < shortMonths.length; i11++) {
                    String str2 = shortMonths[i11];
                    if (str2.length() != 0 && !Character.isDigit(str2.charAt(str2.length() - 1))) {
                        d(f112337a, shortMonths[i11], Integer.valueOf(i11));
                        d(f112337a, shortMonths[i11].replace(".", ""), Integer.valueOf(i11));
                    }
                }
                String[] weekdays = dateFormatSymbols.getWeekdays();
                for (int i12 = 0; i12 < weekdays.length; i12++) {
                    String str3 = weekdays[i12];
                    if (str3.length() != 0) {
                        d(f112338b, str3, Integer.valueOf(i12));
                        d(f112338b, str3.replace(".", ""), Integer.valueOf(i12));
                    }
                }
                String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
                for (int i13 = 0; i13 < shortWeekdays.length; i13++) {
                    String str4 = shortWeekdays[i13];
                    if (str4.length() != 0) {
                        d(f112338b, str4, Integer.valueOf(i13));
                        d(f112338b, str4.replace(".", ""), Integer.valueOf(i13));
                    }
                }
            }
        }
    }

    private static Date a(StringTokenizer stringTokenizer, Calendar calendar, String str) {
        if (str == null) {
            if (!stringTokenizer.hasMoreTokens()) {
                return calendar.getTime();
            }
            str = stringTokenizer.nextToken();
        }
        return b(stringTokenizer, calendar, str);
    }

    private static Date b(StringTokenizer stringTokenizer, Calendar calendar, String str) {
        calendar.set(11, Integer.parseInt(l(stringTokenizer, str, calendar)));
        if (!stringTokenizer.hasMoreTokens()) {
            return calendar.getTime();
        }
        String strL = l(stringTokenizer, stringTokenizer.nextToken(), calendar);
        if (strL == null) {
            return calendar.getTime();
        }
        calendar.set(12, Integer.parseInt(strL));
        if (!stringTokenizer.hasMoreTokens()) {
            return calendar.getTime();
        }
        String strL2 = l(stringTokenizer, stringTokenizer.nextToken(), calendar);
        if (strL2 == null) {
            return calendar.getTime();
        }
        calendar.set(13, Integer.parseInt(strL2));
        if (!stringTokenizer.hasMoreTokens()) {
            return calendar.getTime();
        }
        String strL3 = l(stringTokenizer, stringTokenizer.nextToken(), calendar);
        if (strL3 == null) {
            return calendar.getTime();
        }
        String strL4 = l(stringTokenizer, strL3, calendar);
        if (strL4.length() == 4 && Character.isDigit(strL4.charAt(0))) {
            calendar.set(1, i(strL4));
        }
        return calendar.getTime();
    }

    public static Date c(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof Number) {
            return new Date(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            throw new RuntimeException(f3.a(obj, new StringBuilder("Primitive: Can not convert "), " to int"));
        }
        StringTokenizer stringTokenizer = new StringTokenizer(((String) obj).replace("p.m.", "pm").replace("a.m.", "am"), " -/:,.+年月日曜時分秒");
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        String strNextToken = stringTokenizer.nextToken();
        if (strNextToken.length() == 4 && Character.isDigit(strNextToken.charAt(0))) {
            return h(stringTokenizer, strNextToken);
        }
        if (f112338b.containsKey(strNextToken)) {
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            strNextToken = stringTokenizer.nextToken();
        }
        if (f112337a.containsKey(strNextToken)) {
            return f(stringTokenizer, strNextToken);
        }
        if (Character.isDigit(strNextToken.charAt(0))) {
            return e(stringTokenizer, strNextToken);
        }
        return null;
    }

    private static void d(TreeMap<String, Integer> treeMap, String str, Integer num) {
        treeMap.put(str, num);
        treeMap.put(str.replace("é", "e").replace("û", "u"), num);
    }

    private static Date e(StringTokenizer stringTokenizer, String str) {
        GregorianCalendar gregorianCalendarJ = j();
        gregorianCalendarJ.set(5, Integer.parseInt(str));
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        gregorianCalendarJ.set(2, k(stringTokenizer.nextToken()).intValue());
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        gregorianCalendarJ.set(1, i(stringTokenizer.nextToken()));
        return a(stringTokenizer, gregorianCalendarJ, null);
    }

    private static Date f(StringTokenizer stringTokenizer, String str) {
        GregorianCalendar gregorianCalendarJ = j();
        Integer num = f112337a.get(str);
        if (num == null) {
            throw new NullPointerException(android.support.v4.media.d.a("can not parse ", str, " as month"));
        }
        gregorianCalendarJ.set(2, num.intValue());
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        gregorianCalendarJ.set(5, Integer.parseInt(stringTokenizer.nextToken()));
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        String strNextToken = stringTokenizer.nextToken();
        if (Character.isLetter(strNextToken.charAt(0))) {
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            strNextToken = stringTokenizer.nextToken();
        }
        if (strNextToken.length() == 4) {
            gregorianCalendarJ.set(1, i(strNextToken));
        } else if (strNextToken.length() == 2) {
            return b(stringTokenizer, gregorianCalendarJ, strNextToken);
        }
        return a(stringTokenizer, gregorianCalendarJ, null);
    }

    public static Integer g(String str) {
        return f112337a.get(str);
    }

    private static Date h(StringTokenizer stringTokenizer, String str) {
        GregorianCalendar gregorianCalendarJ = j();
        gregorianCalendarJ.set(1, Integer.parseInt(str));
        if (!stringTokenizer.hasMoreTokens()) {
            return gregorianCalendarJ.getTime();
        }
        gregorianCalendarJ.set(2, k(stringTokenizer.nextToken()).intValue());
        if (!stringTokenizer.hasMoreTokens()) {
            return gregorianCalendarJ.getTime();
        }
        String strNextToken = stringTokenizer.nextToken();
        if (!Character.isDigit(strNextToken.charAt(0))) {
            return gregorianCalendarJ.getTime();
        }
        if (strNextToken.length() == 5 && strNextToken.charAt(2) == 'T') {
            gregorianCalendarJ.set(5, Integer.parseInt(strNextToken.substring(0, 2)));
            return a(stringTokenizer, gregorianCalendarJ, strNextToken.substring(3));
        }
        gregorianCalendarJ.set(5, Integer.parseInt(strNextToken));
        return a(stringTokenizer, gregorianCalendarJ, null);
    }

    private static int i(String str) {
        int i10 = Integer.parseInt(str);
        return i10 < 100 ? i10 > 30 ? i10 + 2000 : i10 + AMapException.f71899s3 : i10;
    }

    private static GregorianCalendar j() {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(2000, 0, 0, 0, 0, 0);
        TimeZone timeZone = f112340d;
        if (timeZone != null) {
            gregorianCalendar.setTimeZone(timeZone);
        }
        TimeZone timeZone2 = gregorianCalendar.getTimeZone();
        if (timeZone2 == null) {
            timeZone2 = TimeZone.getDefault();
        }
        gregorianCalendar.setTimeInMillis(-timeZone2.getRawOffset());
        return gregorianCalendar;
    }

    private static Integer k(String str) {
        if (Character.isDigit(str.charAt(0))) {
            return Integer.valueOf(Integer.parseInt(str) - 1);
        }
        Integer num = f112337a.get(str);
        if (num != null) {
            return num;
        }
        throw new NullPointerException(android.support.v4.media.d.a("can not parse ", str, " as month"));
    }

    private static String l(StringTokenizer stringTokenizer, String str, Calendar calendar) {
        while (true) {
            TimeZone timeZone = f112341e.get(str);
            if (timeZone != null) {
                calendar.setTimeZone(timeZone);
                if (!stringTokenizer.hasMoreTokens()) {
                    return null;
                }
                str = stringTokenizer.nextToken();
            } else {
                if (!f112339c.contains(str)) {
                    return str;
                }
                if (str.equalsIgnoreCase("pm")) {
                    calendar.add(9, 1);
                }
                if (str.equalsIgnoreCase("am")) {
                    calendar.add(9, 0);
                }
                if (!stringTokenizer.hasMoreTokens()) {
                    return null;
                }
                str = stringTokenizer.nextToken();
            }
        }
    }
}