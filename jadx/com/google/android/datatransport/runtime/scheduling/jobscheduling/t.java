package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Uploader_Factory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.f({"com.google.android.datatransport.runtime.time.WallTime", "com.google.android.datatransport.runtime.time.Monotonic"})
@com.google.android.datatransport.runtime.dagger.internal.g
@com.google.android.datatransport.runtime.dagger.internal.a
public final class t implements com.google.android.datatransport.runtime.dagger.internal.c<s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wb.c<Context> f77647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.backends.e> f77648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.scheduling.persistence.d> f77649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final wb.c<y> f77650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final wb.c<Executor> f77651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final wb.c<i5.a> f77652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.time.a> f77653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.time.a> f77654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.scheduling.persistence.c> f77655i;

    public t(wb.c<Context> cVar, wb.c<com.google.android.datatransport.runtime.backends.e> cVar2, wb.c<com.google.android.datatransport.runtime.scheduling.persistence.d> cVar3, wb.c<y> cVar4, wb.c<Executor> cVar5, wb.c<i5.a> cVar6, wb.c<com.google.android.datatransport.runtime.time.a> cVar7, wb.c<com.google.android.datatransport.runtime.time.a> cVar8, wb.c<com.google.android.datatransport.runtime.scheduling.persistence.c> cVar9) {
        this.f77647a = cVar;
        this.f77648b = cVar2;
        this.f77649c = cVar3;
        this.f77650d = cVar4;
        this.f77651e = cVar5;
        this.f77652f = cVar6;
        this.f77653g = cVar7;
        this.f77654h = cVar8;
        this.f77655i = cVar9;
    }

    public static t a(wb.c<Context> cVar, wb.c<com.google.android.datatransport.runtime.backends.e> cVar2, wb.c<com.google.android.datatransport.runtime.scheduling.persistence.d> cVar3, wb.c<y> cVar4, wb.c<Executor> cVar5, wb.c<i5.a> cVar6, wb.c<com.google.android.datatransport.runtime.time.a> cVar7, wb.c<com.google.android.datatransport.runtime.time.a> cVar8, wb.c<com.google.android.datatransport.runtime.scheduling.persistence.c> cVar9) {
        return new t(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9);
    }

    public static s c(Context context, com.google.android.datatransport.runtime.backends.e eVar, com.google.android.datatransport.runtime.scheduling.persistence.d dVar, y yVar, Executor executor, i5.a aVar, com.google.android.datatransport.runtime.time.a aVar2, com.google.android.datatransport.runtime.time.a aVar3, com.google.android.datatransport.runtime.scheduling.persistence.c cVar) {
        return new s(context, eVar, dVar, yVar, executor, aVar, aVar2, aVar3, cVar);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return new s(this.f77647a.get(), this.f77648b.get(), this.f77649c.get(), this.f77650d.get(), this.f77651e.get(), this.f77652f.get(), this.f77653g.get(), this.f77654h.get(), this.f77655i.get());
    }
}