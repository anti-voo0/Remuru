package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: DoubleFilter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f73273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.l f73274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f73277e;

    public d(g.a aVar, com.annimon.stream.function.l lVar) {
        this.f73273a = aVar;
        this.f73274b = lVar;
    }

    private void c() {
        while (this.f73273a.hasNext()) {
            double dB = this.f73273a.b();
            this.f73277e = dB;
            if (this.f73274b.a(dB)) {
                this.f73275c = true;
                return;
            }
        }
        this.f73275c = false;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        if (!this.f73276d) {
            this.f73275c = hasNext();
        }
        if (!this.f73275c) {
            throw new NoSuchElementException();
        }
        this.f73276d = false;
        return this.f73277e;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f73276d) {
            c();
            this.f73276d = true;
        }
        return this.f73275c;
    }
}