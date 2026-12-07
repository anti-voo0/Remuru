package com.google.firebase.crashlytics.internal.common;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CrashlyticsUncaughtExceptionHandler.java */
/* JADX INFO: loaded from: classes5.dex */
class y implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f88643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.settings.j f88644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f88645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.a f88646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f88647e = new AtomicBoolean(false);

    /* JADX INFO: compiled from: CrashlyticsUncaughtExceptionHandler.java */
    interface a {
        void a(com.google.firebase.crashlytics.internal.settings.j jVar, Thread thread, Throwable th);
    }

    public y(a aVar, com.google.firebase.crashlytics.internal.settings.j jVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, com.google.firebase.crashlytics.internal.a aVar2) {
        this.f88643a = aVar;
        this.f88644b = jVar;
        this.f88645c = uncaughtExceptionHandler;
        this.f88646d = aVar2;
    }

    private boolean b(Thread thread, Throwable th) {
        if (thread == null) {
            com.google.firebase.crashlytics.internal.g.f().d("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            com.google.firebase.crashlytics.internal.g.f().d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.f88646d.c()) {
            return true;
        }
        com.google.firebase.crashlytics.internal.g.f().b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    boolean a() {
        return this.f88647e.get();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f88647e.set(true);
        try {
            try {
                if (b(thread, th)) {
                    this.f88643a.a(this.f88644b, thread, th);
                } else {
                    com.google.firebase.crashlytics.internal.g.f().b("Uncaught exception will not be recorded by Crashlytics.");
                }
                com.google.firebase.crashlytics.internal.g.f().b("Completed exception processing. Invoking default exception handler.");
                this.f88645c.uncaughtException(thread, th);
                this.f88647e.set(false);
            } catch (Exception e10) {
                com.google.firebase.crashlytics.internal.g.f().e("An error occurred in the uncaught exception handler", e10);
                com.google.firebase.crashlytics.internal.g.f().b("Completed exception processing. Invoking default exception handler.");
                this.f88645c.uncaughtException(thread, th);
                this.f88647e.set(false);
            }
        } catch (Throwable th2) {
            com.google.firebase.crashlytics.internal.g.f().b("Completed exception processing. Invoking default exception handler.");
            this.f88645c.uncaughtException(thread, th);
            this.f88647e.set(false);
            throw th2;
        }
    }
}