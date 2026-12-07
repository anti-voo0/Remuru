package com.loc;

import androidx.compose.material3.internal.j1;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: DateUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fw {
    private static long a(long j10) {
        return j10 - b(j10);
    }

    private static long b(long j10) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j10));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    private static long a(long j10, long j11) {
        long jB = b(j11) + a(j10);
        long jAbs = Math.abs(jB - j11);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jB));
        int i10 = calendar.get(11);
        if (i10 == 23 && jAbs >= 82800000) {
            jB -= j1.f23309b;
        }
        return (i10 != 0 || jAbs < 82800000) ? jB : jB + j1.f23309b;
    }

    public static long a(long j10, long j11, int i10) {
        if (i10 <= 0) {
            return j10;
        }
        try {
            return Math.abs(j10 - j11) > ((long) i10) * 31536000000L ? a(j10, j11) : j10;
        } catch (Throwable unused) {
            return j10;
        }
    }
}