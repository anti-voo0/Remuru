package com.annimon.stream.operator;

import com.annimon.stream.iterator.f;
import com.annimon.stream.iterator.g;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: IntFilterIndexed.java */
/* JADX INFO: loaded from: classes3.dex */
public class b0 extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.b f73251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.a0 f73252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f73253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f73255e;

    public b0(f.b bVar, com.annimon.stream.function.a0 a0Var) {
        this.f73251a = bVar;
        this.f73252b = a0Var;
    }

    private void c() {
        while (this.f73251a.hasNext()) {
            int iC = this.f73251a.c();
            int iIntValue = this.f73251a.next().intValue();
            this.f73255e = iIntValue;
            if (this.f73252b.a(iC, iIntValue)) {
                this.f73253c = true;
                return;
            }
        }
        this.f73253c = false;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        if (!this.f73254d) {
            this.f73253c = hasNext();
        }
        if (!this.f73253c) {
            throw new NoSuchElementException();
        }
        this.f73254d = false;
        return this.f73255e;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (!this.f73254d) {
            c();
            this.f73254d = true;
        }
        return this.f73253c;
    }
}