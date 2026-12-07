package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.keyframe.a;
import java.util.Collections;

/* JADX INFO: compiled from: SplitDimensionPathKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class n extends a<PointF, PointF> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PointF f69940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final PointF f69941j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a<Float, Float> f69942k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final a<Float, Float> f69943l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    protected com.airbnb.lottie.value.j<Float> f69944m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    protected com.airbnb.lottie.value.j<Float> f69945n;

    public n(a<Float, Float> aVar, a<Float, Float> aVar2) {
        super(Collections.EMPTY_LIST);
        this.f69940i = new PointF();
        this.f69941j = new PointF();
        this.f69942k = aVar;
        this.f69943l = aVar2;
        m(f());
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public void m(float f10) {
        this.f69942k.m(f10);
        this.f69943l.m(f10);
        this.f69940i.set(((Float) this.f69942k.h()).floatValue(), ((Float) this.f69943l.h()).floatValue());
        for (int i10 = 0; i10 < this.f69901a.size(); i10++) {
            ((a.b) this.f69901a.get(i10)).d();
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF h() {
        return i(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.animation.keyframe.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF i(com.airbnb.lottie.value.a<PointF> aVar, float f10) {
        float f11;
        Float fB;
        com.airbnb.lottie.value.a aVarB;
        com.airbnb.lottie.value.a aVarB2;
        Float fB2 = null;
        if (this.f69944m == null || (aVarB2 = this.f69942k.b()) == null) {
            f11 = f10;
            fB = null;
        } else {
            float fD = this.f69942k.d();
            Float f12 = aVarB2.f70822h;
            com.airbnb.lottie.value.j<Float> jVar = this.f69944m;
            float f13 = aVarB2.f70821g;
            f11 = f10;
            fB = jVar.b(f13, f12 == null ? f13 : f12.floatValue(), (Float) aVarB2.f70816b, (Float) aVarB2.f70817c, f10, f10, fD);
        }
        if (this.f69945n != null && (aVarB = this.f69943l.b()) != null) {
            float fD2 = this.f69943l.d();
            Float f14 = aVarB.f70822h;
            com.airbnb.lottie.value.j<Float> jVar2 = this.f69945n;
            float f15 = aVarB.f70821g;
            fB2 = jVar2.b(f15, f14 == null ? f15 : f14.floatValue(), (Float) aVarB.f70816b, (Float) aVarB.f70817c, f11, f11, fD2);
        }
        if (fB == null) {
            this.f69941j.set(this.f69940i.x, 0.0f);
        } else {
            this.f69941j.set(fB.floatValue(), 0.0f);
        }
        if (fB2 == null) {
            PointF pointF = this.f69941j;
            pointF.set(pointF.x, this.f69940i.y);
        } else {
            PointF pointF2 = this.f69941j;
            pointF2.set(pointF2.x, fB2.floatValue());
        }
        return this.f69941j;
    }

    public void r(@q0 com.airbnb.lottie.value.j<Float> jVar) {
        com.airbnb.lottie.value.j<Float> jVar2 = this.f69944m;
        if (jVar2 != null) {
            jVar2.c(null);
        }
        this.f69944m = jVar;
        if (jVar != null) {
            jVar.c(this);
        }
    }

    public void s(@q0 com.airbnb.lottie.value.j<Float> jVar) {
        com.airbnb.lottie.value.j<Float> jVar2 = this.f69945n;
        if (jVar2 != null) {
            jVar2.c(null);
        }
        this.f69945n = jVar;
        if (jVar != null) {
            jVar.c(this);
        }
    }
}