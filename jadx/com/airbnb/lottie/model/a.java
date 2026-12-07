package com.airbnb.lottie.model;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import androidx.annotation.c1;
import androidx.annotation.o0;

/* JADX INFO: compiled from: CubicCurveData.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PointF f70389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PointF f70390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PointF f70391c;

    public a() {
        this.f70389a = new PointF();
        this.f70390b = new PointF();
        this.f70391c = new PointF();
    }

    public PointF a() {
        return this.f70389a;
    }

    public PointF b() {
        return this.f70390b;
    }

    public PointF c() {
        return this.f70391c;
    }

    public void d(float f10, float f11) {
        this.f70389a.set(f10, f11);
    }

    public void e(float f10, float f11) {
        this.f70390b.set(f10, f11);
    }

    public void f(a aVar) {
        PointF pointF = aVar.f70391c;
        g(pointF.x, pointF.y);
        PointF pointF2 = aVar.f70389a;
        d(pointF2.x, pointF2.y);
        PointF pointF3 = aVar.f70390b;
        e(pointF3.x, pointF3.y);
    }

    public void g(float f10, float f11) {
        this.f70391c.set(f10, f11);
    }

    @o0
    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f70391c.x), Float.valueOf(this.f70391c.y), Float.valueOf(this.f70389a.x), Float.valueOf(this.f70389a.y), Float.valueOf(this.f70390b.x), Float.valueOf(this.f70390b.y));
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f70389a = pointF;
        this.f70390b = pointF2;
        this.f70391c = pointF3;
    }
}