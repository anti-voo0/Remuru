package com.google.common.collect;

import com.google.common.base.b0;
import com.google.common.collect.z7;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: MapMaker.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.d
@com.google.common.annotations.b(emulated = true)
public final class y7 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f83593g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f83594h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f83595i = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f83596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f83597b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f83598c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.a
    z7.p f83599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @tb.a
    z7.p f83600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @tb.a
    com.google.common.base.m<Object> f83601f;

    /* JADX INFO: compiled from: MapMaker.java */
    enum a {
        VALUE;

        private static /* synthetic */ a[] a() {
            return new a[]{VALUE};
        }
    }

    @y5.a
    public y7 a(int concurrencyLevel) {
        int i10 = this.f83598c;
        com.google.common.base.j0.n0(i10 == -1, "concurrency level was already set to %s", i10);
        com.google.common.base.j0.d(concurrencyLevel > 0);
        this.f83598c = concurrencyLevel;
        return this;
    }

    int b() {
        int i10 = this.f83598c;
        if (i10 == -1) {
            return 4;
        }
        return i10;
    }

    int c() {
        int i10 = this.f83597b;
        if (i10 == -1) {
            return 16;
        }
        return i10;
    }

    com.google.common.base.m<Object> d() {
        return (com.google.common.base.m) com.google.common.base.b0.a(this.f83601f, e().b());
    }

    z7.p e() {
        return (z7.p) com.google.common.base.b0.a(this.f83599d, z7.p.STRONG);
    }

    z7.p f() {
        return (z7.p) com.google.common.base.b0.a(this.f83600e, z7.p.STRONG);
    }

    @y5.a
    public y7 g(int initialCapacity) {
        int i10 = this.f83597b;
        com.google.common.base.j0.n0(i10 == -1, "initial capacity was already set to %s", i10);
        com.google.common.base.j0.d(initialCapacity >= 0);
        this.f83597b = initialCapacity;
        return this;
    }

    @com.google.common.annotations.c
    @y5.a
    y7 h(com.google.common.base.m<Object> equivalence) {
        com.google.common.base.m<Object> mVar = this.f83601f;
        com.google.common.base.j0.x0(mVar == null, "key equivalence was already set to %s", mVar);
        equivalence.getClass();
        this.f83601f = equivalence;
        this.f83596a = true;
        return this;
    }

    public <K, V> ConcurrentMap<K, V> i() {
        return !this.f83596a ? new ConcurrentHashMap(c(), 0.75f, b()) : z7.b(this);
    }

    y7 j(z7.p strength) {
        z7.p pVar = this.f83599d;
        com.google.common.base.j0.x0(pVar == null, "Key strength was already set to %s", pVar);
        strength.getClass();
        this.f83599d = strength;
        if (strength != z7.p.STRONG) {
            this.f83596a = true;
        }
        return this;
    }

    y7 k(z7.p strength) {
        z7.p pVar = this.f83600e;
        com.google.common.base.j0.x0(pVar == null, "Value strength was already set to %s", pVar);
        strength.getClass();
        this.f83600e = strength;
        if (strength != z7.p.STRONG) {
            this.f83596a = true;
        }
        return this;
    }

    @com.google.common.annotations.c
    @y5.a
    public y7 l() {
        j(z7.p.WEAK);
        return this;
    }

    @com.google.common.annotations.c
    @y5.a
    public y7 m() {
        k(z7.p.WEAK);
        return this;
    }

    public String toString() {
        b0.b bVarC = com.google.common.base.b0.c(this);
        int i10 = this.f83597b;
        if (i10 != -1) {
            bVarC.d("initialCapacity", i10);
        }
        int i11 = this.f83598c;
        if (i11 != -1) {
            bVarC.d("concurrencyLevel", i11);
        }
        z7.p pVar = this.f83599d;
        if (pVar != null) {
            bVarC.f("keyStrength", com.google.common.base.c.g(pVar.toString()));
        }
        z7.p pVar2 = this.f83600e;
        if (pVar2 != null) {
            bVarC.f("valueStrength", com.google.common.base.c.g(pVar2.toString()));
        }
        if (this.f83601f != null) {
            bVarC.s("keyEquivalence");
        }
        return bVarC.toString();
    }
}