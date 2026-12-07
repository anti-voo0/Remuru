package com.airbnb.lottie.value;

import android.graphics.PointF;
import androidx.annotation.o0;

/* JADX INFO: compiled from: LottieRelativePointValueCallback.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends j<PointF> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PointF f70842d;

    public i() {
        this.f70842d = new PointF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PointF e(b<PointF> bVar) {
        T t10 = this.f70845c;
        if (t10 != 0) {
            return (PointF) t10;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    @Override // com.airbnb.lottie.value.j
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final PointF a(b<PointF> bVar) {
        this.f70842d.set(com.airbnb.lottie.utils.i.k(((PointF) bVar.g()).x, ((PointF) bVar.b()).x, bVar.c()), com.airbnb.lottie.utils.i.k(((PointF) bVar.g()).y, ((PointF) bVar.b()).y, bVar.c()));
        PointF pointFE = e(bVar);
        this.f70842d.offset(pointFE.x, pointFE.y);
        return this.f70842d;
    }

    public i(@o0 PointF pointF) {
        super(pointF);
        this.f70842d = new PointF();
    }
}