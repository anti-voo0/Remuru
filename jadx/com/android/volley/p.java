package com.android.volley;

/* JADX INFO: compiled from: RequestTask.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class p<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final n<T> f72605a;

    public p(n<T> nVar) {
        this.f72605a = nVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public int a(p<?> pVar) {
        return this.f72605a.compareTo((n) pVar.f72605a);
    }
}