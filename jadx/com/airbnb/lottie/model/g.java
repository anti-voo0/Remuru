package com.airbnb.lottie.model;

import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.collection.k1;
import com.airbnb.lottie.k;

/* JADX INFO: compiled from: LottieCompositionCache.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f70531b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k1<String, k> f70532a = new k1<>(20);

    @m1
    g() {
    }

    public static g c() {
        return f70531b;
    }

    public void a() {
        this.f70532a.evictAll();
    }

    @q0
    public k b(@q0 String str) {
        if (str == null) {
            return null;
        }
        return (k) this.f70532a.get(str);
    }

    public void d(@q0 String str, k kVar) {
        if (str == null) {
            return;
        }
        this.f70532a.put(str, kVar);
    }

    public void e(int i10) {
        this.f70532a.resize(i10);
    }
}