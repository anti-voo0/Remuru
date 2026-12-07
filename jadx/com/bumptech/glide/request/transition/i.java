package com.bumptech.glide.request.transition;

import com.bumptech.glide.request.transition.j;

/* JADX INFO: compiled from: ViewPropertyAnimationFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class i<R> implements g<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j.a f76102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j<R> f76103b;

    public i(j.a aVar) {
        this.f76102a = aVar;
    }

    @Override // com.bumptech.glide.request.transition.g
    public f<R> a(com.bumptech.glide.load.a aVar, boolean z10) {
        if (aVar == com.bumptech.glide.load.a.MEMORY_CACHE || !z10) {
            return e.f76096a;
        }
        if (this.f76103b == null) {
            this.f76103b = new j<>(this.f76102a);
        }
        return this.f76103b;
    }
}