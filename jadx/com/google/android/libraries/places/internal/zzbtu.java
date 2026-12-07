package com.google.android.libraries.places.internal;

import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbtu {
    @h
    public static List zza(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", obj, str, map));
    }

    @h
    public static List zzb(Map map, String str) {
        List listZza = zza(map, str);
        if (listZza == null) {
            return null;
        }
        zzj(listZza);
        return listZza;
    }

    @h
    public static List zzc(Map map, String str) {
        List listZza = zza(map, str);
        if (listZza == null) {
            return null;
        }
        for (int i10 = 0; i10 < listZza.size(); i10++) {
            if (!(listZza.get(i10) instanceof String)) {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", listZza.get(i10), Integer.valueOf(i10), listZza));
            }
        }
        return listZza;
    }

    @h
    public static Map zzd(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", obj, str, map));
    }

    @h
    public static Double zze(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (!(obj instanceof String)) {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' in '%s' is not a number", obj, str, map));
        }
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a double", obj, str));
        }
    }

    @h
    public static Integer zzf(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (!(obj instanceof Double)) {
            if (!(obj instanceof String)) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
            try {
                return Integer.valueOf(Integer.parseInt((String) obj));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
        }
        Double d10 = (Double) obj;
        int iIntValue = d10.intValue();
        if (iIntValue == d10.doubleValue()) {
            return Integer.valueOf(iIntValue);
        }
        new StringBuilder(String.valueOf(d10).length() + 31);
        throw new ClassCastException("Number expected to be integer: ".concat(String.valueOf(d10)));
    }

    @h
    public static String zzg(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", obj, str, map));
    }

    public static Long zzh(Map map, String str) {
        boolean z10;
        int iCharAt;
        String strZzg = zzg(map, str);
        if (strZzg == null) {
            return null;
        }
        try {
            if (strZzg.isEmpty() || strZzg.charAt(strZzg.length() - 1) != 's') {
                throw new ParseException("Invalid duration string: ".concat(strZzg), 0);
            }
            if (strZzg.charAt(0) == '-') {
                strZzg = strZzg.substring(1);
                z10 = true;
            } else {
                z10 = false;
            }
            String strSubstring = strZzg.substring(0, strZzg.length() - 1);
            String strSubstring2 = "";
            int iIndexOf = strSubstring.indexOf(46);
            if (iIndexOf != -1) {
                strSubstring2 = strSubstring.substring(iIndexOf + 1);
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            long jC = Long.parseLong(strSubstring);
            if (strSubstring2.isEmpty()) {
                iCharAt = 0;
            } else {
                iCharAt = 0;
                for (int i10 = 0; i10 < 9; i10++) {
                    iCharAt *= 10;
                    if (i10 < strSubstring2.length()) {
                        if (strSubstring2.charAt(i10) < '0' || strSubstring2.charAt(i10) > '9') {
                            throw new ParseException("Invalid nanoseconds.", 0);
                        }
                        iCharAt = (strSubstring2.charAt(i10) - '0') + iCharAt;
                    }
                }
            }
            if (jC < 0) {
                throw new ParseException("Invalid duration string: ".concat(strZzg), 0);
            }
            if (z10) {
                jC = -jC;
                iCharAt = -iCharAt;
            }
            if (iCharAt <= -1000000000 || iCharAt >= 1000000000) {
                try {
                    jC = com.google.common.math.h.c(jC, iCharAt / 1000000000);
                    iCharAt %= 1000000000;
                } catch (IllegalArgumentException unused) {
                    throw new ParseException("Duration value is out of range.", 0);
                }
            }
            if (jC > 0 && iCharAt < 0) {
                iCharAt += 1000000000;
                jC--;
            }
            if (jC < 0 && iCharAt > 0) {
                iCharAt -= 1000000000;
                jC++;
            }
            if (jC < -315576000000L || jC > 315576000000L) {
                throw new IllegalArgumentException(String.format("Duration is not valid. See proto definition for valid values. Seconds (%s) must be in range [-315,576,000,000, +315,576,000,000]. Nanos (%s) must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds", Long.valueOf(jC), Integer.valueOf(iCharAt)));
            }
            long nanos = TimeUnit.SECONDS.toNanos(jC);
            long j10 = iCharAt;
            long j11 = nanos + j10;
            if (!(((nanos ^ j11) >= 0) | ((j10 ^ nanos) < 0))) {
                j11 = ((j11 >>> 63) ^ 1) + Long.MAX_VALUE;
            }
            return Long.valueOf(j11);
        } catch (ParseException e10) {
            throw new RuntimeException(e10);
        }
    }

    @h
    public static Boolean zzi(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, str, map));
    }

    public static List zzj(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!(list.get(i10) instanceof Map)) {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", list.get(i10), Integer.valueOf(i10), list));
            }
        }
        return list;
    }
}