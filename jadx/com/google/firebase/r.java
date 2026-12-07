package com.google.firebase;

import android.os.SystemClock;
import androidx.annotation.o0;

/* JADX INFO: compiled from: StartupTime.java */
/* JADX INFO: loaded from: classes5.dex */
@r5.c
public abstract class r {
    @o0
    public static r a(long j10, long j11, long j12) {
        return new a(j10, j11, j12);
    }

    @o0
    public static r e() {
        return new a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }

    public abstract long b();

    public abstract long c();

    public abstract long d();
}