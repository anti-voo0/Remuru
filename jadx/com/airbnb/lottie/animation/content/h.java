package com.airbnb.lottie.animation.content;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.collection.i1;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.b1;
import com.airbnb.lottie.w0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: GradientFillContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class h implements e, a.b, k {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f69799v = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final String f69800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f69801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.model.layer.b f69802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i1<LinearGradient> f69803d = new i1<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i1<RadialGradient> f69804e = new i1<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f69805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f69806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final RectF f69807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<n> f69808i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.airbnb.lottie.model.content.g f69809j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<com.airbnb.lottie.model.content.d, com.airbnb.lottie.model.content.d> f69810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<Integer, Integer> f69811l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<PointF, PointF> f69812m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<PointF, PointF> f69813n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> f69814o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.q f69815p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final w0 f69816q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f69817r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> f69818s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    float f69819t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.c f69820u;

    public h(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.e eVar) {
        Path path = new Path();
        this.f69805f = path;
        this.f69806g = new com.airbnb.lottie.animation.a(1);
        this.f69807h = new RectF();
        this.f69808i = new ArrayList();
        this.f69819t = 0.0f;
        this.f69802c = bVar;
        this.f69800a = eVar.f();
        this.f69801b = eVar.i();
        this.f69816q = w0Var;
        this.f69809j = eVar.e();
        path.setFillType(eVar.c());
        this.f69817r = (int) (kVar.d() / 32.0f);
        com.airbnb.lottie.animation.keyframe.a<com.airbnb.lottie.model.content.d, com.airbnb.lottie.model.content.d> aVarA = eVar.d().a();
        this.f69810k = aVarA;
        aVarA.a(this);
        bVar.i(aVarA);
        com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVarA2 = eVar.g().a();
        this.f69811l = aVarA2;
        aVarA2.a(this);
        bVar.i(aVarA2);
        com.airbnb.lottie.animation.keyframe.a<PointF, PointF> aVarA3 = eVar.h().a();
        this.f69812m = aVarA3;
        aVarA3.a(this);
        bVar.i(aVarA3);
        com.airbnb.lottie.animation.keyframe.a<PointF, PointF> aVarA4 = eVar.b().a();
        this.f69813n = aVarA4;
        aVarA4.a(this);
        bVar.i(aVarA4);
        if (bVar.v() != null) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA5 = bVar.v().a().a();
            this.f69818s = aVarA5;
            aVarA5.a(this);
            bVar.i(this.f69818s);
        }
        if (bVar.x() != null) {
            this.f69820u = new com.airbnb.lottie.animation.keyframe.c(this, bVar, bVar.x());
        }
    }

    private int[] b(int[] iArr) {
        com.airbnb.lottie.animation.keyframe.q qVar = this.f69815p;
        if (qVar != null) {
            Integer[] numArr = (Integer[]) qVar.h();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    private int i() {
        int iRound = Math.round(this.f69812m.f() * this.f69817r);
        int iRound2 = Math.round(this.f69813n.f() * this.f69817r);
        int iRound3 = Math.round(this.f69810k.f() * this.f69817r);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    private LinearGradient j() {
        long jI = i();
        LinearGradient linearGradient = (LinearGradient) this.f69803d.g(jI);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFH = this.f69812m.h();
        PointF pointFH2 = this.f69813n.h();
        com.airbnb.lottie.model.content.d dVarH = this.f69810k.h();
        LinearGradient linearGradient2 = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, b(dVarH.c()), dVarH.d(), Shader.TileMode.CLAMP);
        this.f69803d.m(jI, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient k() {
        long jI = i();
        RadialGradient radialGradient = (RadialGradient) this.f69804e.g(jI);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFH = this.f69812m.h();
        PointF pointFH2 = this.f69813n.h();
        com.airbnb.lottie.model.content.d dVarH = this.f69810k.h();
        int[] iArrB = b(dVarH.c());
        float[] fArrD = dVarH.d();
        float f10 = pointFH.x;
        float f11 = pointFH.y;
        float fHypot = (float) Math.hypot(pointFH2.x - f10, pointFH2.y - f11);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f10, f11, fHypot, iArrB, fArrD, Shader.TileMode.CLAMP);
        this.f69804e.m(jI, radialGradient2);
        return radialGradient2;
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void a(RectF rectF, Matrix matrix, boolean z10) {
        this.f69805f.reset();
        for (int i10 = 0; i10 < this.f69808i.size(); i10++) {
            this.f69805f.addPath(this.f69808i.get(i10).getPath(), matrix);
        }
        this.f69805f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void c(Canvas canvas, Matrix matrix, int i10) {
        if (this.f69801b) {
            return;
        }
        com.airbnb.lottie.f.b("GradientFillContent#draw");
        this.f69805f.reset();
        for (int i11 = 0; i11 < this.f69808i.size(); i11++) {
            this.f69805f.addPath(this.f69808i.get(i11).getPath(), matrix);
        }
        this.f69805f.computeBounds(this.f69807h, false);
        Shader shaderJ = this.f69809j == com.airbnb.lottie.model.content.g.LINEAR ? j() : k();
        shaderJ.setLocalMatrix(matrix);
        this.f69806g.setShader(shaderJ);
        com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar = this.f69814o;
        if (aVar != null) {
            this.f69806g.setColorFilter(aVar.h());
        }
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar2 = this.f69818s;
        if (aVar2 != null) {
            float fFloatValue = aVar2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f69806g.setMaskFilter(null);
            } else if (fFloatValue != this.f69819t) {
                this.f69806g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f69819t = fFloatValue;
        }
        com.airbnb.lottie.animation.keyframe.c cVar = this.f69820u;
        if (cVar != null) {
            cVar.a(this.f69806g);
        }
        this.f69806g.setAlpha(com.airbnb.lottie.utils.i.d((int) ((((i10 / 255.0f) * this.f69811l.h().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f69805f, this.f69806g);
        com.airbnb.lottie.f.c("GradientFillContent#draw");
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void d() {
        this.f69816q.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.c
    public void e(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            c cVar = list2.get(i10);
            if (cVar instanceof n) {
                this.f69808i.add((n) cVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.model.f
    public <T> void g(T t10, @q0 com.airbnb.lottie.value.j<T> jVar) {
        com.airbnb.lottie.animation.keyframe.c cVar;
        com.airbnb.lottie.animation.keyframe.c cVar2;
        com.airbnb.lottie.animation.keyframe.c cVar3;
        com.airbnb.lottie.animation.keyframe.c cVar4;
        com.airbnb.lottie.animation.keyframe.c cVar5;
        if (t10 == b1.f69970d) {
            this.f69811l.n(jVar);
            return;
        }
        if (t10 == b1.K) {
            com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar = this.f69814o;
            if (aVar != null) {
                this.f69802c.F(aVar);
            }
            if (jVar == null) {
                this.f69814o = null;
                return;
            }
            com.airbnb.lottie.animation.keyframe.q qVar = new com.airbnb.lottie.animation.keyframe.q(jVar, null);
            this.f69814o = qVar;
            qVar.a(this);
            this.f69802c.i(this.f69814o);
            return;
        }
        if (t10 == b1.L) {
            com.airbnb.lottie.animation.keyframe.q qVar2 = this.f69815p;
            if (qVar2 != null) {
                this.f69802c.F(qVar2);
            }
            if (jVar == null) {
                this.f69815p = null;
                return;
            }
            this.f69803d.b();
            this.f69804e.b();
            com.airbnb.lottie.animation.keyframe.q qVar3 = new com.airbnb.lottie.animation.keyframe.q(jVar, null);
            this.f69815p = qVar3;
            qVar3.a(this);
            this.f69802c.i(this.f69815p);
            return;
        }
        if (t10 == b1.f69976j) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar2 = this.f69818s;
            if (aVar2 != null) {
                aVar2.n(jVar);
                return;
            }
            com.airbnb.lottie.animation.keyframe.q qVar4 = new com.airbnb.lottie.animation.keyframe.q(jVar, null);
            this.f69818s = qVar4;
            qVar4.a(this);
            this.f69802c.i(this.f69818s);
            return;
        }
        if (t10 == b1.f69971e && (cVar5 = this.f69820u) != null) {
            cVar5.b(jVar);
            return;
        }
        if (t10 == b1.G && (cVar4 = this.f69820u) != null) {
            cVar4.f(jVar);
            return;
        }
        if (t10 == b1.H && (cVar3 = this.f69820u) != null) {
            cVar3.c(jVar);
            return;
        }
        if (t10 == b1.I && (cVar2 = this.f69820u) != null) {
            cVar2.e(jVar);
        } else {
            if (t10 != b1.J || (cVar = this.f69820u) == null) {
                return;
            }
            cVar.g(jVar);
        }
    }

    @Override // com.airbnb.lottie.animation.content.c
    public String getName() {
        return this.f69800a;
    }

    @Override // com.airbnb.lottie.model.f
    public void h(com.airbnb.lottie.model.e eVar, int i10, List<com.airbnb.lottie.model.e> list, com.airbnb.lottie.model.e eVar2) {
        com.airbnb.lottie.utils.i.m(eVar, i10, list, eVar2, this);
    }
}