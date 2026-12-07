package com.airbnb.lottie.value;

import androidx.annotation.c1;
import androidx.annotation.q0;

/* JADX INFO: compiled from: LottieValueCallback.java */
/* JADX INFO: loaded from: classes3.dex */
public class j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<T> f70843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.a<?, ?> f70844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    protected T f70845c;

    public j() {
        this.f70843a = new b<>();
        this.f70845c = null;
    }

    @q0
    public T a(b<T> bVar) {
        return this.f70845c;
    }

    @q0
    @c1({c1.a.LIBRARY})
    public final T b(float f10, float f11, T t10, T t11, float f12, float f13, float f14) {
        return a(this.f70843a.h(f10, f11, t10, t11, f12, f13, f14));
    }

    @c1({c1.a.LIBRARY})
    public final void c(@q0 com.airbnb.lottie.animation.keyframe.a<?, ?> aVar) {
        this.f70844b = aVar;
    }

    public final void d(@q0 T t10) {
        this.f70845c = t10;
        com.airbnb.lottie.animation.keyframe.a<?, ?> aVar = this.f70844b;
        if (aVar != null) {
            aVar.k();
        }
    }

    public j(@q0 T t10) {
        this.f70843a = new b<>();
        this.f70845c = t10;
    }
}