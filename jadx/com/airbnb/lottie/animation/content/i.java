package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.q0;
import androidx.collection.i1;
import com.airbnb.lottie.b1;
import com.airbnb.lottie.w0;

/* JADX INFO: compiled from: GradientStrokeContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends a {
    private static final int C = 32;
    private final com.airbnb.lottie.animation.keyframe.a<PointF, PointF> A;

    @q0
    private com.airbnb.lottie.animation.keyframe.q B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f69821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f69822s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final i1<LinearGradient> f69823t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final i1<RadialGradient> f69824u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final RectF f69825v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.airbnb.lottie.model.content.g f69826w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f69827x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<com.airbnb.lottie.model.content.d, com.airbnb.lottie.model.content.d> f69828y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<PointF, PointF> f69829z;

    public i(w0 w0Var, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.f fVar) {
        super(w0Var, bVar, fVar.b().b(), fVar.g().b(), fVar.i(), fVar.k(), fVar.m(), fVar.h(), fVar.c());
        this.f69823t = new i1<>();
        this.f69824u = new i1<>();
        this.f69825v = new RectF();
        this.f69821r = fVar.j();
        this.f69826w = fVar.f();
        this.f69822s = fVar.n();
        this.f69827x = (int) (w0Var.S().d() / 32.0f);
        com.airbnb.lottie.animation.keyframe.a<com.airbnb.lottie.model.content.d, com.airbnb.lottie.model.content.d> aVarA = fVar.e().a();
        this.f69828y = aVarA;
        aVarA.a(this);
        bVar.i(aVarA);
        com.airbnb.lottie.animation.keyframe.a<PointF, PointF> aVarA2 = fVar.l().a();
        this.f69829z = aVarA2;
        aVarA2.a(this);
        bVar.i(aVarA2);
        com.airbnb.lottie.animation.keyframe.a<PointF, PointF> aVarA3 = fVar.d().a();
        this.A = aVarA3;
        aVarA3.a(this);
        bVar.i(aVarA3);
    }

    private int[] j(int[] iArr) {
        com.airbnb.lottie.animation.keyframe.q qVar = this.B;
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

    private int k() {
        int iRound = Math.round(this.f69829z.f() * this.f69827x);
        int iRound2 = Math.round(this.A.f() * this.f69827x);
        int iRound3 = Math.round(this.f69828y.f() * this.f69827x);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    private LinearGradient l() {
        long jK = k();
        LinearGradient linearGradient = (LinearGradient) this.f69823t.g(jK);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFH = this.f69829z.h();
        PointF pointFH2 = this.A.h();
        com.airbnb.lottie.model.content.d dVarH = this.f69828y.h();
        LinearGradient linearGradient2 = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, j(dVarH.c()), dVarH.d(), Shader.TileMode.CLAMP);
        this.f69823t.m(jK, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient m() {
        long jK = k();
        RadialGradient radialGradient = (RadialGradient) this.f69824u.g(jK);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFH = this.f69829z.h();
        PointF pointFH2 = this.A.h();
        com.airbnb.lottie.model.content.d dVarH = this.f69828y.h();
        int[] iArrJ = j(dVarH.c());
        float[] fArrD = dVarH.d();
        RadialGradient radialGradient2 = new RadialGradient(pointFH.x, pointFH.y, (float) Math.hypot(pointFH2.x - r7, pointFH2.y - r8), iArrJ, fArrD, Shader.TileMode.CLAMP);
        this.f69824u.m(jK, radialGradient2);
        return radialGradient2;
    }

    @Override // com.airbnb.lottie.animation.content.a, com.airbnb.lottie.animation.content.e
    public void c(Canvas canvas, Matrix matrix, int i10) {
        if (this.f69822s) {
            return;
        }
        a(this.f69825v, matrix, false);
        Shader shaderL = this.f69826w == com.airbnb.lottie.model.content.g.LINEAR ? l() : m();
        shaderL.setLocalMatrix(matrix);
        this.f69754i.setShader(shaderL);
        super.c(canvas, matrix, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.animation.content.a, com.airbnb.lottie.model.f
    public <T> void g(T t10, @q0 com.airbnb.lottie.value.j<T> jVar) {
        super.g(t10, jVar);
        if (t10 == b1.L) {
            com.airbnb.lottie.animation.keyframe.q qVar = this.B;
            if (qVar != null) {
                this.f69751f.F(qVar);
            }
            if (jVar == null) {
                this.B = null;
                return;
            }
            com.airbnb.lottie.animation.keyframe.q qVar2 = new com.airbnb.lottie.animation.keyframe.q(jVar, null);
            this.B = qVar2;
            qVar2.a(this);
            this.f69751f.i(this.B);
        }
    }

    @Override // com.airbnb.lottie.animation.content.c
    public String getName() {
        return this.f69821r;
    }
}