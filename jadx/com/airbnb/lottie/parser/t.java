package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.q0;
import androidx.collection.q3;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: KeyframeParser.java */
/* JADX INFO: loaded from: classes3.dex */
class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f70742a = 100.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static q3<WeakReference<Interpolator>> f70744c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Interpolator f70743b = new LinearInterpolator();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static c.a f70745d = c.a.a("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static c.a f70746e = c.a.a("x", "y");

    t() {
    }

    @q0
    private static WeakReference<Interpolator> a(int i10) {
        WeakReference<Interpolator> weakReference;
        synchronized (t.class) {
            weakReference = (WeakReference) g().g(i10);
        }
        return weakReference;
    }

    private static Interpolator b(PointF pointF, PointF pointF2) {
        Interpolator pathInterpolator;
        pointF.x = com.airbnb.lottie.utils.i.c(pointF.x, -1.0f, 1.0f);
        pointF.y = com.airbnb.lottie.utils.i.c(pointF.y, -100.0f, f70742a);
        pointF2.x = com.airbnb.lottie.utils.i.c(pointF2.x, -1.0f, 1.0f);
        float fC = com.airbnb.lottie.utils.i.c(pointF2.y, -100.0f, f70742a);
        pointF2.y = fC;
        int i10 = com.airbnb.lottie.utils.j.i(pointF.x, pointF.y, pointF2.x, fC);
        WeakReference<Interpolator> weakReferenceA = com.airbnb.lottie.f.d() ? null : a(i10);
        Interpolator interpolator = weakReferenceA != null ? weakReferenceA.get() : null;
        if (weakReferenceA != null && interpolator != null) {
            return interpolator;
        }
        try {
            pathInterpolator = new PathInterpolator(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e10) {
            pathInterpolator = "The Path cannot loop back on itself.".equals(e10.getMessage()) ? new PathInterpolator(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        if (!com.airbnb.lottie.f.d()) {
            try {
                h(i10, new WeakReference(pathInterpolator));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return pathInterpolator;
    }

    static <T> com.airbnb.lottie.value.a<T> c(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar, float f10, n0<T> n0Var, boolean z10, boolean z11) throws IOException {
        return (z10 && z11) ? e(kVar, cVar, f10, n0Var) : z10 ? d(kVar, cVar, f10, n0Var) : f(cVar, f10, n0Var);
    }

    private static <T> com.airbnb.lottie.value.a<T> d(com.airbnb.lottie.k kVar, com.airbnb.lottie.parser.moshi.c cVar, float f10, n0<T> n0Var) throws IOException {
        Interpolator interpolatorB;
        Object obj;
        cVar.c();
        PointF pointFE = null;
        Object objA = null;
        Object objA2 = null;
        PointF pointFE2 = null;
        PointF pointFE3 = null;
        float fH = 0.0f;
        boolean z10 = false;
        PointF pointFE4 = null;
        while (cVar.f()) {
            switch (cVar.u(f70745d)) {
                case 0:
                    fH = (float) cVar.h();
                    break;
                case 1:
                    objA2 = n0Var.a(cVar, f10);
                    break;
                case 2:
                    objA = n0Var.a(cVar, f10);
                    break;
                case 3:
                    pointFE = s.e(cVar, 1.0f);
                    break;
                case 4:
                    pointFE4 = s.e(cVar, 1.0f);
                    break;
                case 5:
                    z10 = cVar.i() == 1;
                    break;
                case 6:
                    pointFE2 = s.e(cVar, f10);
                    break;
                case 7:
                    pointFE3 = s.e(cVar, f10);
                    break;
                default:
                    cVar.x();
                    break;
            }
        }
        cVar.e();
        if (z10) {
            interpolatorB = f70743b;
            obj = objA2;
        } else {
            interpolatorB = (pointFE == null || pointFE4 == null) ? f70743b : b(pointFE, pointFE4);
            obj = objA;
        }
        com.airbnb.lottie.value.a<T> aVar = new com.airbnb.lottie.value.a<>(kVar, objA2, obj, interpolatorB, fH, null);
        aVar.f70829o = pointFE2;
        aVar.f70830p = pointFE3;
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static <T> com.airbnb.lottie.value.a<T> e(com.airbnb.lottie.k kVar, com.airbnb.lottie.parser.moshi.c cVar, float f10, n0<T> n0Var) throws IOException {
        Interpolator interpolatorB;
        Interpolator interpolatorB2;
        Interpolator interpolatorB3;
        Object obj;
        Interpolator interpolator;
        PointF pointF;
        PointF pointF2;
        com.airbnb.lottie.value.a<T> aVar;
        PointF pointF3;
        boolean z10;
        float f11;
        cVar.c();
        boolean z11 = false;
        PointF pointFE = null;
        PointF pointFE2 = null;
        PointF pointF4 = null;
        Object objA = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointF7 = null;
        PointF pointFE3 = null;
        PointF pointFE4 = null;
        float fH = 0.0f;
        Object objA2 = null;
        while (cVar.f()) {
            switch (cVar.u(f70745d)) {
                case 0:
                    fH = (float) cVar.h();
                    break;
                case 1:
                    objA = n0Var.a(cVar, f10);
                    break;
                case 2:
                    objA2 = n0Var.a(cVar, f10);
                    break;
                case 3:
                    boolean z12 = z11;
                    if (cVar.r() == c.b.BEGIN_OBJECT) {
                        cVar.c();
                        float fH2 = 0.0f;
                        float fH3 = 0.0f;
                        float fH4 = 0.0f;
                        float fH5 = 0.0f;
                        while (cVar.f()) {
                            int iU = cVar.u(f70746e);
                            if (iU == 0) {
                                pointF3 = pointF6;
                                c.b bVarR = cVar.r();
                                c.b bVar = c.b.NUMBER;
                                if (bVarR == bVar) {
                                    fH4 = (float) cVar.h();
                                    fH2 = fH4;
                                } else {
                                    cVar.b();
                                    fH2 = (float) cVar.h();
                                    fH4 = cVar.r() == bVar ? (float) cVar.h() : fH2;
                                    cVar.d();
                                }
                            } else if (iU != 1) {
                                cVar.x();
                            } else {
                                c.b bVarR2 = cVar.r();
                                c.b bVar2 = c.b.NUMBER;
                                if (bVarR2 == bVar2) {
                                    pointF3 = pointF6;
                                    fH5 = (float) cVar.h();
                                    fH3 = fH5;
                                } else {
                                    pointF3 = pointF6;
                                    cVar.b();
                                    fH3 = (float) cVar.h();
                                    fH5 = cVar.r() == bVar2 ? (float) cVar.h() : fH3;
                                    cVar.d();
                                }
                            }
                            pointF6 = pointF3;
                        }
                        pointF4 = new PointF(fH2, fH3);
                        pointF5 = new PointF(fH4, fH5);
                        cVar.e();
                    } else {
                        pointFE = s.e(cVar, f10);
                    }
                    z11 = z12;
                    break;
                case 4:
                    if (cVar.r() != c.b.BEGIN_OBJECT) {
                        pointFE2 = s.e(cVar, f10);
                    } else {
                        cVar.c();
                        float f12 = 0.0f;
                        float f13 = 0.0f;
                        float fH6 = 0.0f;
                        float fH7 = 0.0f;
                        while (cVar.f()) {
                            int iU2 = cVar.u(f70746e);
                            if (iU2 != 0) {
                                z10 = z11;
                                if (iU2 != 1) {
                                    cVar.x();
                                } else {
                                    c.b bVarR3 = cVar.r();
                                    c.b bVar3 = c.b.NUMBER;
                                    if (bVarR3 == bVar3) {
                                        fH7 = (float) cVar.h();
                                        f13 = fH7;
                                    } else {
                                        cVar.b();
                                        PointF pointF8 = pointFE3;
                                        float fH8 = (float) cVar.h();
                                        fH7 = cVar.r() == bVar3 ? (float) cVar.h() : fH8;
                                        cVar.d();
                                        pointFE3 = pointF8;
                                        f13 = fH8;
                                    }
                                }
                            } else {
                                z10 = z11;
                                PointF pointF9 = pointFE3;
                                c.b bVarR4 = cVar.r();
                                c.b bVar4 = c.b.NUMBER;
                                if (bVarR4 == bVar4) {
                                    pointFE3 = pointF9;
                                    fH6 = (float) cVar.h();
                                    f12 = fH6;
                                } else {
                                    pointFE3 = pointF9;
                                    cVar.b();
                                    float fH9 = (float) cVar.h();
                                    if (cVar.r() == bVar4) {
                                        f11 = fH9;
                                        fH6 = (float) cVar.h();
                                    } else {
                                        f11 = fH9;
                                        fH6 = f11;
                                    }
                                    cVar.d();
                                    f12 = f11;
                                }
                            }
                            z11 = z10;
                        }
                        PointF pointF10 = new PointF(f12, f13);
                        PointF pointF11 = new PointF(fH6, fH7);
                        cVar.e();
                        pointF7 = pointF11;
                        pointF6 = pointF10;
                    }
                    break;
                case 5:
                    z11 = cVar.i() == 1;
                    break;
                case 6:
                    pointFE3 = s.e(cVar, f10);
                    break;
                case 7:
                    pointFE4 = s.e(cVar, f10);
                    break;
                default:
                    cVar.x();
                    break;
            }
        }
        boolean z13 = z11;
        PointF pointF12 = pointF6;
        cVar.e();
        if (z13) {
            interpolator = f70743b;
            obj = objA;
        } else {
            if (pointFE == null || pointFE2 == null) {
                if (pointF4 != null && pointF5 != null && pointF12 != null && pointF7 != null) {
                    interpolatorB2 = b(pointF4, pointF12);
                    interpolatorB3 = b(pointF5, pointF7);
                    obj = objA2;
                    interpolator = null;
                    if (interpolatorB2 != null || interpolatorB3 == null) {
                        pointF = pointFE3;
                        pointF2 = pointFE4;
                        aVar = new com.airbnb.lottie.value.a<>(kVar, objA, obj, interpolator, fH, null);
                    } else {
                        pointF2 = pointFE4;
                        pointF = pointFE3;
                        aVar = new com.airbnb.lottie.value.a<>(kVar, objA, obj, interpolatorB2, interpolatorB3, fH, null);
                    }
                    aVar.f70829o = pointF;
                    aVar.f70830p = pointF2;
                    return aVar;
                }
                interpolatorB = f70743b;
            } else {
                interpolatorB = b(pointFE, pointFE2);
            }
            interpolator = interpolatorB;
            obj = objA2;
        }
        interpolatorB2 = null;
        interpolatorB3 = null;
        if (interpolatorB2 != null) {
            pointF = pointFE3;
            pointF2 = pointFE4;
            aVar = new com.airbnb.lottie.value.a<>(kVar, objA, obj, interpolator, fH, null);
        }
        aVar.f70829o = pointF;
        aVar.f70830p = pointF2;
        return aVar;
    }

    private static <T> com.airbnb.lottie.value.a<T> f(com.airbnb.lottie.parser.moshi.c cVar, float f10, n0<T> n0Var) throws IOException {
        return new com.airbnb.lottie.value.a<>(n0Var.a(cVar, f10));
    }

    private static q3<WeakReference<Interpolator>> g() {
        if (f70744c == null) {
            f70744c = new q3<>();
        }
        return f70744c;
    }

    private static void h(int i10, WeakReference<Interpolator> weakReference) {
        synchronized (t.class) {
            f70744c.n(i10, weakReference);
        }
    }
}