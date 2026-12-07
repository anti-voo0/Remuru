package com.annimon.stream.operator;

import com.annimon.stream.iterator.f;
import com.annimon.stream.iterator.g;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: DoubleFilterIndexed.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.a f73284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.v f73285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f73288e;

    public e(f.a aVar, com.annimon.stream.function.v vVar) {
        this.f73284a = aVar;
        this.f73285b = vVar;
    }

    private void c() {
        while (this.f73284a.hasNext()) {
            int iC = this.f73284a.c();
            double dDoubleValue = this.f73284a.next().doubleValue();
            this.f73288e = dDoubleValue;
            if (this.f73285b.a(iC, dDoubleValue)) {
                this.f73286c = true;
                return;
            }
        }
        this.f73286c = false;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        if (!this.f73287d) {
            this.f73286c = hasNext();
        }
        if (!this.f73286c) {
            throw new NoSuchElementException();
        }
        this.f73287d = false;
        return this.f73288e;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f73287d) {
            c();
            this.f73287d = true;
        }
        return this.f73286c;
    }
}