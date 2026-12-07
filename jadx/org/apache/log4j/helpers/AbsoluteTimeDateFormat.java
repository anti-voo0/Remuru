package org.apache.log4j.helpers;

import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class AbsoluteTimeDateFormat extends DateFormat {
    private static long previousTime = 0;
    private static final long serialVersionUID = -388856345976723342L;
    public static final String DATE_AND_TIME_DATE_FORMAT = "DATE";
    public static final String ABS_TIME_DATE_FORMAT = "ABSOLUTE";
    public static final String ISO8601_DATE_FORMAT = "ISO8601";
    private static char[] previousTimeWithoutMillis = new char[9];

    public AbsoluteTimeDateFormat() {
        setCalendar(Calendar.getInstance());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // java.text.DateFormat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        long time = date.getTime();
        int i10 = (int) (time % 1000);
        long j10 = time - ((long) i10);
        if (j10 == previousTime) {
            char[] cArr = previousTimeWithoutMillis;
            if (cArr[0] == 0) {
                ((DateFormat) this).calendar.setTime(date);
                int length = stringBuffer.length();
                int i11 = ((DateFormat) this).calendar.get(11);
                if (i11 < 10) {
                    stringBuffer.append('0');
                }
                stringBuffer.append(i11);
                stringBuffer.append(':');
                int i12 = ((DateFormat) this).calendar.get(12);
                if (i12 < 10) {
                    stringBuffer.append('0');
                }
                stringBuffer.append(i12);
                stringBuffer.append(':');
                int i13 = ((DateFormat) this).calendar.get(13);
                if (i13 < 10) {
                    stringBuffer.append('0');
                }
                stringBuffer.append(i13);
                stringBuffer.append(',');
                stringBuffer.getChars(length, stringBuffer.length(), previousTimeWithoutMillis, 0);
                previousTime = j10;
            } else {
                stringBuffer.append(cArr);
            }
        }
        if (i10 < 100) {
            stringBuffer.append('0');
        }
        if (i10 < 10) {
            stringBuffer.append('0');
        }
        stringBuffer.append(i10);
        return stringBuffer;
    }

    @Override // java.text.DateFormat
    public Date parse(String str, ParsePosition parsePosition) {
        return null;
    }

    public AbsoluteTimeDateFormat(TimeZone timeZone) {
        setCalendar(Calendar.getInstance(timeZone));
    }
}