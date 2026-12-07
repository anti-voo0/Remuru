package com.airbnb.lottie.animation.keyframe;

import android.graphics.Color;
import android.graphics.Paint;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.keyframe.a;

/* JADX INFO: compiled from: DropShadowKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements a.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final double f69915h = 0.017453292519943295d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.b f69916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<Integer, Integer> f69917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<Float, Float> f69918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<Float, Float> f69919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<Float, Float> f69920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<Float, Float> f69921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f69922g = true;

    /* JADX INFO: compiled from: DropShadowKeyframeAnimation.java */
    class a extends com.airbnb.lottie.value.j<Float> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.value.j f69923d;

        a(com.airbnb.lottie.value.j jVar) {
            this.f69923d = jVar;
        }

        @Override // com.airbnb.lottie.value.j
        @q0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float a(com.airbnb.lottie.value.b<Float> bVar) {
            Float f10 = (Float) this.f69923d.a(bVar);
            if (f10 == null) {
                return null;
            }
            return Float.valueOf(f10.floatValue() * 2.55f);
        }
    }

    public c(a.b bVar, com.airbnb.lottie.model.layer.b bVar2, com.airbnb.lottie.parser.j jVar) {
        this.f69916a = bVar;
        com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVarA = jVar.a().a();
        this.f69917b = aVarA;
        aVarA.a(this);
        bVar2.i(aVarA);
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA2 = jVar.d().a();
        this.f69918c = aVarA2;
        aVarA2.a(this);
        bVar2.i(aVarA2);
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA3 = jVar.b().a();
        this.f69919d = aVarA3;
        aVarA3.a(this);
        bVar2.i(aVarA3);
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA4 = jVar.c().a();
        this.f69920e = aVarA4;
        aVarA4.a(this);
        bVar2.i(aVarA4);
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA5 = jVar.e().a();
        this.f69921f = aVarA5;
        aVarA5.a(this);
        bVar2.i(aVarA5);
    }

    public void a(Paint paint) {
        if (this.f69922g) {
            this.f69922g = false;
            double dFloatValue = ((double) this.f69919d.h().floatValue()) * f69915h;
            float fFloatValue = this.f69920e.h().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.f69917b.h().intValue();
            paint.setShadowLayer(this.f69921f.h().floatValue(), fSin, fCos, Color.argb(Math.round(this.f69918c.h().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    public void b(@q0 com.airbnb.lottie.value.j<Integer> jVar) {
        this.f69917b.n(jVar);
    }

    public void c(@q0 com.airbnb.lottie.value.j<Float> jVar) {
        this.f69919d.n(jVar);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void d() {
        this.f69922g = true;
        this.f69916a.d();
    }

    public void e(@q0 com.airbnb.lottie.value.j<Float> jVar) {
        this.f69920e.n(jVar);
    }

    public void f(@q0 com.airbnb.lottie.value.j<Float> jVar) {
        if (jVar == null) {
            this.f69918c.n(null);
        } else {
            this.f69918c.n(new a(jVar));
        }
    }

    public void g(@q0 com.airbnb.lottie.value.j<Float> jVar) {
        this.f69921f.n(jVar);
    }
}