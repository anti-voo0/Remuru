package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: IntFilter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a0 extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.b f73238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.j0 f73239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f73242e;

    public a0(g.b bVar, com.annimon.stream.function.j0 j0Var) {
        this.f73238a = bVar;
        this.f73239b = j0Var;
    }

    private void c() {
        while (this.f73238a.hasNext()) {
            int iB = this.f73238a.b();
            this.f73242e = iB;
            if (this.f73239b.a(iB)) {
                this.f73240c = true;
                return;
            }
        }
        this.f73240c = false;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        if (!this.f73241d) {
            this.f73240c = hasNext();
        }
        if (!this.f73240c) {
            throw new NoSuchElementException();
        }
        this.f73241d = false;
        return this.f73242e;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f73241d) {
            c();
            this.f73241d = true;
        }
        return this.f73240c;
    }
}