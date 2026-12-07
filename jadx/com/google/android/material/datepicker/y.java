package com.google.android.material.datepicker;

import androidx.annotation.q0;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: TimeSource.java */
/* JADX INFO: loaded from: classes4.dex */
class y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y f79225c = new y(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final Long f79226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final TimeZone f79227b;

    private y(@q0 Long l10, @q0 TimeZone timeZone) {
        this.f79226a = l10;
        this.f79227b = timeZone;
    }

    static y a(long j10) {
        return new y(Long.valueOf(j10), null);
    }

    static y b(long j10, @q0 TimeZone timeZone) {
        return new y(Long.valueOf(j10), timeZone);
    }

    static y e() {
        return f79225c;
    }

    Calendar c() {
        return d(this.f79227b);
    }

    Calendar d(@q0 TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l10 = this.f79226a;
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        return calendar;
    }
}