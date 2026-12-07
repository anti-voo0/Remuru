package com.bumptech.glide.load.engine;

import androidx.annotation.m1;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Jobs.java */
/* JADX INFO: loaded from: classes3.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<com.bumptech.glide.load.f, l<?>> f75447a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<com.bumptech.glide.load.f, l<?>> f75448b = new HashMap();

    r() {
    }

    private Map<com.bumptech.glide.load.f, l<?>> c(boolean z10) {
        return z10 ? this.f75448b : this.f75447a;
    }

    l<?> a(com.bumptech.glide.load.f fVar, boolean z10) {
        return c(z10).get(fVar);
    }

    @m1
    Map<com.bumptech.glide.load.f, l<?>> b() {
        return Collections.unmodifiableMap(this.f75447a);
    }

    void d(com.bumptech.glide.load.f fVar, l<?> lVar) {
        c(lVar.q()).put(fVar, lVar);
    }

    void e(com.bumptech.glide.load.f fVar, l<?> lVar) {
        Map<com.bumptech.glide.load.f, l<?>> mapC = c(lVar.q());
        if (lVar.equals(mapC.get(fVar))) {
            mapC.remove(fVar);
        }
    }
}