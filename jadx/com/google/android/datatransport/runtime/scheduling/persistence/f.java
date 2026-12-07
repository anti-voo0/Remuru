package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;

/* JADX INFO: compiled from: EventStoreModule.java */
/* JADX INFO: loaded from: classes3.dex */
@f5.e
public abstract class f {
    @f5.f
    @wb.b("SQLITE_DB_NAME")
    static String b() {
        return "com.google.android.datatransport.events";
    }

    @f5.f
    @wb.b("PACKAGE_NAME")
    @wb.f
    static String d(Context context) {
        return context.getPackageName();
    }

    @f5.f
    @wb.b("SCHEMA_VERSION")
    static int e() {
        return w0.f77753s;
    }

    @f5.f
    static e f() {
        return e.f77686f;
    }

    @f5.a
    abstract c a(n0 n0Var);

    @f5.a
    abstract d c(n0 n0Var);

    @f5.a
    abstract i5.a g(n0 n0Var);
}