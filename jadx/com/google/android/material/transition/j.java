package com.google.android.material.transition;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import com.google.android.material.transition.l;

/* JADX INFO: compiled from: MaskEvaluator.java */
/* JADX INFO: loaded from: classes4.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f81527a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f81528b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f81529c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.shape.s f81530d = com.google.android.material.shape.s.l();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.material.shape.r f81531e;

    j() {
    }

    void a(Canvas canvas) {
        canvas.clipPath(this.f81527a);
    }

    void b(float f10, com.google.android.material.shape.r rVar, com.google.android.material.shape.r rVar2, RectF rectF, RectF rectF2, RectF rectF3, l.e eVar) {
        com.google.android.material.shape.r rVarP = v.p(rVar, rVar2, rectF, rectF3, eVar.d(), eVar.c(), f10);
        this.f81531e = rVarP;
        this.f81530d.d(rVarP, 1.0f, rectF2, this.f81528b);
        this.f81530d.d(this.f81531e, 1.0f, rectF3, this.f81529c);
        this.f81527a.op(this.f81528b, this.f81529c, Path.Op.UNION);
    }

    com.google.android.material.shape.r c() {
        return this.f81531e;
    }

    Path d() {
        return this.f81527a;
    }
}