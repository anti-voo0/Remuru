package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: compiled from: CreationContextFactory_Factory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.f({"com.google.android.datatransport.runtime.time.WallTime", "com.google.android.datatransport.runtime.time.Monotonic"})
@com.google.android.datatransport.runtime.dagger.internal.g
@com.google.android.datatransport.runtime.dagger.internal.a
public final class k implements com.google.android.datatransport.runtime.dagger.internal.c<j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wb.c<Context> f77442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.time.a> f77443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final wb.c<com.google.android.datatransport.runtime.time.a> f77444c;

    public k(wb.c<Context> cVar, wb.c<com.google.android.datatransport.runtime.time.a> cVar2, wb.c<com.google.android.datatransport.runtime.time.a> cVar3) {
        this.f77442a = cVar;
        this.f77443b = cVar2;
        this.f77444c = cVar3;
    }

    public static k a(wb.c<Context> cVar, wb.c<com.google.android.datatransport.runtime.time.a> cVar2, wb.c<com.google.android.datatransport.runtime.time.a> cVar3) {
        return new k(cVar, cVar2, cVar3);
    }

    public static j c(Context context, com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2) {
        return new j(context, aVar, aVar2);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return new j(this.f77442a.get(), this.f77443b.get(), this.f77444c.get());
    }
}