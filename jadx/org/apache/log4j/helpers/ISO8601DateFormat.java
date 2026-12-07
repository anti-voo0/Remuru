package org.apache.log4j.helpers;

import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParsePosition;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class ISO8601DateFormat extends AbsoluteTimeDateFormat {
    private static long lastTime = 0;
    private static char[] lastTimeString = new char[20];
    private static final long serialVersionUID = -759840745298755296L;

    public ISO8601DateFormat() {
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // org.apache.log4j.helpers.AbsoluteTimeDateFormat, java.text.DateFormat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        String str;
        long time = date.getTime();
        int i10 = (int) (time % 1000);
        long j10 = time - ((long) i10);
        if (j10 == lastTime) {
            char[] cArr = lastTimeString;
            if (cArr[0] == 0) {
                ((DateFormat) this).calendar.setTime(date);
                int length = stringBuffer.length();
                stringBuffer.append(((DateFormat) this).calendar.get(1));
                switch (((DateFormat) this).calendar.get(2)) {
                    case 0:
                        str = "-01-";
                        break;
                    case 1:
                        str = "-02-";
                        break;
                    case 2:
                        str = "-03-";
                        break;
                    case 3:
                        str = "-04-";
                        break;
                    case 4:
                        str = "-05-";
                        break;
                    case 5:
                        str = "-06-";
                        break;
                    case 6:
                        str = "-07-";
                        break;
                    case 7:
                        str = "-08-";
                        break;
                    case 8:
                        str = "-09-";
                        break;
                    case 9:
                        str = "-10-";
                        break;
                    case 10:
                        str = "-11-";
                        break;
                    case 11:
                        str = "-12-";
                        break;
                    default:
                        str = "-NA-";
                        break;
                }
                stringBuffer.append(str);
                int i11 = ((DateFormat) this).calendar.get(5);
                if (i11 < 10) {
                    stringBuffer.append('0');
                }
                stringBuffer.append(i11);
                stringBuffer.append(' ');
                int i12 = ((DateFormat) this).calendar.get(11);
                if (i12 < 10) {
                    stringBuffer.append('0');
                }
                stringBuffer.append(i12);
                stringBuffer.append(':');
                int i13 = ((DateFormat) this).calendar.get(12);
                if (i13 < 10) {
                    stringBuffer.append('0');
                }
                stringBuffer.append(i13);
                stringBuffer.append(':');
                int i14 = ((DateFormat) this).calendar.get(13);
                if (i14 < 10) {
                    stringBuffer.append('0');
                }
                stringBuffer.append(i14);
                stringBuffer.append(',');
                stringBuffer.getChars(length, stringBuffer.length(), lastTimeString, 0);
                lastTime = j10;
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

    @Override // org.apache.log4j.helpers.AbsoluteTimeDateFormat, java.text.DateFormat
    public Date parse(String str, ParsePosition parsePosition) {
        return null;
    }

    public ISO8601DateFormat(TimeZone timeZone) {
        super(timeZone);
    }
}