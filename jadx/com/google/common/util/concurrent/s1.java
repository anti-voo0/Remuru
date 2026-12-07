package com.google.common.util.concurrent;

import java.util.logging.Logger;

/* JADX INFO: compiled from: LazyLogger.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f85131a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f85132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Logger f85133c;

    s1(Class<?> ownerOfLogger) {
        this.f85132b = ownerOfLogger.getName();
    }

    Logger a() {
        Logger logger = this.f85133c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f85131a) {
            try {
                Logger logger2 = this.f85133c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f85132b);
                this.f85133c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}