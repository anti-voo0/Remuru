package com.google.android.datatransport.runtime;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ExecutionModule_ExecutorFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@com.google.android.datatransport.runtime.dagger.internal.a
@com.google.android.datatransport.runtime.dagger.internal.f
@com.google.android.datatransport.runtime.dagger.internal.g("javax.inject.Singleton")
public final class m implements com.google.android.datatransport.runtime.dagger.internal.c<Executor> {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ExecutionModule_ExecutorFactory.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final m f77549a = new m();

        private a() {
        }
    }

    public static m a() {
        return a.f77549a;
    }

    public static Executor b() {
        return l.a();
    }

    public Executor c() {
        return l.a();
    }

    @Override // wb.c, sb.c
    public Object get() {
        return l.a();
    }
}