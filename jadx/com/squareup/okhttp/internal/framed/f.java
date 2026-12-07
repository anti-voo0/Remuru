package com.squareup.okhttp.internal.framed;

import okio.o;

/* JADX INFO: compiled from: Header.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final okio.o f94881d = okio.o.m(":status");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final okio.o f94882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final okio.o f94883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final okio.o f94884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final okio.o f94885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final okio.o f94886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final okio.o f94887j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okio.o f94888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final okio.o f94889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f94890c;

    static {
        o.a aVar = okio.o.f115904d;
        f94882e = aVar.l(":method");
        f94883f = aVar.l(":path");
        f94884g = aVar.l(":scheme");
        f94885h = aVar.l(":authority");
        f94886i = aVar.l(":host");
        f94887j = aVar.l(":version");
    }

    public f(String str, String str2) {
        this(okio.o.m(str), okio.o.f115904d.l(str2));
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f94888a.equals(fVar.f94888a) && this.f94889b.equals(fVar.f94889b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f94889b.hashCode() + ((this.f94888a.hashCode() + 527) * 31);
    }

    public String toString() {
        return String.format("%s: %s", this.f94888a.s0(), this.f94889b.s0());
    }

    public f(okio.o oVar, String str) {
        this(oVar, okio.o.m(str));
    }

    public f(okio.o oVar, okio.o oVar2) {
        this.f94888a = oVar;
        this.f94889b = oVar2;
        this.f94890c = oVar2.s() + oVar.s() + 32;
    }
}