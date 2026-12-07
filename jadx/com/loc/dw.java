package com.loc;

import android.os.SystemClock;
import android.util.LongSparseArray;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: RssiInfoManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class dw {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dw f91994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Object f91995h = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f92000e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f92001f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LongSparseArray<a> f91996a = new LongSparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LongSparseArray<a> f91997b = new LongSparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LongSparseArray<a> f91998c = new LongSparseArray<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LongSparseArray<a> f91999d = new LongSparseArray<>();

    /* JADX INFO: compiled from: RssiInfoManager.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f92002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f92003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f92004c;

        private a() {
        }

        /* synthetic */ a(byte b10) {
            this();
        }
    }

    private dw() {
    }

    public static dw a() {
        if (f91994g == null) {
            synchronized (f91995h) {
                try {
                    if (f91994g == null) {
                        f91994g = new dw();
                    }
                } finally {
                }
            }
        }
        return f91994g;
    }

    private static long b() {
        return SystemClock.elapsedRealtime();
    }

    final short a(long j10) {
        return a(this.f91996a, j10);
    }

    final short b(long j10) {
        return a(this.f91998c, j10);
    }

    private static short a(LongSparseArray<a> longSparseArray, long j10) {
        synchronized (longSparseArray) {
            try {
                a aVar = longSparseArray.get(j10);
                if (aVar == null) {
                    return (short) 0;
                }
                short sMax = (short) Math.max(1L, Math.min(32767L, (b() - aVar.f92003b) / 1000));
                if (!aVar.f92004c) {
                    sMax = (short) (-sMax);
                }
                return sMax;
            } finally {
            }
        }
    }

    final void b(List<dv> list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.f92001f) {
            a(list, this.f91998c, this.f91999d);
            LongSparseArray<a> longSparseArray = this.f91998c;
            this.f91998c = this.f91999d;
            this.f91999d = longSparseArray;
            longSparseArray.clear();
        }
    }

    final void a(List<dv> list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.f92000e) {
            a(list, this.f91996a, this.f91997b);
            LongSparseArray<a> longSparseArray = this.f91996a;
            this.f91996a = this.f91997b;
            this.f91997b = longSparseArray;
            longSparseArray.clear();
        }
    }

    private static void a(List<dv> list, LongSparseArray<a> longSparseArray, LongSparseArray<a> longSparseArray2) {
        long jB = b();
        int size = longSparseArray.size();
        byte b10 = 0;
        Iterator<dv> it = list.iterator();
        if (size == 0) {
            while (it.hasNext()) {
                dv next = it.next();
                a aVar = new a(b10);
                aVar.f92002a = next.b();
                aVar.f92003b = jB;
                aVar.f92004c = false;
                longSparseArray2.put(next.a(), aVar);
            }
            return;
        }
        while (it.hasNext()) {
            dv next2 = it.next();
            long jA = next2.a();
            a aVar2 = longSparseArray.get(jA);
            if (aVar2 == null) {
                aVar2 = new a(b10);
            } else {
                if (aVar2.f92002a != next2.b()) {
                }
                longSparseArray2.put(jA, aVar2);
            }
            aVar2.f92002a = next2.b();
            aVar2.f92003b = jB;
            aVar2.f92004c = true;
            longSparseArray2.put(jA, aVar2);
        }
    }
}