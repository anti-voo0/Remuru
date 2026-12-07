package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.u0;
import androidx.annotation.x;
import com.google.android.material.progressindicator.c;
import java.util.Arrays;

/* JADX INFO: compiled from: DrawingDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class k<S extends c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final float f80185f = 0.48f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    S f80186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Path f80187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Path f80188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final PathMeasure f80189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Matrix f80190e;

    /* JADX INFO: compiled from: DrawingDelegate.java */
    protected static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @x(from = 0.0d, to = 1.0d)
        float f80191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @x(from = 0.0d, to = 1.0d)
        float f80192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.l
        int f80193c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @u0
        int f80194d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @x(from = 0.0d, to = 1.0d)
        float f80195e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @x(from = 0.0d, to = 1.0d)
        float f80196f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f80197g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f80198h;

        protected a() {
        }
    }

    public k(S s10) {
        Path path = new Path();
        this.f80187b = path;
        this.f80188c = new Path();
        this.f80189d = new PathMeasure(path, false);
        this.f80186a = s10;
        this.f80190e = new Matrix();
    }

    abstract void a(@o0 Canvas canvas, @o0 Rect rect, @x(from = -1.0d, to = 1.0d) float f10, boolean z10, boolean z11);

    abstract void b(@o0 Canvas canvas, @o0 Paint paint, @androidx.annotation.l int i10, @g0(from = 0, to = 255) int i11);

    abstract void c(@o0 Canvas canvas, @o0 Paint paint, @o0 a aVar, @g0(from = 0, to = 255) int i10);

    abstract void d(@o0 Canvas canvas, @o0 Paint paint, @x(from = 0.0d, to = 1.0d) float f10, @x(from = 0.0d, to = 1.0d) float f11, @androidx.annotation.l int i10, @g0(from = 0, to = 255) int i11, @u0 int i12);

    abstract int e();

    abstract int f();

    abstract void g();

    void h(@o0 Canvas canvas, @o0 Rect rect, @x(from = 0.0d, to = 1.0d) float f10, boolean z10, boolean z11) {
        this.f80186a.h();
        a(canvas, rect, f10, z10, z11);
    }

    float i(float[] fArr) {
        return (float) Math.toDegrees(Math.atan2(fArr[1], fArr[0]));
    }

    /* JADX INFO: compiled from: DrawingDelegate.java */
    protected class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float[] f80199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float[] f80200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Matrix f80201c;

        public b() {
            this.f80199a = new float[2];
            this.f80200b = new float[]{1.0f, 0.0f};
            this.f80201c = new Matrix();
        }

        float a(k<S>.b bVar) {
            float f10 = bVar.f80199a[0];
            float[] fArr = this.f80199a;
            return (float) Math.hypot(f10 - fArr[0], r5[1] - fArr[1]);
        }

        void b(float f10) {
            float[] fArr = this.f80200b;
            float fAtan2 = (float) (Math.atan2(fArr[1], fArr[0]) + 1.5707963267948966d);
            float[] fArr2 = this.f80199a;
            double d10 = f10;
            double d11 = fAtan2;
            fArr2[0] = (float) ((Math.cos(d11) * d10) + ((double) fArr2[0]));
            this.f80199a[1] = (float) androidx.appcompat.app.x.a(d11, d10, r14[1]);
        }

        void c(float f10) {
            float[] fArr = this.f80200b;
            float fAtan2 = (float) Math.atan2(fArr[1], fArr[0]);
            float[] fArr2 = this.f80199a;
            double d10 = f10;
            double d11 = fAtan2;
            fArr2[0] = (float) ((Math.cos(d11) * d10) + ((double) fArr2[0]));
            this.f80199a[1] = (float) androidx.appcompat.app.x.a(d11, d10, r14[1]);
        }

        public void d() {
            Arrays.fill(this.f80199a, 0.0f);
            Arrays.fill(this.f80200b, 0.0f);
            this.f80200b[0] = 1.0f;
            this.f80201c.reset();
        }

        public void e(float f10) {
            this.f80201c.reset();
            this.f80201c.setRotate(f10);
            this.f80201c.mapPoints(this.f80199a);
            this.f80201c.mapPoints(this.f80200b);
        }

        void f(float f10, float f11) {
            float[] fArr = this.f80199a;
            fArr[0] = fArr[0] * f10;
            fArr[1] = fArr[1] * f11;
            float[] fArr2 = this.f80200b;
            fArr2[0] = fArr2[0] * f10;
            fArr2[1] = fArr2[1] * f11;
        }

        void g(float f10, float f11) {
            float[] fArr = this.f80199a;
            fArr[0] = fArr[0] + f10;
            fArr[1] = fArr[1] + f11;
        }

        public b(k kVar, k<S>.b bVar) {
            this(bVar.f80199a, bVar.f80200b);
        }

        public b(float[] fArr, float[] fArr2) {
            float[] fArr3 = new float[2];
            this.f80199a = fArr3;
            this.f80200b = new float[2];
            System.arraycopy(fArr, 0, fArr3, 0, 2);
            System.arraycopy(fArr2, 0, this.f80200b, 0, 2);
            this.f80201c = new Matrix();
        }
    }
}