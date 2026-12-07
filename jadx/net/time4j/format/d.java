package net.time4j.format;

import com.amap.api.col.s.b0;
import java.lang.Comparable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.objectweb.asm.d0;

/* JADX INFO: compiled from: DisplayElement.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class d<V extends Comparable<V>> extends net.time4j.engine.e<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, String> f113567a;

    static {
        HashMap mapA = b0.a("YEAR_OF_DISPLAY", "L_year", "MONTH_AS_NUMBER", "L_month");
        mapA.put("HOUR_FROM_0_TO_24", "L_hour");
        mapA.put("DAY_OF_MONTH", "L_day");
        mapA.put("DAY_OF_DIVISION", "L_day");
        f113567a = Collections.unmodifiableMap(mapA);
    }

    protected d(String str) {
        super(str);
    }

    @Override // net.time4j.engine.e, net.time4j.engine.q
    public String S(Locale locale) {
        String str;
        switch (l()) {
            case d0.f117361q /* 69 */:
            case 'e':
                str = "L_weekday";
                break;
            case 'G':
                str = "L_era";
                break;
            case 'H':
            case 'K':
            case 'h':
            case org.objectweb.asm.w.T1 /* 107 */:
                str = "L_hour";
                break;
            case 'M':
                str = "L_month";
                break;
            case org.objectweb.asm.w.f117734t1 /* 81 */:
                str = "L_quarter";
                break;
            case org.objectweb.asm.w.f117764z1 /* 87 */:
            case org.objectweb.asm.w.f117665f2 /* 119 */:
                str = "L_week";
                break;
            case 'Y':
            case org.objectweb.asm.w.f117655d2 /* 117 */:
            case org.objectweb.asm.w.f117675h2 /* 121 */:
                str = "L_year";
                break;
            case 'd':
                str = "L_day";
                break;
            case 'm':
                str = "L_minute";
                break;
            case org.objectweb.asm.w.f117645b2 /* 115 */:
                str = "L_second";
                break;
            default:
                String strName = name();
                str = f113567a.get(strName);
                if (str == null) {
                    return strName;
                }
                break;
        }
        String str2 = b.f(locale).o().get(str);
        return str2 == null ? name() : str2;
    }
}