package net.time4j;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: TemporalType.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class x0<S, T> implements net.time4j.engine.y<S, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f114463a = 1000000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f114468f = "java.util.TimeZone~";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x0<Date, d0> f114464b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x0<Long, d0> f114465c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x0<Calendar, l1> f114466d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x0<TimeZone, net.time4j.tz.l> f114467e = new e();

    /* JADX INFO: compiled from: TemporalType.java */
    private static class b extends x0<Calendar, l1> {
        private b() {
        }

        @Override // net.time4j.engine.y
        public Class<Calendar> a() {
            return Calendar.class;
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Calendar c(l1 l1Var) {
            Date dateC = x0.f114464b.c(l1Var.t());
            TimeZone timeZoneC = x0.f114467e.c(l1Var.g());
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
            gregorianCalendar.setFirstDayOfWeek(2);
            gregorianCalendar.setMinimalDaysInFirstWeek(4);
            gregorianCalendar.setTimeZone(timeZoneC);
            gregorianCalendar.setTime(dateC);
            return gregorianCalendar;
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public l1 b(Calendar calendar) {
            return l1.h(x0.f114464b.b(calendar.getTime()), x0.f114467e.b(calendar.getTimeZone()));
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: TemporalType.java */
    private static class c extends x0<Date, d0> {
        private c() {
        }

        @Override // net.time4j.engine.y
        public Class<Date> a() {
            return Date.class;
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Date c(d0 d0Var) {
            return new Date(net.time4j.base.c.f(net.time4j.base.c.i(d0Var.j(), 1000L), d0Var.a() / 1000000));
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public d0 b(Date date) {
            long time = date.getTime();
            return d0.a1(net.time4j.base.c.b(time, 1000), net.time4j.base.c.d(time, 1000) * 1000000, net.time4j.scale.f.POSIX);
        }

        c(a aVar) {
        }
    }

    /* JADX INFO: compiled from: TemporalType.java */
    private static class d extends x0<Long, d0> {
        private d() {
        }

        @Override // net.time4j.engine.y
        public Class<Long> a() {
            return Long.class;
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Long c(d0 d0Var) {
            return Long.valueOf(net.time4j.base.c.f(net.time4j.base.c.i(d0Var.j(), 1000L), d0Var.a() / 1000000));
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public d0 b(Long l10) {
            long jLongValue = l10.longValue();
            return d0.a1(net.time4j.base.c.b(jLongValue, 1000), net.time4j.base.c.d(jLongValue, 1000) * 1000000, net.time4j.scale.f.POSIX);
        }

        d(a aVar) {
        }
    }

    /* JADX INFO: compiled from: TemporalType.java */
    private static class e extends x0<TimeZone, net.time4j.tz.l> {
        private e() {
        }

        @Override // net.time4j.engine.y
        public Class<TimeZone> a() {
            return TimeZone.class;
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public TimeZone c(net.time4j.tz.l lVar) {
            if (lVar.F() != null) {
                return new i0(lVar);
            }
            String strB = lVar.G().b();
            if (strB.startsWith("java.util.TimeZone~")) {
                strB = strB.substring(19);
            }
            return TimeZone.getTimeZone(strB);
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.tz.l b(TimeZone timeZone) {
            if (timeZone instanceof i0) {
                return ((i0) timeZone).a();
            }
            return net.time4j.tz.l.Z("java.util.TimeZone~" + timeZone.getID());
        }

        e(a aVar) {
        }
    }

    protected x0() {
    }

    @Override // net.time4j.engine.y
    public abstract T b(S s10);

    @Override // net.time4j.engine.y
    public abstract S c(T t10);
}