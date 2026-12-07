package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: AnimatablePathValue.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements m<PointF, PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<com.airbnb.lottie.value.a<PointF>> f70392a;

    public e(List<com.airbnb.lottie.value.a<PointF>> list) {
        this.f70392a = list;
    }

    @Override // com.airbnb.lottie.model.animatable.m
    public com.airbnb.lottie.animation.keyframe.a<PointF, PointF> a() {
        return this.f70392a.get(0).i() ? new com.airbnb.lottie.animation.keyframe.k(this.f70392a) : new com.airbnb.lottie.animation.keyframe.j(this.f70392a);
    }

    @Override // com.airbnb.lottie.model.animatable.m
    public List<com.airbnb.lottie.value.a<PointF>> b() {
        return this.f70392a;
    }

    @Override // com.airbnb.lottie.model.animatable.m
    public boolean c() {
        return this.f70392a.size() == 1 && this.f70392a.get(0).i();
    }
}