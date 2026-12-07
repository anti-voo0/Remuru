package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.b1;
import com.airbnb.lottie.w0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FillContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class g implements e, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f69786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f69787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.model.layer.b f69788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f69789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f69790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<n> f69791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<Integer, Integer> f69792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<Integer, Integer> f69793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> f69794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final w0 f69795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> f69796k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f69797l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.c f69798m;

    public g(w0 w0Var, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.o oVar) {
        Path path = new Path();
        this.f69786a = path;
        this.f69787b = new com.airbnb.lottie.animation.a(1);
        this.f69791f = new ArrayList();
        this.f69788c = bVar;
        this.f69789d = oVar.d();
        this.f69790e = oVar.f();
        this.f69795j = w0Var;
        if (bVar.v() != null) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA = bVar.v().a().a();
            this.f69796k = aVarA;
            aVarA.a(this);
            bVar.i(this.f69796k);
        }
        if (bVar.x() != null) {
            this.f69798m = new com.airbnb.lottie.animation.keyframe.c(this, bVar, bVar.x());
        }
        if (oVar.b() == null || oVar.e() == null) {
            this.f69792g = null;
            this.f69793h = null;
            return;
        }
        path.setFillType(oVar.c());
        com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVarA2 = oVar.b().a();
        this.f69792g = aVarA2;
        aVarA2.a(this);
        bVar.i(aVarA2);
        com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVarA3 = oVar.e().a();
        this.f69793h = aVarA3;
        aVarA3.a(this);
        bVar.i(aVarA3);
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void a(RectF rectF, Matrix matrix, boolean z10) {
        this.f69786a.reset();
        for (int i10 = 0; i10 < this.f69791f.size(); i10++) {
            this.f69786a.addPath(this.f69791f.get(i10).getPath(), matrix);
        }
        this.f69786a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void c(Canvas canvas, Matrix matrix, int i10) {
        if (this.f69790e) {
            return;
        }
        com.airbnb.lottie.f.b("FillContent#draw");
        this.f69787b.setColor((com.airbnb.lottie.utils.i.d((int) ((((i10 / 255.0f) * this.f69793h.h().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((com.airbnb.lottie.animation.keyframe.b) this.f69792g).p() & 16777215));
        com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar = this.f69794i;
        if (aVar != null) {
            this.f69787b.setColorFilter(aVar.h());
        }
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar2 = this.f69796k;
        if (aVar2 != null) {
            float fFloatValue = aVar2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f69787b.setMaskFilter(null);
            } else if (fFloatValue != this.f69797l) {
                this.f69787b.setMaskFilter(this.f69788c.w(fFloatValue));
            }
            this.f69797l = fFloatValue;
        }
        com.airbnb.lottie.animation.keyframe.c cVar = this.f69798m;
        if (cVar != null) {
            cVar.a(this.f69787b);
        }
        this.f69786a.reset();
        for (int i11 = 0; i11 < this.f69791f.size(); i11++) {
            this.f69786a.addPath(this.f69791f.get(i11).getPath(), matrix);
        }
        canvas.drawPath(this.f69786a, this.f69787b);
        com.airbnb.lottie.f.c("FillContent#draw");
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void d() {
        this.f69795j.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.c
    public void e(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            c cVar = list2.get(i10);
            if (cVar instanceof n) {
                this.f69791f.add((n) cVar);
            }
        }
    }

    @Override // com.airbnb.lottie.model.f
    public <T> void g(T t10, @q0 com.airbnb.lottie.value.j<T> jVar) {
        com.airbnb.lottie.animation.keyframe.c cVar;
        com.airbnb.lottie.animation.keyframe.c cVar2;
        com.airbnb.lottie.animation.keyframe.c cVar3;
        com.airbnb.lottie.animation.keyframe.c cVar4;
        com.airbnb.lottie.animation.keyframe.c cVar5;
        if (t10 == b1.f69967a) {
            this.f69792g.n(jVar);
            return;
        }
        if (t10 == b1.f69970d) {
            this.f69793h.n(jVar);
            return;
        }
        if (t10 == b1.K) {
            com.airbnb.lottie.animation.keyframe.a<ColorFilter, ColorFilter> aVar = this.f69794i;
            if (aVar != null) {
                this.f69788c.F(aVar);
            }
            if (jVar == null) {
                this.f69794i = null;
                return;
            }
            com.airbnb.lottie.animation.keyframe.q qVar = new com.airbnb.lottie.animation.keyframe.q(jVar, null);
            this.f69794i = qVar;
            qVar.a(this);
            this.f69788c.i(this.f69794i);
            return;
        }
        if (t10 == b1.f69976j) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar2 = this.f69796k;
            if (aVar2 != null) {
                aVar2.n(jVar);
                return;
            }
            com.airbnb.lottie.animation.keyframe.q qVar2 = new com.airbnb.lottie.animation.keyframe.q(jVar, null);
            this.f69796k = qVar2;
            qVar2.a(this);
            this.f69788c.i(this.f69796k);
            return;
        }
        if (t10 == b1.f69971e && (cVar5 = this.f69798m) != null) {
            cVar5.b(jVar);
            return;
        }
        if (t10 == b1.G && (cVar4 = this.f69798m) != null) {
            cVar4.f(jVar);
            return;
        }
        if (t10 == b1.H && (cVar3 = this.f69798m) != null) {
            cVar3.c(jVar);
            return;
        }
        if (t10 == b1.I && (cVar2 = this.f69798m) != null) {
            cVar2.e(jVar);
        } else {
            if (t10 != b1.J || (cVar = this.f69798m) == null) {
                return;
            }
            cVar.g(jVar);
        }
    }

    @Override // com.airbnb.lottie.animation.content.c
    public String getName() {
        return this.f69789d;
    }

    @Override // com.airbnb.lottie.model.f
    public void h(com.airbnb.lottie.model.e eVar, int i10, List<com.airbnb.lottie.model.e> list, com.airbnb.lottie.model.e eVar2) {
        com.airbnb.lottie.utils.i.m(eVar, i10, list, eVar2, this);
    }
}