package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;

/* JADX INFO: compiled from: EventStoreModule_PackageNameFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.f({"javax.inject.Named"})
@com.google.android.datatransport.runtime.dagger.internal.g("javax.inject.Singleton")
@com.google.android.datatransport.runtime.dagger.internal.a
public final class h implements com.google.android.datatransport.runtime.dagger.internal.c<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wb.c<Context> f77690a;

    public h(wb.c<Context> cVar) {
        this.f77690a = cVar;
    }

    public static h a(wb.c<Context> cVar) {
        return new h(cVar);
    }

    public static String c(Context context) {
        String packageName = context.getPackageName();
        com.google.android.datatransport.runtime.dagger.internal.e.f(packageName);
        return packageName;
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.f77690a.get());
    }
}