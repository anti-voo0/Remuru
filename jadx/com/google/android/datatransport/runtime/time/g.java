package com.google.android.datatransport.runtime.time;

import android.os.SystemClock;

/* JADX INFO: compiled from: UptimeClock.java */
/* JADX INFO: loaded from: classes3.dex */
public class g implements a {
    @Override // com.google.android.datatransport.runtime.time.a
    public long a() {
        return SystemClock.elapsedRealtime();
    }
}