package com.bumptech.glide.manager;

import android.util.Log;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: RequestTracker.java */
/* JADX INFO: loaded from: classes3.dex */
public class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f75917d = "RequestTracker";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<com.bumptech.glide.request.d> f75918a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.bumptech.glide.request.d> f75919b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f75920c;

    @m1
    void a(com.bumptech.glide.request.d dVar) {
        this.f75918a.add(dVar);
    }

    public boolean b(@q0 com.bumptech.glide.request.d dVar) {
        boolean z10 = true;
        if (dVar == null) {
            return true;
        }
        boolean zRemove = this.f75918a.remove(dVar);
        if (!this.f75919b.remove(dVar) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            dVar.clear();
        }
        return z10;
    }

    public void c() {
        ArrayList arrayList = (ArrayList) com.bumptech.glide.util.m.k(this.f75918a);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            b((com.bumptech.glide.request.d) obj);
        }
        this.f75919b.clear();
    }

    public boolean d() {
        return this.f75920c;
    }

    public void e() {
        this.f75920c = true;
        ArrayList arrayList = (ArrayList) com.bumptech.glide.util.m.k(this.f75918a);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            com.bumptech.glide.request.d dVar = (com.bumptech.glide.request.d) obj;
            if (dVar.isRunning() || dVar.b()) {
                dVar.clear();
                this.f75919b.add(dVar);
            }
        }
    }

    public void f() {
        this.f75920c = true;
        ArrayList arrayList = (ArrayList) com.bumptech.glide.util.m.k(this.f75918a);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            com.bumptech.glide.request.d dVar = (com.bumptech.glide.request.d) obj;
            if (dVar.isRunning()) {
                dVar.pause();
                this.f75919b.add(dVar);
            }
        }
    }

    public void g() {
        ArrayList arrayList = (ArrayList) com.bumptech.glide.util.m.k(this.f75918a);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            com.bumptech.glide.request.d dVar = (com.bumptech.glide.request.d) obj;
            if (!dVar.b() && !dVar.f()) {
                dVar.clear();
                if (this.f75920c) {
                    this.f75919b.add(dVar);
                } else {
                    dVar.i();
                }
            }
        }
    }

    public void h() {
        int i10 = 0;
        this.f75920c = false;
        ArrayList arrayList = (ArrayList) com.bumptech.glide.util.m.k(this.f75918a);
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            com.bumptech.glide.request.d dVar = (com.bumptech.glide.request.d) obj;
            if (!dVar.b() && !dVar.isRunning()) {
                dVar.i();
            }
        }
        this.f75919b.clear();
    }

    public void i(@o0 com.bumptech.glide.request.d dVar) {
        this.f75918a.add(dVar);
        if (!this.f75920c) {
            dVar.i();
            return;
        }
        dVar.clear();
        Log.isLoggable("RequestTracker", 2);
        this.f75919b.add(dVar);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{numRequests=");
        sb2.append(this.f75918a.size());
        sb2.append(", isPaused=");
        return androidx.appcompat.app.h.a(sb2, this.f75920c, "}");
    }
}