package com.airbnb.lottie.model.animatable;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: compiled from: AnimatableShapeValue.java */
/* JADX INFO: loaded from: classes3.dex */
public class h extends n<com.airbnb.lottie.model.content.n, Path> {
    public h(List<com.airbnb.lottie.value.a<com.airbnb.lottie.model.content.n>> list) {
        super((List) list);
    }

    @Override // com.airbnb.lottie.model.animatable.n, com.airbnb.lottie.model.animatable.m
    public List b() {
        return this.f70408a;
    }

    @Override // com.airbnb.lottie.model.animatable.n, com.airbnb.lottie.model.animatable.m
    public /* bridge */ /* synthetic */ boolean c() {
        return super.c();
    }

    @Override // com.airbnb.lottie.model.animatable.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public com.airbnb.lottie.animation.keyframe.m a() {
        return new com.airbnb.lottie.animation.keyframe.m(this.f70408a);
    }

    @Override // com.airbnb.lottie.model.animatable.n
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}