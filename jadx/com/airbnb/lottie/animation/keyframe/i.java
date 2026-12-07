package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.q0;

/* JADX INFO: compiled from: PathKeyframe.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends com.airbnb.lottie.value.a<PointF> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private Path f69929s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.airbnb.lottie.value.a<PointF> f69930t;

    public i(com.airbnb.lottie.k kVar, com.airbnb.lottie.value.a<PointF> aVar) {
        super(kVar, aVar.f70816b, aVar.f70817c, aVar.f70818d, aVar.f70819e, aVar.f70820f, aVar.f70821g, aVar.f70822h);
        this.f69930t = aVar;
        j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        T t10;
        T t11;
        T t12 = this.f70817c;
        boolean z10 = (t12 == 0 || (t11 = this.f70816b) == 0 || !((PointF) t11).equals(((PointF) t12).x, ((PointF) t12).y)) ? false : true;
        T t13 = this.f70816b;
        if (t13 == 0 || (t10 = this.f70817c) == 0 || z10) {
            return;
        }
        com.airbnb.lottie.value.a<PointF> aVar = this.f69930t;
        this.f69929s = com.airbnb.lottie.utils.j.d((PointF) t13, (PointF) t10, aVar.f70829o, aVar.f70830p);
    }

    @q0
    Path k() {
        return this.f69929s;
    }
}