package com.airbnb.lottie.model.animatable;

import java.util.List;

/* JADX INFO: compiled from: AnimatableFloatValue.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends n<Float, Float> {
    public b(List<com.airbnb.lottie.value.a<Float>> list) {
        super((List) list);
    }

    @Override // com.airbnb.lottie.model.animatable.m
    public com.airbnb.lottie.animation.keyframe.a<Float, Float> a() {
        return new com.airbnb.lottie.animation.keyframe.d(this.f70408a);
    }

    @Override // com.airbnb.lottie.model.animatable.n, com.airbnb.lottie.model.animatable.m
    public List b() {
        return this.f70408a;
    }

    @Override // com.airbnb.lottie.model.animatable.n, com.airbnb.lottie.model.animatable.m
    public /* bridge */ /* synthetic */ boolean c() {
        return super.c();
    }

    @Override // com.airbnb.lottie.model.animatable.n
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}