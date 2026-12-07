package com.google.android.datatransport.runtime.scheduling.persistence;

/* JADX INFO: compiled from: SQLiteEventStore_Factory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.f({"com.google.android.datatransport.runtime.time.WallTime", "com.google.android.datatransport.runtime.time.Monotonic", "javax.inject.Named"})
@com.google.android.datatransport.runtime.dagger.internal.g("javax.inject.Singleton")
@com.google.android.datatransport.runtime.dagger.internal.a
public final class o0 implements com.google.android.datatransport.runtime.dagger.internal.c<n0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.time.a> f77715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.time.a> f77716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final wb.c<e> f77717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final wb.c<w0> f77718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final wb.c<String> f77719e;

    public o0(wb.c<com.google.android.datatransport.runtime.time.a> cVar, wb.c<com.google.android.datatransport.runtime.time.a> cVar2, wb.c<e> cVar3, wb.c<w0> cVar4, wb.c<String> cVar5) {
        this.f77715a = cVar;
        this.f77716b = cVar2;
        this.f77717c = cVar3;
        this.f77718d = cVar4;
        this.f77719e = cVar5;
    }

    public static o0 a(wb.c<com.google.android.datatransport.runtime.time.a> cVar, wb.c<com.google.android.datatransport.runtime.time.a> cVar2, wb.c<e> cVar3, wb.c<w0> cVar4, wb.c<String> cVar5) {
        return new o0(cVar, cVar2, cVar3, cVar4, cVar5);
    }

    public static n0 c(com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2, Object obj, Object obj2, wb.c<String> cVar) {
        return new n0(aVar, aVar2, (e) obj, (w0) obj2, cVar);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n0 get() {
        return c(this.f77715a.get(), this.f77716b.get(), this.f77717c.get(), this.f77718d.get(), this.f77719e);
    }
}