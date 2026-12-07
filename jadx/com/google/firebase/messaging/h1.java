package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TopicsStore.java */
/* JADX INFO: loaded from: classes5.dex */
final class h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.m1
    static final String f89884d = "com.google.android.gms.appid";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.m1
    static final String f89885e = "topic_operation_queue";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f89886f = ",";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.b0("TopicsStore.class")
    private static WeakReference<h1> f89887g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f89888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d1 f89889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f89890c;

    private h1(SharedPreferences sharedPreferences, Executor executor) {
        this.f89890c = executor;
        this.f89888a = sharedPreferences;
    }

    @androidx.annotation.m1
    static synchronized void b() {
        WeakReference<h1> weakReference = f89887g;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    @androidx.annotation.n1
    public static synchronized h1 d(Context context, Executor executor) {
        h1 h1Var;
        try {
            WeakReference<h1> weakReference = f89887g;
            h1Var = weakReference != null ? weakReference.get() : null;
            if (h1Var == null) {
                h1Var = new h1(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                h1Var.g();
                f89887g = new WeakReference<>(h1Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return h1Var;
    }

    @androidx.annotation.n1
    private synchronized void g() {
        this.f89889b = d1.j(this.f89888a, "topic_operation_queue", ",", this.f89890c);
    }

    synchronized boolean a(g1 g1Var) {
        return this.f89889b.b(g1Var.e());
    }

    synchronized void c() {
        this.f89889b.g();
    }

    @androidx.annotation.q0
    synchronized g1 e() {
        return g1.a(this.f89889b.l());
    }

    @androidx.annotation.o0
    synchronized List<g1> f() {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) this.f89889b.t();
        arrayList = new ArrayList(arrayList2.size());
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            arrayList.add(g1.a((String) obj));
        }
        return arrayList;
    }

    @androidx.annotation.q0
    synchronized g1 h() {
        try {
        } catch (NoSuchElementException unused) {
            return null;
        }
        return g1.a(this.f89889b.m());
    }

    synchronized boolean i(g1 g1Var) {
        return this.f89889b.n(g1Var.e());
    }
}