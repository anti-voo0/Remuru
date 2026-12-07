package org.apache.log4j;

import androidx.fragment.app.c;
import androidx.fragment.app.v0;
import org.apache.log4j.spi.LoggingEvent;

/* JADX INFO: loaded from: classes7.dex */
public abstract class LogXF {
    protected static final Level TRACE = new Level(5000, "TRACE", 7);
    private static final String FQCN = LogXF.class.getName();

    protected LogXF() {
    }

    public static void entering(Logger logger, String str, String str2) {
        if (logger.isDebugEnabled()) {
            logger.callAppenders(new LoggingEvent(FQCN, logger, Level.DEBUG, v0.a(new StringBuilder(String.valueOf(str)), ".", str2, " ENTRY"), null));
        }
    }

    public static void exiting(Logger logger, String str, String str2) {
        if (logger.isDebugEnabled()) {
            logger.callAppenders(new LoggingEvent(FQCN, logger, Level.DEBUG, v0.a(new StringBuilder(String.valueOf(str)), ".", str2, " RETURN"), null));
        }
    }

    public static void throwing(Logger logger, String str, String str2, Throwable th) {
        if (logger.isDebugEnabled()) {
            logger.callAppenders(new LoggingEvent(FQCN, logger, Level.DEBUG, v0.a(new StringBuilder(String.valueOf(str)), ".", str2, " THROW"), th));
        }
    }

    protected static Object[] toArray(Object obj) {
        return new Object[]{obj};
    }

    protected static Boolean valueOf(boolean z10) {
        return z10 ? Boolean.TRUE : Boolean.FALSE;
    }

    protected static Object[] toArray(Object obj, Object obj2) {
        return new Object[]{obj, obj2};
    }

    protected static Object[] toArray(Object obj, Object obj2, Object obj3) {
        return new Object[]{obj, obj2, obj3};
    }

    protected static Character valueOf(char c10) {
        return new Character(c10);
    }

    protected static Object[] toArray(Object obj, Object obj2, Object obj3, Object obj4) {
        return new Object[]{obj, obj2, obj3, obj4};
    }

    protected static Byte valueOf(byte b10) {
        return new Byte(b10);
    }

    protected static Short valueOf(short s10) {
        return new Short(s10);
    }

    protected static Integer valueOf(int i10) {
        return new Integer(i10);
    }

    protected static Long valueOf(long j10) {
        return new Long(j10);
    }

    protected static Float valueOf(float f10) {
        return new Float(f10);
    }

    protected static Double valueOf(double d10) {
        return new Double(d10);
    }

    public static void entering(Logger logger, String str, String str2, String str3) {
        if (logger.isDebugEnabled()) {
            logger.callAppenders(new LoggingEvent(FQCN, logger, Level.DEBUG, c.a(new StringBuilder(String.valueOf(str)), ".", str2, " ENTRY ", str3), null));
        }
    }

    public static void exiting(Logger logger, String str, String str2, String str3) {
        if (logger.isDebugEnabled()) {
            logger.callAppenders(new LoggingEvent(FQCN, logger, Level.DEBUG, c.a(new StringBuilder(String.valueOf(str)), ".", str2, " RETURN ", str3), null));
        }
    }

    public static void entering(Logger logger, String str, String str2, Object obj) {
        String strConcat;
        if (logger.isDebugEnabled()) {
            String strA = v0.a(new StringBuilder(String.valueOf(str)), ".", str2, " ENTRY ");
            if (obj == null) {
                strConcat = String.valueOf(strA).concat("null");
            } else {
                try {
                    strConcat = String.valueOf(strA) + obj;
                } catch (Throwable unused) {
                    strConcat = String.valueOf(strA).concat("?");
                }
            }
            logger.callAppenders(new LoggingEvent(FQCN, logger, Level.DEBUG, strConcat, null));
        }
    }

    public static void exiting(Logger logger, String str, String str2, Object obj) {
        String strConcat;
        if (logger.isDebugEnabled()) {
            String strA = v0.a(new StringBuilder(String.valueOf(str)), ".", str2, " RETURN ");
            if (obj == null) {
                strConcat = String.valueOf(strA).concat("null");
            } else {
                try {
                    strConcat = String.valueOf(strA) + obj;
                } catch (Throwable unused) {
                    strConcat = String.valueOf(strA).concat("?");
                }
            }
            logger.callAppenders(new LoggingEvent(FQCN, logger, Level.DEBUG, strConcat, null));
        }
    }

    public static void entering(Logger logger, String str, String str2, Object[] objArr) {
        String strConcat;
        if (logger.isDebugEnabled()) {
            String strA = v0.a(new StringBuilder(String.valueOf(str)), ".", str2, " ENTRY ");
            if (objArr != null && objArr.length > 0) {
                String str3 = "{";
                int i10 = 0;
                while (i10 < objArr.length) {
                    try {
                        strA = String.valueOf(strA) + str3 + objArr[i10];
                    } catch (Throwable unused) {
                        strA = android.support.v4.media.c.a(new StringBuilder(String.valueOf(strA)), str3, "?");
                    }
                    i10++;
                    str3 = ",";
                }
                strConcat = String.valueOf(strA).concat("}");
            } else {
                strConcat = String.valueOf(strA).concat("{}");
            }
            logger.callAppenders(new LoggingEvent(FQCN, logger, Level.DEBUG, strConcat, null));
        }
    }
}