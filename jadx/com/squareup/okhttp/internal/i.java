package com.squareup.okhttp.internal;

import com.squareup.okhttp.c0;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: RouteDatabase.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<c0> f95156a = new LinkedHashSet();

    public synchronized void a(c0 c0Var) {
        this.f95156a.remove(c0Var);
    }

    public synchronized void b(c0 c0Var) {
        this.f95156a.add(c0Var);
    }

    public synchronized int c() {
        return this.f95156a.size();
    }

    public synchronized boolean d(c0 c0Var) {
        return this.f95156a.contains(c0Var);
    }
}