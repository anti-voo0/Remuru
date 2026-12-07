package io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: AtomicThrowable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends AtomicReference<Throwable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f103349a = 3949248817947090603L;

    public boolean a(Throwable th) {
        return k.a(this, th);
    }

    public boolean b() {
        return get() == k.f103352a;
    }

    public Throwable c() {
        return k.c(this);
    }
}