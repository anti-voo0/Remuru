package com.google.firebase.crashlytics.internal.common;

import java.io.File;

/* JADX INFO: compiled from: CrashlyticsReportWithSessionId.java */
/* JADX INFO: loaded from: classes5.dex */
@r5.c
public abstract class x {
    @androidx.annotation.o0
    public static x a(com.google.firebase.crashlytics.internal.model.g0 g0Var, String str, File file) {
        return new c(g0Var, str, file);
    }

    public abstract com.google.firebase.crashlytics.internal.model.g0 b();

    public abstract File c();

    public abstract String d();
}