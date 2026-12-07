package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: WorkInitializer_Factory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.f
@com.google.android.datatransport.runtime.dagger.internal.g
@com.google.android.datatransport.runtime.dagger.internal.a
public final class x implements com.google.android.datatransport.runtime.dagger.internal.c<w> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wb.c<Executor> f77662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.scheduling.persistence.d> f77663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final wb.c<y> f77664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final wb.c<i5.a> f77665d;

    public x(wb.c<Executor> cVar, wb.c<com.google.android.datatransport.runtime.scheduling.persistence.d> cVar2, wb.c<y> cVar3, wb.c<i5.a> cVar4) {
        this.f77662a = cVar;
        this.f77663b = cVar2;
        this.f77664c = cVar3;
        this.f77665d = cVar4;
    }

    public static x a(wb.c<Executor> cVar, wb.c<com.google.android.datatransport.runtime.scheduling.persistence.d> cVar2, wb.c<y> cVar3, wb.c<i5.a> cVar4) {
        return new x(cVar, cVar2, cVar3, cVar4);
    }

    public static w c(Executor executor, com.google.android.datatransport.runtime.scheduling.persistence.d dVar, y yVar, i5.a aVar) {
        return new w(executor, dVar, yVar, aVar);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w get() {
        return new w(this.f77662a.get(), this.f77663b.get(), this.f77664c.get(), this.f77665d.get());
    }
}