package com.google.firebase.components;

import androidx.annotation.m1;

/* JADX INFO: compiled from: Lazy.java */
/* JADX INFO: loaded from: classes5.dex */
public class t<T> implements r6.b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f88280c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f88281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile r6.b<T> f88282b;

    t(T t10) {
        this.f88281a = f88280c;
        this.f88281a = t10;
    }

    @m1
    boolean a() {
        return this.f88281a != f88280c;
    }

    @Override // r6.b
    public T get() {
        T t10;
        T t11 = (T) this.f88281a;
        Object obj = f88280c;
        if (t11 != obj) {
            return t11;
        }
        synchronized (this) {
            try {
                t10 = (T) this.f88281a;
                if (t10 == obj) {
                    t10 = this.f88282b.get();
                    this.f88281a = t10;
                    this.f88282b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t10;
    }

    public t(r6.b<T> bVar) {
        this.f88281a = f88280c;
        this.f88282b = bVar;
    }
}