package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.b1;
import com.airbnb.lottie.w0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: RepeaterContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class q implements e, n, j, a.b, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f69866a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f69867b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w0 f69868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.model.layer.b f69869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f69870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f69871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<Float, Float> f69872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<Float, Float> f69873h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.p f69874i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f69875j;

    public q(w0 w0Var, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.l lVar) {
        this.f69868c = w0Var;
        this.f69869d = bVar;
        this.f69870e = lVar.c();
        this.f69871f = lVar.f();
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA = lVar.b().a();
        this.f69872g = aVarA;
        bVar.i(aVarA);
        aVarA.a(this);
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA2 = lVar.d().a();
        this.f69873h = aVarA2;
        bVar.i(aVarA2);
        aVarA2.a(this);
        com.airbnb.lottie.animation.keyframe.p pVarB = lVar.e().b();
        this.f69874i = pVarB;
        pVarB.a(bVar);
        pVarB.b(this);
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void a(RectF rectF, Matrix matrix, boolean z10) {
        this.f69875j.a(rectF, matrix, z10);
    }

    @Override // com.airbnb.lottie.animation.content.j
    public void b(ListIterator<c> listIterator) {
        if (this.f69875j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f69875j = new d(this.f69868c, this.f69869d, "Repeater", this.f69871f, arrayList, null);
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void c(Canvas canvas, Matrix matrix, int i10) {
        float fFloatValue = this.f69872g.h().floatValue();
        float fFloatValue2 = this.f69873h.h().floatValue();
        float fFloatValue3 = this.f69874i.i().h().floatValue() / 100.0f;
        float fFloatValue4 = this.f69874i.e().h().floatValue() / 100.0f;
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            this.f69866a.set(matrix);
            float f10 = i11;
            this.f69866a.preConcat(this.f69874i.g(f10 + fFloatValue2));
            this.f69875j.c(canvas, this.f69866a, (int) (com.airbnb.lottie.utils.i.k(fFloatValue3, fFloatValue4, f10 / fFloatValue) * i10));
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void d() {
        this.f69868c.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.c
    public void e(List<c> list, List<c> list2) {
        this.f69875j.e(list, list2);
    }

    @Override // com.airbnb.lottie.model.f
    public <T> void g(T t10, @q0 com.airbnb.lottie.value.j<T> jVar) {
        if (this.f69874i.c(t10, jVar)) {
            return;
        }
        if (t10 == b1.f69987u) {
            this.f69872g.n(jVar);
        } else if (t10 == b1.f69988v) {
            this.f69873h.n(jVar);
        }
    }

    @Override // com.airbnb.lottie.animation.content.c
    public String getName() {
        return this.f69870e;
    }

    @Override // com.airbnb.lottie.animation.content.n
    public Path getPath() {
        Path path = this.f69875j.getPath();
        this.f69867b.reset();
        float fFloatValue = this.f69872g.h().floatValue();
        float fFloatValue2 = this.f69873h.h().floatValue();
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            this.f69866a.set(this.f69874i.g(i10 + fFloatValue2));
            this.f69867b.addPath(path, this.f69866a);
        }
        return this.f69867b;
    }

    @Override // com.airbnb.lottie.model.f
    public void h(com.airbnb.lottie.model.e eVar, int i10, List<com.airbnb.lottie.model.e> list, com.airbnb.lottie.model.e eVar2) {
        com.airbnb.lottie.utils.i.m(eVar, i10, list, eVar2, this);
        for (int i11 = 0; i11 < this.f69875j.j().size(); i11++) {
            c cVar = (c) this.f69875j.j().get(i11);
            if (cVar instanceof k) {
                com.airbnb.lottie.utils.i.m(eVar, i10, list, eVar2, (k) cVar);
            }
        }
    }
}