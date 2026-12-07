package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.scheduling.persistence.a;
import r5.c;

/* JADX INFO: compiled from: EventStoreConfig.java */
/* JADX INFO: loaded from: classes3.dex */
@r5.c
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f77681a = 10485760;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f77682b = 200;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f77683c = 10000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f77684d = 604800000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f77685e = 81920;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final e f77686f;

    /* JADX INFO: compiled from: EventStoreConfig.java */
    @c.a
    static abstract class a {
        a() {
        }

        abstract e a();

        abstract a b(int i10);

        abstract a c(long j10);

        abstract a d(int i10);

        abstract a e(int i10);

        abstract a f(long j10);
    }

    static {
        a.b bVar = new a.b();
        bVar.f(f77681a);
        bVar.d(200);
        bVar.b(10000);
        bVar.c(f77684d);
        bVar.e(f77685e);
        f77686f = bVar.a();
    }

    e() {
    }

    static a a() {
        return new a.b();
    }

    abstract int b();

    abstract long c();

    abstract int d();

    abstract int e();

    abstract long f();

    a g() {
        a.b bVar = new a.b();
        bVar.f(f());
        bVar.d(d());
        bVar.b(b());
        bVar.c(c());
        bVar.e(e());
        return bVar;
    }
}