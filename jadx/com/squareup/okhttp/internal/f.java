package com.squareup.okhttp.internal;

/* JADX INFO: compiled from: NamedRunnable.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f94786a;

    public f(String str, Object... objArr) {
        this.f94786a = String.format(str, objArr);
    }

    protected abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f94786a);
        try {
            a();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}