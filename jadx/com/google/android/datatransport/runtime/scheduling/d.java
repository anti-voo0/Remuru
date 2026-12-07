package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.y;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DefaultScheduler_Factory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.f
@com.google.android.datatransport.runtime.dagger.internal.g
@com.google.android.datatransport.runtime.dagger.internal.a
public final class d implements com.google.android.datatransport.runtime.dagger.internal.c<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wb.c<Executor> f77567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.backends.e> f77568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final wb.c<y> f77569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.scheduling.persistence.d> f77570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final wb.c<i5.a> f77571e;

    public d(wb.c<Executor> cVar, wb.c<com.google.android.datatransport.runtime.backends.e> cVar2, wb.c<y> cVar3, wb.c<com.google.android.datatransport.runtime.scheduling.persistence.d> cVar4, wb.c<i5.a> cVar5) {
        this.f77567a = cVar;
        this.f77568b = cVar2;
        this.f77569c = cVar3;
        this.f77570d = cVar4;
        this.f77571e = cVar5;
    }

    public static d a(wb.c<Executor> cVar, wb.c<com.google.android.datatransport.runtime.backends.e> cVar2, wb.c<y> cVar3, wb.c<com.google.android.datatransport.runtime.scheduling.persistence.d> cVar4, wb.c<i5.a> cVar5) {
        return new d(cVar, cVar2, cVar3, cVar4, cVar5);
    }

    public static c c(Executor executor, com.google.android.datatransport.runtime.backends.e eVar, y yVar, com.google.android.datatransport.runtime.scheduling.persistence.d dVar, i5.a aVar) {
        return new c(executor, eVar, yVar, dVar, aVar);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return new c(this.f77567a.get(), this.f77568b.get(), this.f77569c.get(), this.f77570d.get(), this.f77571e.get());
    }
}