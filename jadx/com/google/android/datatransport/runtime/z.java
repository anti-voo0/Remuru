package com.google.android.datatransport.runtime;

/* JADX INFO: compiled from: TransportRuntime_Factory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.f({"com.google.android.datatransport.runtime.time.WallTime", "com.google.android.datatransport.runtime.time.Monotonic"})
@com.google.android.datatransport.runtime.dagger.internal.g("javax.inject.Singleton")
@com.google.android.datatransport.runtime.dagger.internal.a
public final class z implements com.google.android.datatransport.runtime.dagger.internal.c<x> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.time.a> f77785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.time.a> f77786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.scheduling.e> f77787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.s> f77788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.w> f77789e;

    public z(wb.c<com.google.android.datatransport.runtime.time.a> cVar, wb.c<com.google.android.datatransport.runtime.time.a> cVar2, wb.c<com.google.android.datatransport.runtime.scheduling.e> cVar3, wb.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.s> cVar4, wb.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.w> cVar5) {
        this.f77785a = cVar;
        this.f77786b = cVar2;
        this.f77787c = cVar3;
        this.f77788d = cVar4;
        this.f77789e = cVar5;
    }

    public static z a(wb.c<com.google.android.datatransport.runtime.time.a> cVar, wb.c<com.google.android.datatransport.runtime.time.a> cVar2, wb.c<com.google.android.datatransport.runtime.scheduling.e> cVar3, wb.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.s> cVar4, wb.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.w> cVar5) {
        return new z(cVar, cVar2, cVar3, cVar4, cVar5);
    }

    public static x c(com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2, com.google.android.datatransport.runtime.scheduling.e eVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.s sVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.w wVar) {
        return new x(aVar, aVar2, eVar, sVar, wVar);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return new x(this.f77785a.get(), this.f77786b.get(), this.f77787c.get(), this.f77788d.get(), this.f77789e.get());
    }
}