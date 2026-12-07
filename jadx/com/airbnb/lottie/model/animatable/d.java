package com.airbnb.lottie.model.animatable;

import java.util.List;

/* JADX INFO: compiled from: AnimatableIntegerValue.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends n<Integer, Integer> {
    public d(List<com.airbnb.lottie.value.a<Integer>> list) {
        super((List) list);
    }

    @Override // com.airbnb.lottie.model.animatable.m
    public com.airbnb.lottie.animation.keyframe.a<Integer, Integer> a() {
        return new com.airbnb.lottie.animation.keyframe.f(this.f70408a);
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