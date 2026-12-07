package org.ocpsoft.prettytime;

import androidx.compose.runtime.l2;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.ocpsoft.prettytime.impl.ResourcesTimeUnit;
import org.ocpsoft.prettytime.impl.a;
import org.ocpsoft.prettytime.impl.b;
import org.ocpsoft.prettytime.units.Century;
import org.ocpsoft.prettytime.units.Day;
import org.ocpsoft.prettytime.units.Decade;
import org.ocpsoft.prettytime.units.Hour;
import org.ocpsoft.prettytime.units.JustNow;
import org.ocpsoft.prettytime.units.Millennium;
import org.ocpsoft.prettytime.units.Millisecond;
import org.ocpsoft.prettytime.units.Minute;
import org.ocpsoft.prettytime.units.Month;
import org.ocpsoft.prettytime.units.Second;
import org.ocpsoft.prettytime.units.Week;
import org.ocpsoft.prettytime.units.Year;

/* JADX INFO: loaded from: classes7.dex */
public class PrettyTime {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Date f117804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Locale f117805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Map<TimeUnit, TimeFormat> f117806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile List<TimeUnit> f117807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f117808e;

    public PrettyTime() {
        this.f117805b = Locale.getDefault();
        this.f117806c = new LinkedHashMap();
        B();
    }

    private void B() {
        a(new JustNow());
        a(new Millisecond());
        a(new Second());
        a(new Minute());
        a(new Hour());
        a(new Day());
        a(new Week());
        a(new Month());
        a(new Year());
        a(new Decade());
        a(new Century());
        a(new Millennium());
    }

    private Date C() {
        return new Date();
    }

    private void a(ResourcesTimeUnit resourcesTimeUnit) {
        D(resourcesTimeUnit, new b(resourcesTimeUnit, this.f117808e));
    }

    private Duration c(long j10) {
        long jAbs = Math.abs(j10);
        List<TimeUnit> listA = A();
        a aVar = new a();
        int i10 = 0;
        while (i10 < listA.size()) {
            TimeUnit timeUnit = listA.get(i10);
            long jAbs2 = Math.abs(timeUnit.a());
            long jAbs3 = Math.abs(timeUnit.b());
            boolean z10 = i10 == listA.size() - 1;
            if (0 == jAbs3 && !z10) {
                jAbs3 = listA.get(i10 + 1).a() / timeUnit.a();
            }
            if (jAbs3 * jAbs2 > jAbs || z10) {
                aVar.i(timeUnit);
                if (jAbs2 > jAbs) {
                    aVar.h(y(j10));
                    aVar.g(0L);
                    return aVar;
                }
                aVar.h(j10 / jAbs2);
                aVar.g(j10 - (aVar.f() * jAbs2));
                return aVar;
            }
            i10++;
        }
        return aVar;
    }

    private long y(long j10) {
        return 0 > j10 ? -1L : 1L;
    }

    public List<TimeUnit> A() {
        if (this.f117807d == null) {
            ArrayList arrayList = new ArrayList(this.f117806c.keySet());
            Collections.sort(arrayList, new org.ocpsoft.prettytime.units.a());
            this.f117807d = Collections.unmodifiableList(arrayList);
        }
        return this.f117807d;
    }

    public PrettyTime D(TimeUnit timeUnit, TimeFormat timeFormat) {
        if (timeUnit == null) {
            throw new IllegalArgumentException("Unit to register must not be null.");
        }
        if (timeFormat == null) {
            throw new IllegalArgumentException("Format to register must not be null.");
        }
        this.f117807d = null;
        this.f117806c.put(timeUnit, timeFormat);
        if (timeUnit instanceof LocaleAware) {
            ((LocaleAware) timeUnit).setLocale(this.f117805b);
        }
        if (timeFormat instanceof LocaleAware) {
            ((LocaleAware) timeFormat).setLocale(this.f117805b);
        }
        return this;
    }

    public <UNIT extends TimeUnit> TimeFormat E(Class<UNIT> cls) {
        if (cls == null) {
            return null;
        }
        for (TimeUnit timeUnit : this.f117806c.keySet()) {
            if (cls.isAssignableFrom(timeUnit.getClass())) {
                this.f117807d = null;
                return this.f117806c.remove(timeUnit);
            }
        }
        return null;
    }

    public TimeFormat F(TimeUnit timeUnit) {
        if (timeUnit == null) {
            return null;
        }
        this.f117807d = null;
        return this.f117806c.remove(timeUnit);
    }

    public PrettyTime G(Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        this.f117805b = locale;
        for (TimeUnit timeUnit : this.f117806c.keySet()) {
            if (timeUnit instanceof LocaleAware) {
                ((LocaleAware) timeUnit).setLocale(locale);
            }
        }
        for (TimeFormat timeFormat : this.f117806c.values()) {
            if (timeFormat instanceof LocaleAware) {
                ((LocaleAware) timeFormat).setLocale(locale);
            }
        }
        this.f117807d = null;
        return this;
    }

    public PrettyTime H(Date date) {
        this.f117804a = date;
        return this;
    }

    public Duration b(Date date) {
        if (date == null) {
            date = new Date();
        }
        Date date2 = this.f117804a;
        if (date2 == null) {
            date2 = new Date();
        }
        return c(date.getTime() - date2.getTime());
    }

    public List<Duration> d(Date date) {
        if (date == null) {
            date = new Date();
        }
        Date date2 = this.f117804a;
        if (date2 == null) {
            date2 = new Date();
        }
        ArrayList arrayList = new ArrayList();
        Duration durationC = c(date.getTime() - date2.getTime());
        arrayList.add(durationC);
        while (0 != durationC.c()) {
            durationC = c(durationC.c());
            if (arrayList.size() > 0 && ((Duration) l2.a(arrayList, 1)).a().equals(((a) durationC).a())) {
                break;
            }
            if (((a) durationC).a().c()) {
                arrayList.add(durationC);
            }
        }
        return arrayList;
    }

    public List<TimeUnit> e() {
        List<TimeUnit> listA = A();
        this.f117807d = null;
        this.f117806c.clear();
        return listA;
    }

    public String f(Calendar calendar) {
        return calendar == null ? g(new Date()) : g(calendar.getTime());
    }

    public String g(Date date) {
        if (date == null) {
            date = new Date();
        }
        return i(b(date));
    }

    public String h(List<Duration> list) {
        if (list == null || list.isEmpty()) {
            return g(new Date());
        }
        StringBuilder sb2 = new StringBuilder();
        TimeFormat timeFormatV = null;
        Duration duration = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            duration = list.get(i10);
            timeFormatV = v(duration.a());
            if (i10 < list.size() - 1) {
                sb2.append(timeFormatV.d(duration));
                sb2.append(" ");
            } else {
                sb2.append(timeFormatV.b(duration));
            }
        }
        return timeFormatV.c(duration, sb2.toString());
    }

    public String i(Duration duration) {
        if (duration == null) {
            return g(new Date());
        }
        TimeFormat timeFormatV = v(duration.a());
        return timeFormatV.a(duration, timeFormatV.b(duration));
    }

    public String j(Calendar calendar) {
        return calendar == null ? k(new Date()) : m(b(calendar.getTime()));
    }

    public String k(Date date) {
        return m(b(date));
    }

    public String l(List<Duration> list) {
        if (list == null || list.isEmpty()) {
            return g(new Date());
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Duration duration = list.get(i10);
            TimeFormat timeFormatV = v(duration.a());
            if (i10 < list.size() - 1) {
                sb2.append(timeFormatV.d(duration));
                sb2.append(" ");
            } else {
                sb2.append(timeFormatV.b(duration));
            }
        }
        return sb2.toString();
    }

    public String m(Duration duration) {
        return duration == null ? g(new Date()) : v(duration.a()).b(duration);
    }

    public String n(Calendar calendar) {
        return calendar == null ? k(new Date()) : q(b(calendar.getTime()));
    }

    public String o(Date date) {
        return q(b(date));
    }

    public String p(List<Duration> list) {
        if (list == null || list.isEmpty()) {
            return g(new Date());
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Duration duration = list.get(i10);
            sb2.append(v(duration.a()).d(duration));
            if (i10 < list.size() - 1) {
                sb2.append(" ");
            }
        }
        return sb2.toString();
    }

    public String q(Duration duration) {
        return duration == null ? g(new Date()) : v(duration.a()).d(duration);
    }

    public String r(Calendar calendar) {
        return calendar == null ? s(new Date()) : s(calendar.getTime());
    }

    public String s(Date date) {
        if (date == null) {
            date = new Date();
        }
        return u(b(date));
    }

    public String t(List<Duration> list) {
        if (list == null || list.isEmpty()) {
            return g(new Date());
        }
        StringBuilder sb2 = new StringBuilder();
        TimeFormat timeFormatV = null;
        Duration duration = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            duration = list.get(i10);
            timeFormatV = v(duration.a());
            sb2.append(timeFormatV.d(duration));
            if (i10 < list.size() - 1) {
                sb2.append(" ");
            }
        }
        return timeFormatV.c(duration, sb2.toString());
    }

    public String toString() {
        return "PrettyTime [reference=" + this.f117804a + ", locale=" + this.f117805b + "]";
    }

    public String u(Duration duration) {
        if (duration == null) {
            return s(new Date());
        }
        TimeFormat timeFormatV = v(duration.a());
        return timeFormatV.c(duration, timeFormatV.d(duration));
    }

    public TimeFormat v(TimeUnit timeUnit) {
        if (timeUnit == null || this.f117806c.get(timeUnit) == null) {
            return null;
        }
        return this.f117806c.get(timeUnit);
    }

    public Locale w() {
        return this.f117805b;
    }

    public Date x() {
        return this.f117804a;
    }

    public <UNIT extends TimeUnit> UNIT z(Class<UNIT> cls) {
        if (cls == null) {
            return null;
        }
        Iterator<TimeUnit> it = this.f117806c.keySet().iterator();
        while (it.hasNext()) {
            UNIT unit = (UNIT) it.next();
            if (cls.isAssignableFrom(unit.getClass())) {
                return unit;
            }
        }
        return null;
    }

    public PrettyTime(String str) {
        this.f117805b = Locale.getDefault();
        this.f117806c = new LinkedHashMap();
        this.f117808e = str;
        B();
    }

    public PrettyTime(Date date) {
        this();
        H(date);
    }

    public PrettyTime(Date date, String str) {
        this(str);
        H(date);
    }

    public PrettyTime(Locale locale) {
        this.f117805b = Locale.getDefault();
        this.f117806c = new LinkedHashMap();
        G(locale);
        B();
    }

    public PrettyTime(Locale locale, String str) {
        this.f117805b = Locale.getDefault();
        this.f117806c = new LinkedHashMap();
        this.f117808e = str;
        G(locale);
        B();
    }

    public PrettyTime(Date date, Locale locale) {
        this(locale);
        H(date);
    }

    public PrettyTime(Date date, Locale locale, String str) {
        this(locale, str);
        H(date);
    }
}