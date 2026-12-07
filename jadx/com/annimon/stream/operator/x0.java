package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: LongFilter.java */
/* JADX INFO: loaded from: classes3.dex */
public class x0 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f73471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.r0 f73472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f73475e;

    public x0(g.c cVar, com.annimon.stream.function.r0 r0Var) {
        this.f73471a = cVar;
        this.f73472b = r0Var;
    }

    private void c() {
        while (this.f73471a.hasNext()) {
            long jB = this.f73471a.b();
            this.f73475e = jB;
            if (this.f73472b.a(jB)) {
                this.f73473c = true;
                return;
            }
        }
        this.f73473c = false;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        if (!this.f73474d) {
            this.f73473c = hasNext();
        }
        if (!this.f73473c) {
            throw new NoSuchElementException();
        }
        this.f73474d = false;
        return this.f73475e;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f73474d) {
            c();
            this.f73474d = true;
        }
        return this.f73473c;
    }
}