package com.google.android.datatransport.runtime.scheduling;

/* JADX INFO: compiled from: SchedulingConfigModule_ConfigFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.f({"com.google.android.datatransport.runtime.time.WallTime"})
@com.google.android.datatransport.runtime.dagger.internal.g
@com.google.android.datatransport.runtime.dagger.internal.a
public final class g implements com.google.android.datatransport.runtime.dagger.internal.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.time.a> f77572a;

    public g(wb.c<com.google.android.datatransport.runtime.time.a> cVar) {
        this.f77572a = cVar;
    }

    public static com.google.android.datatransport.runtime.scheduling.jobscheduling.g a(com.google.android.datatransport.runtime.time.a aVar) {
        return com.google.android.datatransport.runtime.scheduling.jobscheduling.g.f(aVar);
    }

    public static g b(wb.c<com.google.android.datatransport.runtime.time.a> cVar) {
        return new g(cVar);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.google.android.datatransport.runtime.scheduling.jobscheduling.g get() {
        return com.google.android.datatransport.runtime.scheduling.jobscheduling.g.f(this.f77572a.get());
    }
}