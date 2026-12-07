package com.annimon.stream.operator;

import com.annimon.stream.iterator.f;
import com.annimon.stream.iterator.g;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: LongFilterIndexed.java */
/* JADX INFO: loaded from: classes3.dex */
public class y0 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.c f73484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.d0 f73485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f73488e;

    public y0(f.c cVar, com.annimon.stream.function.d0 d0Var) {
        this.f73484a = cVar;
        this.f73485b = d0Var;
    }

    private void c() {
        while (this.f73484a.hasNext()) {
            int iC = this.f73484a.c();
            long jLongValue = this.f73484a.next().longValue();
            this.f73488e = jLongValue;
            if (this.f73485b.a(iC, jLongValue)) {
                this.f73486c = true;
                return;
            }
        }
        this.f73486c = false;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        if (!this.f73487d) {
            this.f73486c = hasNext();
        }
        if (!this.f73486c) {
            throw new NoSuchElementException();
        }
        this.f73487d = false;
        return this.f73488e;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f73487d) {
            c();
            this.f73487d = true;
        }
        return this.f73486c;
    }
}