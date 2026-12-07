package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.b1;
import com.airbnb.lottie.model.content.j;
import com.airbnb.lottie.model.content.s;
import com.airbnb.lottie.w0;
import java.util.List;

/* JADX INFO: compiled from: PolystarContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class o implements n, a.b, k {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f69837p = 0.47829f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f69838q = 0.25f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f69840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w0 f69841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j.a f69842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f69843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f69844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f69845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, PointF> f69846h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f69847i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f69848j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f69849k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f69850l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f69851m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f69853o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f69839a = new Path();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final b f69852n = new b();

    /* JADX INFO: compiled from: PolystarContent.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f69854a;

        static {
            int[] iArr = new int[j.a.values().length];
            f69854a = iArr;
            try {
                iArr[j.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69854a[j.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public o(w0 w0Var, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.j jVar) {
        this.f69841c = w0Var;
        this.f69840b = jVar.d();
        j.a aVarJ = jVar.j();
        this.f69842d = aVarJ;
        this.f69843e = jVar.k();
        this.f69844f = jVar.l();
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA = jVar.g().a();
        this.f69845g = aVarA;
        com.airbnb.lottie.animation.keyframe.a<PointF, PointF> aVarA2 = jVar.h().a();
        this.f69846h = aVarA2;
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA3 = jVar.i().a();
        this.f69847i = aVarA3;
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA4 = jVar.e().a();
        this.f69849k = aVarA4;
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA5 = jVar.f().a();
        this.f69851m = aVarA5;
        j.a aVar = j.a.STAR;
        if (aVarJ == aVar) {
            this.f69848j = jVar.b().a();
            this.f69850l = jVar.c().a();
        } else {
            this.f69848j = null;
            this.f69850l = null;
        }
        bVar.i(aVarA);
        bVar.i(aVarA2);
        bVar.i(aVarA3);
        bVar.i(aVarA4);
        bVar.i(aVarA5);
        if (aVarJ == aVar) {
            bVar.i(this.f69848j);
            bVar.i(this.f69850l);
        }
        aVarA.a(this);
        aVarA2.a(this);
        aVarA3.a(this);
        aVarA4.a(this);
        aVarA5.a(this);
        if (aVarJ == aVar) {
            this.f69848j.a(this);
            this.f69850l.a(this);
        }
    }

    private void b() {
        double d10;
        int iFloor = (int) Math.floor(this.f69845g.h().floatValue());
        double radians = Math.toRadians((this.f69847i == null ? 0.0d : r2.h().floatValue()) - 90.0d);
        double d11 = iFloor;
        float fFloatValue = this.f69851m.h().floatValue() / 100.0f;
        float fFloatValue2 = this.f69849k.h().floatValue();
        double d12 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d12);
        float fSin = (float) (Math.sin(radians) * d12);
        this.f69839a.moveTo(fCos, fSin);
        double d13 = (float) (6.283185307179586d / d11);
        double d14 = radians + d13;
        double dCeil = Math.ceil(d11);
        int i10 = 0;
        while (i10 < dCeil) {
            float fCos2 = (float) (Math.cos(d14) * d12);
            int i11 = i10;
            double d15 = d14;
            float fSin2 = (float) (Math.sin(d14) * d12);
            if (fFloatValue != 0.0f) {
                d10 = dCeil;
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan22 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan22);
                float fSin4 = (float) Math.sin(dAtan22);
                float f10 = fFloatValue2 * fFloatValue * f69838q;
                this.f69839a.cubicTo(fCos - (f10 * fCos3), fSin - (f10 * fSin3), fCos2 + (fCos4 * f10), fSin2 + (f10 * fSin4), fCos2, fSin2);
                fCos = fCos2;
                fSin = fSin2;
            } else {
                fSin = fSin2;
                d10 = dCeil;
                fCos = fCos2;
                this.f69839a.lineTo(fCos, fSin);
            }
            d14 = d15 + d13;
            i10 = i11 + 1;
            dCeil = d10;
        }
        PointF pointFH = this.f69846h.h();
        this.f69839a.offset(pointFH.x, pointFH.y);
        this.f69839a.close();
    }

    private void i() {
        float f10;
        float f11;
        int i10;
        float fCos;
        float fSin;
        float f12;
        float f13;
        double d10;
        float fA;
        int i11;
        float f14;
        double d11;
        float f15;
        float f16;
        double d12;
        float f17;
        float f18;
        float fFloatValue = this.f69845g.h().floatValue();
        double radians = Math.toRadians((this.f69847i == null ? 0.0d : r2.h().floatValue()) - 90.0d);
        double d13 = fFloatValue;
        float f19 = (float) (6.283185307179586d / d13);
        if (this.f69844f) {
            f19 *= -1.0f;
        }
        float f20 = f19 / 2.0f;
        float f21 = fFloatValue - ((int) fFloatValue);
        int i12 = (f21 > 0.0f ? 1 : (f21 == 0.0f ? 0 : -1));
        if (i12 != 0) {
            radians += (double) ((1.0f - f21) * f20);
        }
        float fFloatValue2 = this.f69849k.h().floatValue();
        float fFloatValue3 = this.f69848j.h().floatValue();
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar = this.f69850l;
        float fFloatValue4 = aVar != null ? aVar.h().floatValue() / 100.0f : 0.0f;
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar2 = this.f69851m;
        float fFloatValue5 = aVar2 != null ? aVar2.h().floatValue() / 100.0f : 0.0f;
        if (i12 != 0) {
            fA = androidx.appcompat.graphics.drawable.d.a(fFloatValue2, fFloatValue3, f21, fFloatValue3);
            f11 = 0.0f;
            i10 = i12;
            double d14 = fA;
            f10 = 2.0f;
            float fCos2 = (float) (Math.cos(radians) * d14);
            fSin = (float) (Math.sin(radians) * d14);
            this.f69839a.moveTo(fCos2, fSin);
            d10 = radians + ((double) ((f19 * f21) / 2.0f));
            f12 = f21;
            fCos = fCos2;
            f13 = f20;
        } else {
            f10 = 2.0f;
            f11 = 0.0f;
            i10 = i12;
            double d15 = fFloatValue2;
            fCos = (float) (Math.cos(radians) * d15);
            fSin = (float) (d15 * Math.sin(radians));
            this.f69839a.moveTo(fCos, fSin);
            f12 = f21;
            f13 = f20;
            d10 = radians + ((double) f13);
            fA = 0.0f;
        }
        double dCeil = Math.ceil(d13) * 2.0d;
        int i13 = 0;
        boolean z10 = false;
        double d16 = d10;
        float f22 = fSin;
        float f23 = fCos;
        double d17 = d16;
        while (true) {
            double d18 = i13;
            if (d18 >= dCeil) {
                PointF pointFH = this.f69846h.h();
                this.f69839a.offset(pointFH.x, pointFH.y);
                this.f69839a.close();
                return;
            }
            float f24 = z10 ? fFloatValue2 : fFloatValue3;
            if (fA == f11 || d18 != dCeil - 2.0d) {
                i11 = i13;
                f14 = f13;
            } else {
                i11 = i13;
                f14 = (f19 * f12) / f10;
            }
            if (fA == f11 || d18 != dCeil - 1.0d) {
                d11 = d18;
                f15 = f24;
            } else {
                d11 = d18;
                f15 = fA;
            }
            double d19 = f15;
            float fCos3 = (float) (Math.cos(d17) * d19);
            float f25 = f19;
            float fSin2 = (float) (Math.sin(d17) * d19);
            if (fFloatValue4 == f11 && fFloatValue5 == f11) {
                this.f69839a.lineTo(fCos3, fSin2);
                f18 = fCos3;
                f17 = fSin2;
                f16 = f13;
                d12 = d17;
            } else {
                f16 = f13;
                d12 = d17;
                double dAtan2 = (float) (Math.atan2(f22, f23) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                float f26 = f23;
                float f27 = f22;
                f17 = fSin2;
                double dAtan22 = (float) (Math.atan2(fSin2, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan22);
                float fSin4 = (float) Math.sin(dAtan22);
                float f28 = z10 ? fFloatValue4 : fFloatValue5;
                float f29 = z10 ? fFloatValue5 : fFloatValue4;
                float f30 = z10 ? fFloatValue3 : fFloatValue2;
                float f31 = z10 ? fFloatValue2 : fFloatValue3;
                float f32 = f30 * f28 * f69837p;
                float f33 = fCos4 * f32;
                float f34 = f32 * fSin3;
                float f35 = f31 * f29 * f69837p;
                float f36 = fCos5 * f35;
                float f37 = f35 * fSin4;
                if (i10 != 0) {
                    if (i11 == 0) {
                        f33 *= f12;
                        f34 *= f12;
                    } else if (d11 == dCeil - 1.0d) {
                        f36 *= f12;
                        f37 *= f12;
                    }
                }
                f18 = fCos3;
                this.f69839a.cubicTo(f26 - f33, f27 - f34, fCos3 + f36, f17 + f37, f18, f17);
            }
            d17 = d12 + ((double) f14);
            z10 = !z10;
            i13 = i11 + 1;
            f13 = f16;
            f23 = f18;
            f22 = f17;
            f19 = f25;
        }
    }

    private void j() {
        this.f69853o = false;
        this.f69841c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void d() {
        j();
    }

    @Override // com.airbnb.lottie.animation.content.c
    public void e(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof v) {
                v vVar = (v) cVar;
                if (vVar.j() == s.a.SIMULTANEOUSLY) {
                    this.f69852n.a(vVar);
                    vVar.b(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.model.f
    public <T> void g(T t10, @q0 com.airbnb.lottie.value.j<T> jVar) {
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar;
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar2;
        if (t10 == b1.f69989w) {
            this.f69845g.n(jVar);
            return;
        }
        if (t10 == b1.f69990x) {
            this.f69847i.n(jVar);
            return;
        }
        if (t10 == b1.f69980n) {
            this.f69846h.n(jVar);
            return;
        }
        if (t10 == b1.f69991y && (aVar2 = this.f69848j) != null) {
            aVar2.n(jVar);
            return;
        }
        if (t10 == b1.f69992z) {
            this.f69849k.n(jVar);
            return;
        }
        if (t10 == b1.A && (aVar = this.f69850l) != null) {
            aVar.n(jVar);
        } else if (t10 == b1.B) {
            this.f69851m.n(jVar);
        }
    }

    @Override // com.airbnb.lottie.animation.content.c
    public String getName() {
        return this.f69840b;
    }

    @Override // com.airbnb.lottie.animation.content.n
    public Path getPath() {
        if (this.f69853o) {
            return this.f69839a;
        }
        this.f69839a.reset();
        if (this.f69843e) {
            this.f69853o = true;
            return this.f69839a;
        }
        int i10 = a.f69854a[this.f69842d.ordinal()];
        if (i10 == 1) {
            i();
        } else if (i10 == 2) {
            b();
        }
        this.f69839a.close();
        this.f69852n.b(this.f69839a);
        this.f69853o = true;
        return this.f69839a;
    }

    @Override // com.airbnb.lottie.model.f
    public void h(com.airbnb.lottie.model.e eVar, int i10, List<com.airbnb.lottie.model.e> list, com.airbnb.lottie.model.e eVar2) {
        com.airbnb.lottie.utils.i.m(eVar, i10, list, eVar2, this);
    }
}