package com.google.common.base;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Stopwatch.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b(emulated = true)
@k
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w0 f81983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f81984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f81985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f81986d;

    /* JADX INFO: compiled from: Stopwatch.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81987a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f81987a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f81987a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f81987a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f81987a[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f81987a[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f81987a[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f81987a[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    q0() {
        this.f81983a = w0.b();
    }

    private static String a(TimeUnit unit) {
        switch (a.f81987a[unit.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "μs";
            case 3:
                return "ms";
            case 4:
                return "s";
            case 5:
                return "min";
            case 6:
                return "h";
            case 7:
                return "d";
            default:
                throw new AssertionError();
        }
    }

    private static TimeUnit b(long nanos) {
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(nanos, timeUnit2) > 0) {
            return timeUnit;
        }
        TimeUnit timeUnit3 = TimeUnit.HOURS;
        if (timeUnit3.convert(nanos, timeUnit2) > 0) {
            return timeUnit3;
        }
        TimeUnit timeUnit4 = TimeUnit.MINUTES;
        if (timeUnit4.convert(nanos, timeUnit2) > 0) {
            return timeUnit4;
        }
        TimeUnit timeUnit5 = TimeUnit.SECONDS;
        if (timeUnit5.convert(nanos, timeUnit2) > 0) {
            return timeUnit5;
        }
        TimeUnit timeUnit6 = TimeUnit.MILLISECONDS;
        if (timeUnit6.convert(nanos, timeUnit2) > 0) {
            return timeUnit6;
        }
        TimeUnit timeUnit7 = TimeUnit.MICROSECONDS;
        return timeUnit7.convert(nanos, timeUnit2) > 0 ? timeUnit7 : timeUnit2;
    }

    public static q0 c() {
        q0 q0Var = new q0();
        q0Var.k();
        return q0Var;
    }

    public static q0 d(w0 ticker) {
        q0 q0Var = new q0(ticker);
        q0Var.k();
        return q0Var;
    }

    public static q0 e() {
        return new q0();
    }

    public static q0 f(w0 ticker) {
        return new q0(ticker);
    }

    private long h() {
        return this.f81984b ? (this.f81983a.a() - this.f81986d) + this.f81985c : this.f81985c;
    }

    public long g(TimeUnit desiredUnit) {
        return desiredUnit.convert(h(), TimeUnit.NANOSECONDS);
    }

    public boolean i() {
        return this.f81984b;
    }

    @y5.a
    public q0 j() {
        this.f81985c = 0L;
        this.f81984b = false;
        return this;
    }

    @y5.a
    public q0 k() {
        j0.h0(!this.f81984b, "This stopwatch is already running.");
        this.f81984b = true;
        this.f81986d = this.f81983a.a();
        return this;
    }

    @y5.a
    public q0 l() {
        long jA = this.f81983a.a();
        j0.h0(this.f81984b, "This stopwatch is already stopped.");
        this.f81984b = false;
        this.f81985c = (jA - this.f81986d) + this.f81985c;
        return this;
    }

    public String toString() {
        long jH = h();
        TimeUnit timeUnitB = b(jH);
        return i0.c(jH / TimeUnit.NANOSECONDS.convert(1L, timeUnitB)) + " " + a(timeUnitB);
    }

    q0(w0 ticker) {
        j0.F(ticker, "ticker");
        this.f81983a = ticker;
    }
}