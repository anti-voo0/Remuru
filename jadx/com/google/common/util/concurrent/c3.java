package com.google.common.util.concurrent;

import java.lang.Thread;
import java.util.Locale;
import java.util.logging.Level;

/* JADX INFO: compiled from: UncaughtExceptionHandlers.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public final class c3 {

    /* JADX INFO: compiled from: UncaughtExceptionHandlers.java */
    @com.google.common.annotations.e
    static final class a implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final s1 f84824b = new s1(a.class);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runtime f84825a;

        a(Runtime runtime) {
            this.f84825a = runtime;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread t10, Throwable e10) {
            try {
                f84824b.a().log(Level.SEVERE, String.format(Locale.ROOT, "Caught an exception in %s.  Shutting down.", t10), e10);
            } catch (Throwable th) {
                try {
                    System.err.println(e10.getMessage());
                    System.err.println(th.getMessage());
                } finally {
                    this.f84825a.exit(1);
                }
            }
        }
    }

    private c3() {
    }

    public static Thread.UncaughtExceptionHandler a() {
        return new a(Runtime.getRuntime());
    }
}