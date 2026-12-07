package com.google.android.datatransport.runtime.scheduling.persistence;

/* JADX INFO: compiled from: EventStoreModule_DbNameFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.a
@com.google.android.datatransport.runtime.dagger.internal.f({"javax.inject.Named"})
@com.google.android.datatransport.runtime.dagger.internal.g
public final class g implements com.google.android.datatransport.runtime.dagger.internal.c<String> {

    /* JADX INFO: compiled from: EventStoreModule_DbNameFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final g f77689a = new g();

        private a() {
        }
    }

    public static g a() {
        return a.f77689a;
    }

    public static String b() {
        return "com.google.android.datatransport.events";
    }

    public String c() {
        return "com.google.android.datatransport.events";
    }

    @Override // wb.c, sb.c
    public /* bridge */ /* synthetic */ Object get() {
        return "com.google.android.datatransport.events";
    }
}