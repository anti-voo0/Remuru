package com.google.android.material.datepicker;

import android.content.Context;
import androidx.annotation.q0;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import k5.a;

/* JADX INFO: compiled from: DateStrings.java */
/* JADX INFO: loaded from: classes4.dex */
class h {
    private h() {
    }

    static androidx.core.util.p<String, String> a(@q0 Long l10, @q0 Long l11) {
        return b(l10, l11, null);
    }

    static androidx.core.util.p<String, String> b(@q0 Long l10, @q0 Long l11, @q0 SimpleDateFormat simpleDateFormat) {
        if (l10 == null && l11 == null) {
            return new androidx.core.util.p<>(null, null);
        }
        if (l10 == null) {
            return new androidx.core.util.p<>(null, d(l11.longValue(), simpleDateFormat));
        }
        if (l11 == null) {
            return new androidx.core.util.p<>(d(l10.longValue(), simpleDateFormat), null);
        }
        Calendar calendarV = z.v();
        Calendar calendarY = z.y(null);
        calendarY.setTimeInMillis(l10.longValue());
        Calendar calendarY2 = z.y(null);
        calendarY2.setTimeInMillis(l11.longValue());
        if (simpleDateFormat != null) {
            return new androidx.core.util.p<>(simpleDateFormat.format(new Date(l10.longValue())), simpleDateFormat.format(new Date(l11.longValue())));
        }
        return calendarY.get(1) == calendarY2.get(1) ? calendarY.get(1) == calendarV.get(1) ? new androidx.core.util.p<>(g(l10.longValue(), Locale.getDefault()), g(l11.longValue(), Locale.getDefault())) : new androidx.core.util.p<>(g(l10.longValue(), Locale.getDefault()), n(l11.longValue(), Locale.getDefault())) : new androidx.core.util.p<>(n(l10.longValue(), Locale.getDefault()), n(l11.longValue(), Locale.getDefault()));
    }

    static String c(long j10) {
        return d(j10, null);
    }

    static String d(long j10, @q0 SimpleDateFormat simpleDateFormat) {
        return simpleDateFormat != null ? simpleDateFormat.format(new Date(j10)) : q(j10) ? f(j10) : m(j10);
    }

    static String e(Context context, long j10, boolean z10, boolean z11, boolean z12) {
        String strJ = j(j10);
        if (z10) {
            strJ = String.format(context.getString(a.m.f105930v1), strJ);
        }
        return z11 ? String.format(context.getString(a.m.f105909o1), strJ) : z12 ? String.format(context.getString(a.m.W0), strJ) : strJ;
    }

    static String f(long j10) {
        return g(j10, Locale.getDefault());
    }

    static String g(long j10, Locale locale) {
        return z.c(locale).format(new Date(j10));
    }

    static String h(long j10) {
        return i(j10, Locale.getDefault());
    }

    static String i(long j10, Locale locale) {
        return z.p(locale).format(new Date(j10));
    }

    static String j(long j10) {
        return q(j10) ? h(j10) : o(j10);
    }

    static String k(Context context, int i10) {
        return z.v().get(1) == i10 ? String.format(context.getString(a.m.f105870b1), Integer.valueOf(i10)) : String.format(context.getString(a.m.f105873c1), Integer.valueOf(i10));
    }

    static String l(long j10) {
        return z.B(Locale.getDefault()).format(new Date(j10));
    }

    static String m(long j10) {
        return n(j10, Locale.getDefault());
    }

    static String n(long j10, Locale locale) {
        return z.A(locale).format(new Date(j10));
    }

    static String o(long j10) {
        return p(j10, Locale.getDefault());
    }

    static String p(long j10, Locale locale) {
        return z.C(locale).format(new Date(j10));
    }

    private static boolean q(long j10) {
        Calendar calendarV = z.v();
        Calendar calendarY = z.y(null);
        calendarY.setTimeInMillis(j10);
        return calendarV.get(1) == calendarY.get(1);
    }
}