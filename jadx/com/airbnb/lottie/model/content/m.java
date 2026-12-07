package com.airbnb.lottie.model.content;

import androidx.annotation.q0;
import com.airbnb.lottie.w0;

/* JADX INFO: compiled from: RoundedCorners.java */
/* JADX INFO: loaded from: classes3.dex */
public class m implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.m<Float, Float> f70487b;

    public m(String str, com.airbnb.lottie.model.animatable.m<Float, Float> mVar) {
        this.f70486a = str;
        this.f70487b = mVar;
    }

    @Override // com.airbnb.lottie.model.content.c
    @q0
    public com.airbnb.lottie.animation.content.c a(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.r(w0Var, bVar, this);
    }

    public com.airbnb.lottie.model.animatable.m<Float, Float> b() {
        return this.f70487b;
    }

    public String c() {
        return this.f70486a;
    }
}