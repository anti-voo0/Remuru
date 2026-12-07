package com.airbnb.lottie.model.content;

import androidx.collection.j0;
import com.airbnb.lottie.w0;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes3.dex */
public class q implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f70501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.h f70502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f70503d;

    public q(String str, int i10, com.airbnb.lottie.model.animatable.h hVar, boolean z10) {
        this.f70500a = str;
        this.f70501b = i10;
        this.f70502c = hVar;
        this.f70503d = z10;
    }

    @Override // com.airbnb.lottie.model.content.c
    public com.airbnb.lottie.animation.content.c a(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.s(w0Var, bVar, this);
    }

    public String b() {
        return this.f70500a;
    }

    public com.airbnb.lottie.model.animatable.h c() {
        return this.f70502c;
    }

    public boolean d() {
        return this.f70503d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ShapePath{name=");
        sb2.append(this.f70500a);
        sb2.append(", index=");
        return j0.a(sb2, this.f70501b, '}');
    }
}