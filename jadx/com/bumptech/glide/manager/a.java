package com.bumptech.glide.manager;

import androidx.annotation.o0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ActivityFragmentLifecycle.java */
/* JADX INFO: loaded from: classes3.dex */
class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<i> f75883a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f75884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f75885c;

    a() {
    }

    @Override // com.bumptech.glide.manager.h
    public void a(@o0 i iVar) {
        this.f75883a.remove(iVar);
    }

    @Override // com.bumptech.glide.manager.h
    public void b(@o0 i iVar) {
        this.f75883a.add(iVar);
        if (this.f75885c) {
            iVar.onDestroy();
        } else if (this.f75884b) {
            iVar.onStart();
        } else {
            iVar.onStop();
        }
    }

    void c() {
        this.f75885c = true;
        ArrayList arrayList = (ArrayList) com.bumptech.glide.util.m.k(this.f75883a);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((i) obj).onDestroy();
        }
    }

    void d() {
        this.f75884b = true;
        ArrayList arrayList = (ArrayList) com.bumptech.glide.util.m.k(this.f75883a);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((i) obj).onStart();
        }
    }

    void e() {
        int i10 = 0;
        this.f75884b = false;
        ArrayList arrayList = (ArrayList) com.bumptech.glide.util.m.k(this.f75883a);
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((i) obj).onStop();
        }
    }
}