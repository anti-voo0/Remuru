package com.loc;

import java.lang.Thread;

/* JADX INFO: compiled from: BasicLogHandler.java */
/* JADX INFO: loaded from: classes5.dex */
public class at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static at f91588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Thread.UncaughtExceptionHandler f91589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f91590c = true;

    protected void a() {
    }

    protected void a(x xVar, String str, String str2) {
    }

    protected void a(x xVar, boolean z10) {
    }

    protected void a(Throwable th, int i10, String str, String str2) {
    }

    public static void a(Throwable th, String str, String str2) {
        at atVar = f91588a;
        if (atVar != null) {
            atVar.a(th, 1, str, str2);
        }
    }
}