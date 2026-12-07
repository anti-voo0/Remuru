package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: PathKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class j extends g<PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f69931i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f69932j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final PathMeasure f69933k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private i f69934l;

    public j(List<? extends com.airbnb.lottie.value.a<PointF>> list) {
        super(list);
        this.f69931i = new PointF();
        this.f69932j = new float[2];
        this.f69933k = new PathMeasure();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.animation.keyframe.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF i(com.airbnb.lottie.value.a<PointF> aVar, float f10) {
        float f11;
        i iVar = (i) aVar;
        Path pathK = iVar.k();
        if (pathK == null) {
            return aVar.f70816b;
        }
        com.airbnb.lottie.value.j jVar = this.f69905e;
        if (jVar != null) {
            f11 = f10;
            PointF pointF = (PointF) jVar.b(iVar.f70821g, iVar.f70822h.floatValue(), (PointF) iVar.f70816b, (PointF) iVar.f70817c, e(), f11, f());
            if (pointF != null) {
                return pointF;
            }
        } else {
            f11 = f10;
        }
        if (this.f69934l != iVar) {
            this.f69933k.setPath(pathK, false);
            this.f69934l = iVar;
        }
        PathMeasure pathMeasure = this.f69933k;
        pathMeasure.getPosTan(pathMeasure.getLength() * f11, this.f69932j, null);
        PointF pointF2 = this.f69931i;
        float[] fArr = this.f69932j;
        pointF2.set(fArr[0], fArr[1]);
        return this.f69931i;
    }
}