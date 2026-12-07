package com.airbnb.lottie.animation.keyframe;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.b1;
import java.util.Collections;

/* JADX INFO: compiled from: TransformKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f69950a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f69951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f69952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f69953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f69954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private a<PointF, PointF> f69955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private a<?, PointF> f69956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private a<com.airbnb.lottie.value.k, com.airbnb.lottie.value.k> f69957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private a<Float, Float> f69958i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private a<Integer, Integer> f69959j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private d f69960k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private d f69961l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private a<?, Float> f69962m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private a<?, Float> f69963n;

    public p(com.airbnb.lottie.model.animatable.l lVar) {
        this.f69955f = lVar.c() == null ? null : lVar.c().a();
        this.f69956g = lVar.f() == null ? null : lVar.f().a();
        this.f69957h = lVar.h() == null ? null : lVar.h().a();
        this.f69958i = lVar.g() == null ? null : lVar.g().a();
        d dVar = lVar.i() == null ? null : (d) lVar.i().a();
        this.f69960k = dVar;
        if (dVar != null) {
            this.f69951b = new Matrix();
            this.f69952c = new Matrix();
            this.f69953d = new Matrix();
            this.f69954e = new float[9];
        } else {
            this.f69951b = null;
            this.f69952c = null;
            this.f69953d = null;
            this.f69954e = null;
        }
        this.f69961l = lVar.j() == null ? null : (d) lVar.j().a();
        if (lVar.e() != null) {
            this.f69959j = lVar.e().a();
        }
        if (lVar.k() != null) {
            this.f69962m = lVar.k().a();
        } else {
            this.f69962m = null;
        }
        if (lVar.d() != null) {
            this.f69963n = lVar.d().a();
        } else {
            this.f69963n = null;
        }
    }

    private void d() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f69954e[i10] = 0.0f;
        }
    }

    public void a(com.airbnb.lottie.model.layer.b bVar) {
        bVar.i(this.f69959j);
        bVar.i(this.f69962m);
        bVar.i(this.f69963n);
        bVar.i(this.f69955f);
        bVar.i(this.f69956g);
        bVar.i(this.f69957h);
        bVar.i(this.f69958i);
        bVar.i(this.f69960k);
        bVar.i(this.f69961l);
    }

    public void b(a.b bVar) {
        a<Integer, Integer> aVar = this.f69959j;
        if (aVar != null) {
            aVar.a(bVar);
        }
        a<?, Float> aVar2 = this.f69962m;
        if (aVar2 != null) {
            aVar2.a(bVar);
        }
        a<?, Float> aVar3 = this.f69963n;
        if (aVar3 != null) {
            aVar3.a(bVar);
        }
        a<PointF, PointF> aVar4 = this.f69955f;
        if (aVar4 != null) {
            aVar4.a(bVar);
        }
        a<?, PointF> aVar5 = this.f69956g;
        if (aVar5 != null) {
            aVar5.a(bVar);
        }
        a<com.airbnb.lottie.value.k, com.airbnb.lottie.value.k> aVar6 = this.f69957h;
        if (aVar6 != null) {
            aVar6.a(bVar);
        }
        a<Float, Float> aVar7 = this.f69958i;
        if (aVar7 != null) {
            aVar7.a(bVar);
        }
        d dVar = this.f69960k;
        if (dVar != null) {
            dVar.a(bVar);
        }
        d dVar2 = this.f69961l;
        if (dVar2 != null) {
            dVar2.a(bVar);
        }
    }

    public <T> boolean c(T t10, @q0 com.airbnb.lottie.value.j<T> jVar) {
        if (t10 == b1.f69972f) {
            a<PointF, PointF> aVar = this.f69955f;
            if (aVar == null) {
                this.f69955f = new q(jVar, new PointF());
                return true;
            }
            aVar.n(jVar);
            return true;
        }
        if (t10 == b1.f69973g) {
            a<?, PointF> aVar2 = this.f69956g;
            if (aVar2 == null) {
                this.f69956g = new q(jVar, new PointF());
                return true;
            }
            aVar2.n(jVar);
            return true;
        }
        if (t10 == b1.f69974h) {
            a<?, PointF> aVar3 = this.f69956g;
            if (aVar3 instanceof n) {
                ((n) aVar3).r(jVar);
                return true;
            }
        }
        if (t10 == b1.f69975i) {
            a<?, PointF> aVar4 = this.f69956g;
            if (aVar4 instanceof n) {
                ((n) aVar4).s(jVar);
                return true;
            }
        }
        if (t10 == b1.f69981o) {
            a<com.airbnb.lottie.value.k, com.airbnb.lottie.value.k> aVar5 = this.f69957h;
            if (aVar5 == null) {
                this.f69957h = new q(jVar, new com.airbnb.lottie.value.k());
                return true;
            }
            aVar5.n(jVar);
            return true;
        }
        if (t10 == b1.f69982p) {
            a<Float, Float> aVar6 = this.f69958i;
            if (aVar6 == null) {
                this.f69958i = new q(jVar, Float.valueOf(0.0f));
                return true;
            }
            aVar6.n(jVar);
            return true;
        }
        if (t10 == b1.f69969c) {
            a<Integer, Integer> aVar7 = this.f69959j;
            if (aVar7 == null) {
                this.f69959j = new q(jVar, 100);
                return true;
            }
            aVar7.n(jVar);
            return true;
        }
        if (t10 == b1.C) {
            a<?, Float> aVar8 = this.f69962m;
            if (aVar8 == null) {
                this.f69962m = new q(jVar, Float.valueOf(100.0f));
                return true;
            }
            aVar8.n(jVar);
            return true;
        }
        if (t10 == b1.D) {
            a<?, Float> aVar9 = this.f69963n;
            if (aVar9 == null) {
                this.f69963n = new q(jVar, Float.valueOf(100.0f));
                return true;
            }
            aVar9.n(jVar);
            return true;
        }
        if (t10 == b1.f69983q) {
            if (this.f69960k == null) {
                this.f69960k = new d(Collections.singletonList(new com.airbnb.lottie.value.a(Float.valueOf(0.0f))));
            }
            this.f69960k.n(jVar);
            return true;
        }
        if (t10 != b1.f69984r) {
            return false;
        }
        if (this.f69961l == null) {
            this.f69961l = new d(Collections.singletonList(new com.airbnb.lottie.value.a(Float.valueOf(0.0f))));
        }
        this.f69961l.n(jVar);
        return true;
    }

    @q0
    public a<?, Float> e() {
        return this.f69963n;
    }

    public Matrix f() {
        PointF pointFH;
        PointF pointFH2;
        this.f69950a.reset();
        a<?, PointF> aVar = this.f69956g;
        if (aVar != null && (pointFH2 = aVar.h()) != null) {
            float f10 = pointFH2.x;
            if (f10 != 0.0f || pointFH2.y != 0.0f) {
                this.f69950a.preTranslate(f10, pointFH2.y);
            }
        }
        a<Float, Float> aVar2 = this.f69958i;
        if (aVar2 != null) {
            float fFloatValue = aVar2 instanceof q ? aVar2.h().floatValue() : ((d) aVar2).p();
            if (fFloatValue != 0.0f) {
                this.f69950a.preRotate(fFloatValue);
            }
        }
        if (this.f69960k != null) {
            float fCos = this.f69961l == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.p()) + 90.0f));
            float fSin = this.f69961l == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.p()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.p()));
            d();
            float[] fArr = this.f69954e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f11 = -fSin;
            fArr[3] = f11;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f69951b.setValues(fArr);
            d();
            float[] fArr2 = this.f69954e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f69952c.setValues(fArr2);
            d();
            float[] fArr3 = this.f69954e;
            fArr3[0] = fCos;
            fArr3[1] = f11;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f69953d.setValues(fArr3);
            this.f69952c.preConcat(this.f69951b);
            this.f69953d.preConcat(this.f69952c);
            this.f69950a.preConcat(this.f69953d);
        }
        a<com.airbnb.lottie.value.k, com.airbnb.lottie.value.k> aVar3 = this.f69957h;
        if (aVar3 != null) {
            com.airbnb.lottie.value.k kVarH = aVar3.h();
            if (kVarH.b() != 1.0f || kVarH.c() != 1.0f) {
                this.f69950a.preScale(kVarH.b(), kVarH.c());
            }
        }
        a<PointF, PointF> aVar4 = this.f69955f;
        if (aVar4 != null && (((pointFH = aVar4.h()) != null && pointFH.x != 0.0f) || pointFH.y != 0.0f)) {
            this.f69950a.preTranslate(-pointFH.x, -pointFH.y);
        }
        return this.f69950a;
    }

    public Matrix g(float f10) {
        a<?, PointF> aVar = this.f69956g;
        PointF pointFH = aVar == null ? null : aVar.h();
        a<com.airbnb.lottie.value.k, com.airbnb.lottie.value.k> aVar2 = this.f69957h;
        com.airbnb.lottie.value.k kVarH = aVar2 == null ? null : aVar2.h();
        this.f69950a.reset();
        if (pointFH != null) {
            this.f69950a.preTranslate(pointFH.x * f10, pointFH.y * f10);
        }
        if (kVarH != null) {
            double d10 = f10;
            this.f69950a.preScale((float) Math.pow(kVarH.b(), d10), (float) Math.pow(kVarH.c(), d10));
        }
        a<Float, Float> aVar3 = this.f69958i;
        if (aVar3 != null) {
            float fFloatValue = aVar3.h().floatValue();
            a<PointF, PointF> aVar4 = this.f69955f;
            PointF pointFH2 = aVar4 != null ? aVar4.h() : null;
            this.f69950a.preRotate(fFloatValue * f10, pointFH2 == null ? 0.0f : pointFH2.x, pointFH2 != null ? pointFH2.y : 0.0f);
        }
        return this.f69950a;
    }

    @q0
    public a<?, Integer> h() {
        return this.f69959j;
    }

    @q0
    public a<?, Float> i() {
        return this.f69962m;
    }

    public void j(float f10) {
        a<Integer, Integer> aVar = this.f69959j;
        if (aVar != null) {
            aVar.m(f10);
        }
        a<?, Float> aVar2 = this.f69962m;
        if (aVar2 != null) {
            aVar2.m(f10);
        }
        a<?, Float> aVar3 = this.f69963n;
        if (aVar3 != null) {
            aVar3.m(f10);
        }
        a<PointF, PointF> aVar4 = this.f69955f;
        if (aVar4 != null) {
            aVar4.m(f10);
        }
        a<?, PointF> aVar5 = this.f69956g;
        if (aVar5 != null) {
            aVar5.m(f10);
        }
        a<com.airbnb.lottie.value.k, com.airbnb.lottie.value.k> aVar6 = this.f69957h;
        if (aVar6 != null) {
            aVar6.m(f10);
        }
        a<Float, Float> aVar7 = this.f69958i;
        if (aVar7 != null) {
            aVar7.m(f10);
        }
        d dVar = this.f69960k;
        if (dVar != null) {
            dVar.m(f10);
        }
        d dVar2 = this.f69961l;
        if (dVar2 != null) {
            dVar2.m(f10);
        }
    }
}