package com.bumptech.glide.util;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: LruCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class h<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<T, Y> f76136a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f76137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f76138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f76139d;

    public h(long j10) {
        this.f76137b = j10;
        this.f76138c = j10;
    }

    private void j() {
        q(this.f76138c);
    }

    public synchronized long a() {
        return this.f76138c;
    }

    public void c() {
        q(0L);
    }

    public synchronized void d(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Multiplier must be >= 0");
        }
        this.f76138c = Math.round(this.f76137b * f10);
        j();
    }

    public synchronized long e() {
        return this.f76139d;
    }

    public synchronized boolean i(@o0 T t10) {
        return this.f76136a.containsKey(t10);
    }

    @q0
    public synchronized Y k(@o0 T t10) {
        return this.f76136a.get(t10);
    }

    protected synchronized int l() {
        return this.f76136a.size();
    }

    protected int m(@q0 Y y10) {
        return 1;
    }

    protected void n(@o0 T t10, @q0 Y y10) {
    }

    @q0
    public synchronized Y o(@o0 T t10, @q0 Y y10) {
        long jM = m(y10);
        if (jM >= this.f76138c) {
            n(t10, y10);
            return null;
        }
        if (y10 != null) {
            this.f76139d += jM;
        }
        Y yPut = this.f76136a.put(t10, y10);
        if (yPut != null) {
            this.f76139d -= (long) m(yPut);
            if (!yPut.equals(y10)) {
                n(t10, yPut);
            }
        }
        j();
        return yPut;
    }

    @q0
    public synchronized Y p(@o0 T t10) {
        Y yRemove;
        yRemove = this.f76136a.remove(t10);
        if (yRemove != null) {
            this.f76139d -= (long) m(yRemove);
        }
        return yRemove;
    }

    protected synchronized void q(long j10) {
        while (this.f76139d > j10) {
            Iterator<Map.Entry<T, Y>> it = this.f76136a.entrySet().iterator();
            Map.Entry<T, Y> next = it.next();
            Y value = next.getValue();
            this.f76139d -= (long) m(value);
            T key = next.getKey();
            it.remove();
            n(key, value);
        }
    }
}