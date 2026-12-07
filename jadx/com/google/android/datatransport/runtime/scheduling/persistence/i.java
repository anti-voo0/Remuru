package com.google.android.datatransport.runtime.scheduling.persistence;

/* JADX INFO: compiled from: EventStoreModule_SchemaVersionFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.a
@com.google.android.datatransport.runtime.dagger.internal.f({"javax.inject.Named"})
@com.google.android.datatransport.runtime.dagger.internal.g
public final class i implements com.google.android.datatransport.runtime.dagger.internal.c<Integer> {

    /* JADX INFO: compiled from: EventStoreModule_SchemaVersionFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final i f77691a = new i();

        private a() {
        }
    }

    public static i a() {
        return a.f77691a;
    }

    public static int c() {
        return w0.f77753s;
    }

    public Integer b() {
        return Integer.valueOf(w0.f77753s);
    }

    @Override // wb.c, sb.c
    public Object get() {
        return Integer.valueOf(w0.f77753s);
    }
}