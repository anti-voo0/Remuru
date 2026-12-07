package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.b1;
import com.airbnb.lottie.model.content.s;
import com.airbnb.lottie.w0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BaseStrokeContent.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements a.b, k, e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w0 f69750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final com.airbnb.lottie.model.layer.b f69751f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f69753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Paint f69754i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f69755j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Integer> f69756k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<com.airbnb.lottie.animation.keyframe.a<?, Float>> f69757l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f69758m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> f69759n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> f69760o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f69761p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.c f69762q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PathMeasure f69746a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f69747b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f69748c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RectF f69749d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<b> f69752g = new ArrayList();

    /* JADX INFO: compiled from: BaseStrokeContent.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<n> f69763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private final v f69764b;

        private b(@q0 v vVar) {
            this.f69763a = new ArrayList();
            this.f69764b = vVar;
        }
    }

    a(w0 w0Var, com.airbnb.lottie.model.layer.b bVar, Paint.Cap cap, Paint.Join join, float f10, com.airbnb.lottie.model.animatable.d dVar, com.airbnb.lottie.model.animatable.b bVar2, List<com.airbnb.lottie.model.animatable.b> list, com.airbnb.lottie.model.animatable.b bVar3) {
        com.airbnb.lottie.animation.a aVar = new com.airbnb.lottie.animation.a(1);
        this.f69754i = aVar;
        this.f69761p = 0.0f;
        this.f69750e = w0Var;
        this.f69751f = bVar;
        aVar.setStyle(Paint.Style.STROKE);
        aVar.setStrokeCap(cap);
        aVar.setStrokeJoin(join);
        aVar.setStrokeMiter(f10);
        this.f69756k = dVar.a();
        this.f69755j = bVar2.a();
        if (bVar3 == null) {
            this.f69758m = null;
        } else {
            this.f69758m = bVar3.a();
        }
        this.f69757l = new ArrayList(list.size());
        this.f69753h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f69757l.add(list.get(i10).a());
        }
        bVar.i(this.f69756k);
        bVar.i(this.f69755j);
        for (int i11 = 0; i11 < this.f69757l.size(); i11++) {
            bVar.i(this.f69757l.get(i11));
        }
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar2 = this.f69758m;
        if (aVar2 != null) {
            bVar.i(aVar2);
        }
        this.f69756k.a(this);
        this.f69755j.a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f69757l.get(i12).a(this);
        }
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar3 = this.f69758m;
        if (aVar3 != null) {
            aVar3.a(this);
        }
        if (bVar.v() != null) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA = bVar.v().a().a();
            this.f69760o = aVarA;
            aVarA.a(this);
            bVar.i(this.f69760o);
        }
        if (bVar.x() != null) {
            this.f69762q = new com.airbnb.lottie.animation.keyframe.c(this, bVar, bVar.x());
        }
    }

    private void b(Matrix matrix) {
        com.airbnb.lottie.f.b("StrokeContent#applyDashPattern");
        if (this.f69757l.isEmpty()) {
            com.airbnb.lottie.f.c("StrokeContent#applyDashPattern");
            return;
        }
        float fG = com.airbnb.lottie.utils.j.g(matrix);
        for (int i10 = 0; i10 < this.f69757l.size(); i10++) {
            this.f69753h[i10] = this.f69757l.get(i10).h().floatValue();
            if (i10 % 2 == 0) {
                float[] fArr = this.f69753h;
                if (fArr[i10] < 1.0f) {
                    fArr[i10] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f69753h;
                if (fArr2[i10] < 0.1f) {
                    fArr2[i10] = 0.1f;
                }
            }
            float[] fArr3 = this.f69753h;
            fArr3[i10] = fArr3[i10] * fG;
        }
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar = this.f69758m;
        this.f69754i.setPathEffect(new DashPathEffect(this.f69753h, aVar == null ? 0.0f : fG * aVar.h().floatValue()));
        com.airbnb.lottie.f.c("StrokeContent#applyDashPattern");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void i(Canvas canvas, b bVar, Matrix matrix) {
        com.airbnb.lottie.f.b("StrokeContent#applyTrimPath");
        if (bVar.f69764b == null) {
            com.airbnb.lottie.f.c("StrokeContent#applyTrimPath");
            return;
        }
        this.f69747b.reset();
        for (int size = bVar.f69763a.size() - 1; size >= 0; size--) {
            this.f69747b.addPath(((n) bVar.f69763a.get(size)).getPath(), matrix);
        }
        float fFloatValue = bVar.f69764b.i().h().floatValue() / 100.0f;
        float fFloatValue2 = bVar.f69764b.g().h().floatValue() / 100.0f;
        float fFloatValue3 = bVar.f69764b.h().h().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.f69747b, this.f69754i);
            com.airbnb.lottie.f.c("StrokeContent#applyTrimPath");
            return;
        }
        this.f69746a.setPath(this.f69747b, false);
        float length = this.f69746a.getLength();
        while (this.f69746a.nextContour()) {
            length += this.f69746a.getLength();
        }
        float f10 = fFloatValue3 * length;
        float f11 = (fFloatValue * length) + f10;
        float fMin = Math.min((fFloatValue2 * length) + f10, (f11 + length) - 1.0f);
        float f12 = 0.0f;
        for (int size2 = bVar.f69763a.size() - 1; size2 >= 0; size2--) {
            this.f69748c.set(((n) bVar.f69763a.get(size2)).getPath());
            this.f69748c.transform(matrix);
            this.f69746a.setPath(this.f69748c, false);
            float length2 = this.f69746a.getLength();
            if (fMin > length) {
                float f13 = fMin - length;
                if (f13 >= f12 + length2 || f12 >= f13) {
                    float f14 = f12 + length2;
                    if (f14 >= f11 && f12 <= fMin) {
                        if (f14 > fMin || f11 >= f12) {
                            com.airbnb.lottie.utils.j.a(this.f69748c, f11 < f12 ? 0.0f : (f11 - f12) / length2, fMin > f14 ? 1.0f : (fMin - f12) / length2, 0.0f);
                            canvas.drawPath(this.f69748c, this.f69754i);
                        } else {
                            canvas.drawPath(this.f69748c, this.f69754i);
                        }
                    }
                } else {
                    com.airbnb.lottie.utils.j.a(this.f69748c, f11 > length ? (f11 - length) / length2 : 0.0f, Math.min(f13 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f69748c, this.f69754i);
                }
            }
            f12 += length2;
        }
        com.airbnb.lottie.f.c("StrokeContent#applyTrimPath");
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void a(RectF rectF, Matrix matrix, boolean z10) {
        com.airbnb.lottie.f.b("StrokeContent#getBounds");
        this.f69747b.reset();
        for (int i10 = 0; i10 < this.f69752g.size(); i10++) {
            b bVar = this.f69752g.get(i10);
            for (int i11 = 0; i11 < bVar.f69763a.size(); i11++) {
                this.f69747b.addPath(((n) bVar.f69763a.get(i11)).getPath(), matrix);
            }
        }
        this.f69747b.computeBounds(this.f69749d, false);
        float fP = ((com.airbnb.lottie.animation.keyframe.d) this.f69755j).p();
        RectF rectF2 = this.f69749d;
        float f10 = fP / 2.0f;
        rectF2.set(rectF2.left - f10, rectF2.top - f10, rectF2.right + f10, rectF2.bottom + f10);
        rectF.set(this.f69749d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.airbnb.lottie.f.c("StrokeContent#getBounds");
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void c(Canvas canvas, Matrix matrix, int i10) {
        com.airbnb.lottie.f.b("StrokeContent#draw");
        if (com.airbnb.lottie.utils.j.h(matrix)) {
            com.airbnb.lottie.f.c("StrokeContent#draw");
            return;
        }
        this.f69754i.setAlpha(com.airbnb.lottie.utils.i.d((int) ((((i10 / 255.0f) * ((com.airbnb.lottie.animation.keyframe.f) this.f69756k).p()) / 100.0f) * 255.0f), 0, 255));
        this.f69754i.setStrokeWidth(com.airbnb.lottie.utils.j.g(matrix) * ((com.airbnb.lottie.animation.keyframe.d) this.f69755j).p());
        if (this.f69754i.getStrokeWidth() <= 0.0f) {
            com.airbnb.lottie.f.c("StrokeContent#draw");
            return;
        }
        b(matrix);
        com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar = this.f69759n;
        if (aVar != null) {
            this.f69754i.setColorFilter(aVar.h());
        }
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar2 = this.f69760o;
        if (aVar2 != null) {
            float fFloatValue = aVar2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f69754i.setMaskFilter(null);
            } else if (fFloatValue != this.f69761p) {
                this.f69754i.setMaskFilter(this.f69751f.w(fFloatValue));
            }
            this.f69761p = fFloatValue;
        }
        com.airbnb.lottie.animation.keyframe.c cVar = this.f69762q;
        if (cVar != null) {
            cVar.a(this.f69754i);
        }
        for (int i11 = 0; i11 < this.f69752g.size(); i11++) {
            b bVar = this.f69752g.get(i11);
            if (bVar.f69764b != null) {
                i(canvas, bVar, matrix);
            } else {
                com.airbnb.lottie.f.b("StrokeContent#buildPath");
                this.f69747b.reset();
                for (int size = bVar.f69763a.size() - 1; size >= 0; size--) {
                    this.f69747b.addPath(((n) bVar.f69763a.get(size)).getPath(), matrix);
                }
                com.airbnb.lottie.f.c("StrokeContent#buildPath");
                com.airbnb.lottie.f.b("StrokeContent#drawPath");
                canvas.drawPath(this.f69747b, this.f69754i);
                com.airbnb.lottie.f.c("StrokeContent#drawPath");
            }
        }
        com.airbnb.lottie.f.c("StrokeContent#draw");
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void d() {
        this.f69750e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // com.airbnb.lottie.animation.content.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(List<c> list, List<c> list2) {
        v vVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof v) {
                v vVar2 = (v) cVar;
                if (vVar2.j() == s.a.INDIVIDUALLY) {
                    vVar = vVar2;
                }
            }
        }
        if (vVar != null) {
            vVar.b(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            c cVar2 = list2.get(size2);
            if (cVar2 instanceof v) {
                v vVar3 = (v) cVar2;
                if (vVar3.j() == s.a.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.f69752g.add(bVar);
                    }
                    bVar = new b(vVar3);
                    vVar3.b(this);
                } else if (cVar2 instanceof n) {
                    if (bVar == null) {
                        bVar = new b(vVar);
                    }
                    bVar.f69763a.add((n) cVar2);
                }
            }
        }
        if (bVar != null) {
            this.f69752g.add(bVar);
        }
    }

    @Override // com.airbnb.lottie.model.f
    @androidx.annotation.i
    public <T> void g(T t10, @q0 com.airbnb.lottie.value.j<T> jVar) {
        com.airbnb.lottie.animation.keyframe.c cVar;
        com.airbnb.lottie.animation.keyframe.c cVar2;
        com.airbnb.lottie.animation.keyframe.c cVar3;
        com.airbnb.lottie.animation.keyframe.c cVar4;
        com.airbnb.lottie.animation.keyframe.c cVar5;
        if (t10 == b1.f69970d) {
            this.f69756k.n(jVar);
            return;
        }
        if (t10 == b1.f69985s) {
            this.f69755j.n(jVar);
            return;
        }
        if (t10 == b1.K) {
            com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar = this.f69759n;
            if (aVar != null) {
                this.f69751f.F(aVar);
            }
            if (jVar == null) {
                this.f69759n = null;
                return;
            }
            com.airbnb.lottie.animation.keyframe.q qVar = new com.airbnb.lottie.animation.keyframe.q(jVar, null);
            this.f69759n = qVar;
            qVar.a(this);
            this.f69751f.i(this.f69759n);
            return;
        }
        if (t10 == b1.f69976j) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar2 = this.f69760o;
            if (aVar2 != null) {
                aVar2.n(jVar);
                return;
            }
            com.airbnb.lottie.animation.keyframe.q qVar2 = new com.airbnb.lottie.animation.keyframe.q(jVar, null);
            this.f69760o = qVar2;
            qVar2.a(this);
            this.f69751f.i(this.f69760o);
            return;
        }
        if (t10 == b1.f69971e && (cVar5 = this.f69762q) != null) {
            cVar5.b(jVar);
            return;
        }
        if (t10 == b1.G && (cVar4 = this.f69762q) != null) {
            cVar4.f(jVar);
            return;
        }
        if (t10 == b1.H && (cVar3 = this.f69762q) != null) {
            cVar3.c(jVar);
            return;
        }
        if (t10 == b1.I && (cVar2 = this.f69762q) != null) {
            cVar2.e(jVar);
        } else {
            if (t10 != b1.J || (cVar = this.f69762q) == null) {
                return;
            }
            cVar.g(jVar);
        }
    }

    @Override // com.airbnb.lottie.model.f
    public void h(com.airbnb.lottie.model.e eVar, int i10, List<com.airbnb.lottie.model.e> list, com.airbnb.lottie.model.e eVar2) {
        com.airbnb.lottie.utils.i.m(eVar, i10, list, eVar2, this);
    }
}