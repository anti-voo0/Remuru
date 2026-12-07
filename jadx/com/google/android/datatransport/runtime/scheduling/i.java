package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.y;

/* JADX INFO: compiled from: SchedulingModule_WorkSchedulerFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.f({"com.google.android.datatransport.runtime.time.Monotonic"})
@com.google.android.datatransport.runtime.dagger.internal.g
@com.google.android.datatransport.runtime.dagger.internal.a
public final class i implements com.google.android.datatransport.runtime.dagger.internal.c<y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wb.c<Context> f77573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.scheduling.persistence.d> f77574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.g> f77575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.time.a> f77576d;

    public i(wb.c<Context> cVar, wb.c<com.google.android.datatransport.runtime.scheduling.persistence.d> cVar2, wb.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.g> cVar3, wb.c<com.google.android.datatransport.runtime.time.a> cVar4) {
        this.f77573a = cVar;
        this.f77574b = cVar2;
        this.f77575c = cVar3;
        this.f77576d = cVar4;
    }

    public static i a(wb.c<Context> cVar, wb.c<com.google.android.datatransport.runtime.scheduling.persistence.d> cVar2, wb.c<com.google.android.datatransport.runtime.scheduling.jobscheduling.g> cVar3, wb.c<com.google.android.datatransport.runtime.time.a> cVar4) {
        return new i(cVar, cVar2, cVar3, cVar4);
    }

    public static y c(Context context, com.google.android.datatransport.runtime.scheduling.persistence.d dVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.g gVar, com.google.android.datatransport.runtime.time.a aVar) {
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.e(context, dVar, gVar);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public y get() {
        Context context = this.f77573a.get();
        com.google.android.datatransport.runtime.scheduling.persistence.d dVar = this.f77574b.get();
        com.google.android.datatransport.runtime.scheduling.jobscheduling.g gVar = this.f77575c.get();
        this.f77576d.get();
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.e(context, dVar, gVar);
    }
}