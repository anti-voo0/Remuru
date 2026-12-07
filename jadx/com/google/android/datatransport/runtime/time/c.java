package com.google.android.datatransport.runtime.time;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: TestClock.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicLong f77772a;

    public c(long j10) {
        this.f77772a = new AtomicLong(j10);
    }

    @Override // com.google.android.datatransport.runtime.time.a
    public long a() {
        return this.f77772a.get();
    }

    public void b(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException("cannot advance time backwards.");
        }
        this.f77772a.addAndGet(j10);
    }

    public void c() {
        b(1L);
    }
}