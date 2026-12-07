package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;

/* JADX INFO: compiled from: SchemaManager_Factory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.f({"javax.inject.Named"})
@com.google.android.datatransport.runtime.dagger.internal.g
@com.google.android.datatransport.runtime.dagger.internal.a
public final class x0 implements com.google.android.datatransport.runtime.dagger.internal.c<w0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wb.c<Context> f77766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wb.c<String> f77767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final wb.c<Integer> f77768c;

    public x0(wb.c<Context> cVar, wb.c<String> cVar2, wb.c<Integer> cVar3) {
        this.f77766a = cVar;
        this.f77767b = cVar2;
        this.f77768c = cVar3;
    }

    public static x0 a(wb.c<Context> cVar, wb.c<String> cVar2, wb.c<Integer> cVar3) {
        return new x0(cVar, cVar2, cVar3);
    }

    public static w0 c(Context context, String str, int i10) {
        return new w0(context, str, i10);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w0 get() {
        return new w0(this.f77766a.get(), this.f77767b.get(), this.f77768c.get().intValue());
    }
}