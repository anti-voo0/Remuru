package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: compiled from: MetadataBackendRegistry_Factory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.f
@com.google.android.datatransport.runtime.dagger.internal.g("javax.inject.Singleton")
@com.google.android.datatransport.runtime.dagger.internal.a
public final class m implements com.google.android.datatransport.runtime.dagger.internal.c<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wb.c<Context> f77452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wb.c<j> f77453b;

    public m(wb.c<Context> cVar, wb.c<j> cVar2) {
        this.f77452a = cVar;
        this.f77453b = cVar2;
    }

    public static m a(wb.c<Context> cVar, wb.c<j> cVar2) {
        return new m(cVar, cVar2);
    }

    public static l c(Context context, Object obj) {
        return new l(context, (j) obj);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return c(this.f77452a.get(), this.f77453b.get());
    }
}