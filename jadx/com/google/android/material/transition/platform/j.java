package com.google.android.material.transition.platform;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.x0;
import com.google.android.material.transition.platform.l;

/* JADX INFO: compiled from: MaskEvaluator.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(21)
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f81628a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f81629b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f81630c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.shape.s f81631d = com.google.android.material.shape.s.l();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.material.shape.r f81632e;

    j() {
    }

    void a(Canvas canvas) {
        canvas.clipPath(this.f81628a);
    }

    void b(float f10, com.google.android.material.shape.r rVar, com.google.android.material.shape.r rVar2, RectF rectF, RectF rectF2, RectF rectF3, l.e eVar) {
        com.google.android.material.shape.r rVarP = w.p(rVar, rVar2, rectF, rectF3, eVar.d(), eVar.c(), f10);
        this.f81632e = rVarP;
        this.f81631d.d(rVarP, 1.0f, rectF2, this.f81629b);
        this.f81631d.d(this.f81632e, 1.0f, rectF3, this.f81630c);
        this.f81628a.op(this.f81629b, this.f81630c, Path.Op.UNION);
    }

    com.google.android.material.shape.r c() {
        return this.f81632e;
    }

    Path d() {
        return this.f81628a;
    }
}