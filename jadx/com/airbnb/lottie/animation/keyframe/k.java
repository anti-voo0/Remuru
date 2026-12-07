package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: PointKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class k extends g<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f69935i;

    public k(List<com.airbnb.lottie.value.a<PointF>> list) {
        super(list);
        this.f69935i = new PointF();
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF i(com.airbnb.lottie.value.a<PointF> aVar, float f10) {
        return j(aVar, f10, f10, f10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.lottie.animation.keyframe.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF j(com.airbnb.lottie.value.a<PointF> aVar, float f10, float f11, float f12) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = aVar.f70816b;
        if (pointF3 == null || (pointF = aVar.f70817c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        com.airbnb.lottie.value.j jVar = this.f69905e;
        if (jVar != null && (pointF2 = (PointF) jVar.b(aVar.f70821g, aVar.f70822h.floatValue(), pointF4, pointF5, f10, e(), f())) != null) {
            return pointF2;
        }
        PointF pointF6 = this.f69935i;
        float f13 = pointF4.x;
        float fA = androidx.appcompat.graphics.drawable.d.a(pointF5.x, f13, f11, f13);
        float f14 = pointF4.y;
        pointF6.set(fA, androidx.appcompat.graphics.drawable.d.a(pointF5.y, f14, f12, f14));
        return this.f69935i;
    }
}