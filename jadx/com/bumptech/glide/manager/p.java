package com.bumptech.glide.manager;

import androidx.annotation.o0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: TargetTracker.java */
/* JADX INFO: loaded from: classes3.dex */
public final class p implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<com.bumptech.glide.request.target.p<?>> f75929a = Collections.newSetFromMap(new WeakHashMap());

    public void a() {
        this.f75929a.clear();
    }

    @o0
    public List<com.bumptech.glide.request.target.p<?>> b() {
        return com.bumptech.glide.util.m.k(this.f75929a);
    }

    public void c(@o0 com.bumptech.glide.request.target.p<?> pVar) {
        this.f75929a.add(pVar);
    }

    public void d(@o0 com.bumptech.glide.request.target.p<?> pVar) {
        this.f75929a.remove(pVar);
    }

    @Override // com.bumptech.glide.manager.i
    public void onDestroy() {
        ArrayList arrayList = (ArrayList) com.bumptech.glide.util.m.k(this.f75929a);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((com.bumptech.glide.request.target.p) obj).onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.i
    public void onStart() {
        ArrayList arrayList = (ArrayList) com.bumptech.glide.util.m.k(this.f75929a);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((com.bumptech.glide.request.target.p) obj).onStart();
        }
    }

    @Override // com.bumptech.glide.manager.i
    public void onStop() {
        ArrayList arrayList = (ArrayList) com.bumptech.glide.util.m.k(this.f75929a);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((com.bumptech.glide.request.target.p) obj).onStop();
        }
    }
}