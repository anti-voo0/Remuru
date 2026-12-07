package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.b1;
import com.airbnb.lottie.model.content.s;
import com.airbnb.lottie.w0;
import java.util.List;

/* JADX INFO: compiled from: RectangleContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class p implements a.b, k, n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f69857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f69858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w0 f69859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, PointF> f69860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, PointF> f69861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<?, Float> f69862h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f69865k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f69855a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f69856b = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f69863i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> f69864j = null;

    public p(w0 w0Var, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.k kVar) {
        this.f69857c = kVar.c();
        this.f69858d = kVar.f();
        this.f69859e = w0Var;
        com.airbnb.lottie.animation.keyframe.a<PointF, PointF> aVarA = kVar.d().a();
        this.f69860f = aVarA;
        com.airbnb.lottie.animation.keyframe.a<PointF, PointF> aVarA2 = kVar.e().a();
        this.f69861g = aVarA2;
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA3 = kVar.b().a();
        this.f69862h = aVarA3;
        bVar.i(aVarA);
        bVar.i(aVarA2);
        bVar.i(aVarA3);
        aVarA.a(this);
        aVarA2.a(this);
        aVarA3.a(this);
    }

    private void b() {
        this.f69865k = false;
        this.f69859e.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void d() {
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // com.airbnb.lottie.animation.content.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof v) {
                v vVar = (v) cVar;
                if (vVar.j() == s.a.SIMULTANEOUSLY) {
                    this.f69863i.a(vVar);
                    vVar.b(this);
                } else if (cVar instanceof r) {
                    this.f69864j = ((r) cVar).h();
                }
            }
        }
    }

    @Override // com.airbnb.lottie.model.f
    public <T> void g(T t10, @q0 com.airbnb.lottie.value.j<T> jVar) {
        if (t10 == b1.f69978l) {
            this.f69861g.n(jVar);
        } else if (t10 == b1.f69980n) {
            this.f69860f.n(jVar);
        } else if (t10 == b1.f69979m) {
            this.f69862h.n(jVar);
        }
    }

    @Override // com.airbnb.lottie.animation.content.c
    public String getName() {
        return this.f69857c;
    }

    @Override // com.airbnb.lottie.animation.content.n
    public Path getPath() {
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar;
        if (this.f69865k) {
            return this.f69855a;
        }
        this.f69855a.reset();
        if (this.f69858d) {
            this.f69865k = true;
            return this.f69855a;
        }
        PointF pointFH = this.f69861g.h();
        float f10 = pointFH.x / 2.0f;
        float f11 = pointFH.y / 2.0f;
        com.airbnb.lottie.animation.keyframe.a<?, Float> aVar2 = this.f69862h;
        float fP = aVar2 == null ? 0.0f : ((com.airbnb.lottie.animation.keyframe.d) aVar2).p();
        if (fP == 0.0f && (aVar = this.f69864j) != null) {
            fP = Math.min(aVar.h().floatValue(), Math.min(f10, f11));
        }
        float fMin = Math.min(f10, f11);
        if (fP > fMin) {
            fP = fMin;
        }
        PointF pointFH2 = this.f69860f.h();
        this.f69855a.moveTo(pointFH2.x + f10, (pointFH2.y - f11) + fP);
        this.f69855a.lineTo(pointFH2.x + f10, (pointFH2.y + f11) - fP);
        if (fP > 0.0f) {
            RectF rectF = this.f69856b;
            float f12 = pointFH2.x;
            float f13 = fP * 2.0f;
            float f14 = pointFH2.y;
            rectF.set((f12 + f10) - f13, (f14 + f11) - f13, f12 + f10, f14 + f11);
            this.f69855a.arcTo(this.f69856b, 0.0f, 90.0f, false);
        }
        this.f69855a.lineTo((pointFH2.x - f10) + fP, pointFH2.y + f11);
        if (fP > 0.0f) {
            RectF rectF2 = this.f69856b;
            float f15 = pointFH2.x;
            float f16 = pointFH2.y;
            float f17 = fP * 2.0f;
            rectF2.set(f15 - f10, (f16 + f11) - f17, (f15 - f10) + f17, f16 + f11);
            this.f69855a.arcTo(this.f69856b, 90.0f, 90.0f, false);
        }
        this.f69855a.lineTo(pointFH2.x - f10, (pointFH2.y - f11) + fP);
        if (fP > 0.0f) {
            RectF rectF3 = this.f69856b;
            float f18 = pointFH2.x;
            float f19 = pointFH2.y;
            float f20 = fP * 2.0f;
            rectF3.set(f18 - f10, f19 - f11, (f18 - f10) + f20, (f19 - f11) + f20);
            this.f69855a.arcTo(this.f69856b, 180.0f, 90.0f, false);
        }
        this.f69855a.lineTo((pointFH2.x + f10) - fP, pointFH2.y - f11);
        if (fP > 0.0f) {
            RectF rectF4 = this.f69856b;
            float f21 = pointFH2.x;
            float f22 = fP * 2.0f;
            float f23 = pointFH2.y;
            rectF4.set((f21 + f10) - f22, f23 - f11, f21 + f10, (f23 - f11) + f22);
            this.f69855a.arcTo(this.f69856b, 270.0f, 90.0f, false);
        }
        this.f69855a.close();
        this.f69863i.b(this.f69855a);
        this.f69865k = true;
        return this.f69855a;
    }

    @Override // com.airbnb.lottie.model.f
    public void h(com.airbnb.lottie.model.e eVar, int i10, List<com.airbnb.lottie.model.e> list, com.airbnb.lottie.model.e eVar2) {
        com.airbnb.lottie.utils.i.m(eVar, i10, list, eVar2, this);
    }
}