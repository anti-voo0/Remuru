package com.google.android.material.loadingindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.g0;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.graphics.shapes.a0;
import androidx.graphics.shapes.n;
import androidx.graphics.shapes.x;
import com.google.android.material.color.u;
import com.google.android.material.shape.m;

/* JADX INFO: compiled from: LoadingIndicatorDrawingDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x[] f79807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final n[] f79808e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    LoadingIndicatorSpec f79809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    final Path f79810b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    final Matrix f79811c = new Matrix();

    /* JADX INFO: compiled from: LoadingIndicatorDrawingDelegate.java */
    protected static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        int f79812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f79813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f79814c;

        protected a() {
        }
    }

    static {
        x[] xVarArr = {m.S(m.E, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), m.S(m.f80600y, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), m.S(m.f80593r, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), m.S(m.f80589n, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), m.S(m.f80595t, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), m.S(m.f80597v, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f)), m.S(m.f80588m, true, new RectF(-1.0f, -1.0f, 1.0f, 1.0f))};
        f79807d = xVarArr;
        f79808e = new n[xVarArr.length];
        int i10 = 0;
        while (true) {
            x[] xVarArr2 = f79807d;
            if (i10 >= xVarArr2.length) {
                return;
            }
            int i11 = i10 + 1;
            f79808e[i10] = new n(xVarArr2[i10], xVarArr2[i11 % xVarArr2.length]);
            i10 = i11;
        }
    }

    public c(@o0 LoadingIndicatorSpec loadingIndicatorSpec) {
        this.f79809a = loadingIndicatorSpec;
    }

    void a(@o0 Canvas canvas, @o0 Rect rect) {
        canvas.translate(rect.centerX(), rect.centerY());
        if (this.f79809a.f79777a) {
            float fMin = Math.min(rect.width() / e(), rect.height() / d());
            canvas.scale(fMin, fMin);
        }
        canvas.clipRect((-e()) / 2.0f, (-d()) / 2.0f, e() / 2.0f, d() / 2.0f);
        canvas.rotate(-90.0f);
    }

    void b(@o0 Canvas canvas, @o0 Paint paint, @l int i10, @g0(from = 0, to = 255) int i11) {
        LoadingIndicatorSpec loadingIndicatorSpec = this.f79809a;
        float fMin = Math.min(loadingIndicatorSpec.f79779c, loadingIndicatorSpec.f79780d) / 2.0f;
        paint.setColor(u.a(i10, i11));
        paint.setStyle(Paint.Style.FILL);
        LoadingIndicatorSpec loadingIndicatorSpec2 = this.f79809a;
        canvas.drawRoundRect(new RectF((-r2) / 2.0f, (-r9) / 2.0f, loadingIndicatorSpec2.f79779c / 2.0f, loadingIndicatorSpec2.f79780d / 2.0f), fMin, fMin, paint);
    }

    void c(@o0 Canvas canvas, @o0 Paint paint, @o0 a aVar, @g0(from = 0, to = 255) int i10) {
        paint.setColor(u.a(aVar.f79812a, i10));
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        canvas.rotate(aVar.f79814c);
        this.f79810b.rewind();
        int iFloor = (int) Math.floor(aVar.f79813b);
        n[] nVarArr = f79808e;
        a0.b(nVarArr[p5.a.e(iFloor, nVarArr.length)], aVar.f79813b - iFloor, this.f79810b);
        Matrix matrix = this.f79811c;
        int i11 = this.f79809a.f79778b;
        matrix.setScale(i11 / 2.0f, i11 / 2.0f);
        this.f79810b.transform(this.f79811c);
        canvas.drawPath(this.f79810b, paint);
        canvas.restore();
    }

    int d() {
        LoadingIndicatorSpec loadingIndicatorSpec = this.f79809a;
        return Math.max(loadingIndicatorSpec.f79779c, loadingIndicatorSpec.f79778b);
    }

    int e() {
        LoadingIndicatorSpec loadingIndicatorSpec = this.f79809a;
        return Math.max(loadingIndicatorSpec.f79780d, loadingIndicatorSpec.f79778b);
    }
}