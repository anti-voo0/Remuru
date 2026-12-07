package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.x;
import com.google.android.material.color.u;
import com.google.android.material.progressindicator.k;

/* JADX INFO: compiled from: LinearDrawingDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class n extends k<LinearProgressIndicatorSpec> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f80208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f80209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f80210i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f80211j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f80212k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f80213l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f80214m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f80215n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @x(from = 0.0d, to = 1.0d)
    private float f80216o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Pair<k<LinearProgressIndicatorSpec>.b, k<LinearProgressIndicatorSpec>.b> f80217p;

    n(@o0 LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(linearProgressIndicatorSpec);
        this.f80208g = 300.0f;
        this.f80217p = new Pair<>(new k.b(), new k.b());
    }

    private void j(@o0 PathMeasure pathMeasure, @o0 Path path, @o0 Pair<k<LinearProgressIndicatorSpec>.b, k<LinearProgressIndicatorSpec>.b> pair, float f10, float f11, float f12, float f13) {
        int i10 = this.f80215n ? ((LinearProgressIndicatorSpec) this.f80186a).f80083j : ((LinearProgressIndicatorSpec) this.f80186a).f80084k;
        if (pathMeasure == this.f80189d && i10 != this.f80214m) {
            this.f80214m = i10;
            g();
        }
        path.rewind();
        float f14 = (-this.f80208g) / 2.0f;
        boolean zB = ((LinearProgressIndicatorSpec) this.f80186a).b(this.f80215n);
        if (zB) {
            float f15 = this.f80208g;
            float f16 = this.f80213l;
            float f17 = f15 / f16;
            float f18 = f13 / f17;
            float f19 = f17 / (f17 + 1.0f);
            f10 = (f10 + f18) * f19;
            f11 = (f11 + f18) * f19;
            f14 -= f13 * f16;
        }
        float length = pathMeasure.getLength() * f10;
        float length2 = pathMeasure.getLength() * f11;
        pathMeasure.getSegment(length, length2, path, true);
        k.b bVar = (k.b) pair.first;
        bVar.d();
        pathMeasure.getPosTan(length, bVar.f80199a, bVar.f80200b);
        k.b bVar2 = (k.b) pair.second;
        bVar2.d();
        pathMeasure.getPosTan(length2, bVar2.f80199a, bVar2.f80200b);
        this.f80190e.reset();
        this.f80190e.setTranslate(f14, 0.0f);
        bVar.g(f14, 0.0f);
        bVar2.g(f14, 0.0f);
        if (zB) {
            float f20 = this.f80212k * f12;
            this.f80190e.postScale(1.0f, f20);
            bVar.f(1.0f, f20);
            bVar2.f(1.0f, f20);
        }
        path.transform(this.f80190e);
    }

    private void k(@o0 Canvas canvas, @o0 Paint paint, float f10, float f11, @androidx.annotation.l int i10, @u0 int i11, @u0 int i12, float f12, float f13, boolean z10) {
        float f14;
        float fG;
        Paint paint2;
        Canvas canvas2;
        float fD = o1.a.d(f10, 0.0f, 1.0f);
        float fD2 = o1.a.d(f11, 0.0f, 1.0f);
        float fG2 = p5.a.g(1.0f - this.f80216o, 1.0f, fD);
        float fG3 = p5.a.g(1.0f - this.f80216o, 1.0f, fD2);
        int iD = (int) ((o1.a.d(fG2, 0.0f, 0.01f) * i11) / 0.01f);
        float fD3 = 1.0f - o1.a.d(fG3, 0.99f, 1.0f);
        float f15 = this.f80208g;
        int i13 = (int) ((fG2 * f15) + iD);
        int i14 = (int) ((fG3 * f15) - ((int) ((fD3 * i12) / 0.01f)));
        float f16 = this.f80210i;
        float f17 = this.f80211j;
        if (f16 != f17) {
            float fMax = Math.max(f16, f17);
            float f18 = this.f80208g;
            float f19 = fMax / f18;
            float fG4 = p5.a.g(this.f80210i, this.f80211j, o1.a.d(i13 / f18, 0.0f, f19) / f19);
            float f20 = this.f80210i;
            float f21 = this.f80211j;
            float f22 = this.f80208g;
            fG = p5.a.g(f20, f21, o1.a.d((f22 - i14) / f22, 0.0f, f19) / f19);
            f14 = fG4;
        } else {
            f14 = f16;
            fG = f14;
        }
        float f23 = (-this.f80208g) / 2.0f;
        boolean z11 = ((LinearProgressIndicatorSpec) this.f80186a).b(this.f80215n) && z10 && f12 > 0.0f;
        if (i13 <= i14) {
            float f24 = i13 + f14;
            float f25 = i14 - fG;
            float f26 = f14 * 2.0f;
            float f27 = 2.0f * fG;
            paint.setColor(i10);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.f80209h);
            ((k.b) this.f80217p.first).d();
            ((k.b) this.f80217p.second).d();
            ((k.b) this.f80217p.first).g(f24 + f23, 0.0f);
            ((k.b) this.f80217p.second).g(f23 + f25, 0.0f);
            if (i13 == 0 && f25 + fG < f24 + f14) {
                Pair<k<LinearProgressIndicatorSpec>.b, k<LinearProgressIndicatorSpec>.b> pair = this.f80217p;
                k<LinearProgressIndicatorSpec>.b bVar = (k.b) pair.first;
                float f28 = this.f80209h;
                m(canvas, paint, bVar, f26, f28, f14, (k.b) pair.second, f27, f28, fG, true);
                return;
            }
            if (f24 - f14 > f25 - fG) {
                Pair<k<LinearProgressIndicatorSpec>.b, k<LinearProgressIndicatorSpec>.b> pair2 = this.f80217p;
                k<LinearProgressIndicatorSpec>.b bVar2 = (k.b) pair2.second;
                float f29 = this.f80209h;
                m(canvas, paint, bVar2, f27, f29, fG, (k.b) pair2.first, f26, f29, f14, false);
                return;
            }
            float f30 = fG;
            float f31 = f14;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(((LinearProgressIndicatorSpec) this.f80186a).g() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            if (z11) {
                paint2 = paint;
                PathMeasure pathMeasure = this.f80189d;
                Path path = this.f80188c;
                Pair<k<LinearProgressIndicatorSpec>.b, k<LinearProgressIndicatorSpec>.b> pair3 = this.f80217p;
                float f32 = this.f80208g;
                j(pathMeasure, path, pair3, f24 / f32, f25 / f32, f12, f13);
                canvas2 = canvas;
                canvas2.drawPath(this.f80188c, paint2);
            } else {
                Pair<k<LinearProgressIndicatorSpec>.b, k<LinearProgressIndicatorSpec>.b> pair4 = this.f80217p;
                float[] fArr = ((k.b) pair4.first).f80199a;
                float f33 = fArr[0];
                float f34 = fArr[1];
                float[] fArr2 = ((k.b) pair4.second).f80199a;
                canvas.drawLine(f33, f34, fArr2[0], fArr2[1], paint);
                paint2 = paint;
                canvas2 = canvas;
            }
            if (((LinearProgressIndicatorSpec) this.f80186a).g()) {
                return;
            }
            if (f24 > 0.0f && f31 > 0.0f) {
                l(canvas2, paint2, (k.b) this.f80217p.first, f26, this.f80209h, f31);
            }
            if (f25 >= this.f80208g || f30 <= 0.0f) {
                return;
            }
            l(canvas, paint, (k.b) this.f80217p.second, f27, this.f80209h, f30);
        }
    }

    private void l(@o0 Canvas canvas, @o0 Paint paint, @o0 k<LinearProgressIndicatorSpec>.b bVar, float f10, float f11, float f12) {
        m(canvas, paint, bVar, f10, f11, f12, null, 0.0f, 0.0f, 0.0f, false);
    }

    private void m(@o0 Canvas canvas, @o0 Paint paint, @o0 k<LinearProgressIndicatorSpec>.b bVar, float f10, float f11, float f12, @q0 k<LinearProgressIndicatorSpec>.b bVar2, float f13, float f14, float f15, boolean z10) {
        char c10;
        float f16;
        float f17;
        float fMin = Math.min(f11, this.f80209h);
        float f18 = (-f10) / 2.0f;
        float f19 = (-fMin) / 2.0f;
        float f20 = f10 / 2.0f;
        float f21 = fMin / 2.0f;
        RectF rectF = new RectF(f18, f19, f20, f21);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (bVar2 != null) {
            float fMin2 = Math.min(f14, this.f80209h);
            float fMin3 = Math.min(f13 / 2.0f, (f15 * fMin2) / this.f80209h);
            RectF rectF2 = new RectF();
            if (z10) {
                c10 = 0;
                float f22 = (bVar2.f80199a[0] - fMin3) - (bVar.f80199a[0] - f12);
                if (f22 > 0.0f) {
                    bVar2.g((-f22) / 2.0f, 0.0f);
                    f17 = f13 + f22;
                } else {
                    f17 = f13;
                }
                rectF2.set(0.0f, f19, f20, f21);
            } else {
                c10 = 0;
                float f23 = (bVar2.f80199a[0] + fMin3) - (bVar.f80199a[0] + f12);
                if (f23 < 0.0f) {
                    bVar2.g((-f23) / 2.0f, 0.0f);
                    f16 = f13 - f23;
                } else {
                    f16 = f13;
                }
                rectF2.set(f18, f19, 0.0f, f21);
                f17 = f16;
            }
            RectF rectF3 = new RectF((-f17) / 2.0f, (-fMin2) / 2.0f, f17 / 2.0f, fMin2 / 2.0f);
            float[] fArr = bVar2.f80199a;
            canvas.translate(fArr[c10], fArr[1]);
            canvas.rotate(i(bVar2.f80200b));
            Path path = new Path();
            path.addRoundRect(rectF3, fMin3, fMin3, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.rotate(-i(bVar2.f80200b));
            float[] fArr2 = bVar2.f80199a;
            canvas.translate(-fArr2[c10], -fArr2[1]);
            float[] fArr3 = bVar.f80199a;
            canvas.translate(fArr3[c10], fArr3[1]);
            canvas.rotate(i(bVar.f80200b));
            canvas.drawRect(rectF2, paint);
            canvas.drawRoundRect(rectF, f12, f12, paint);
        } else {
            float[] fArr4 = bVar.f80199a;
            canvas.translate(fArr4[0], fArr4[1]);
            canvas.rotate(i(bVar.f80200b));
            canvas.drawRoundRect(rectF, f12, f12, paint);
        }
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.k
    void a(@o0 Canvas canvas, @o0 Rect rect, @x(from = 0.0d, to = 1.0d) float f10, boolean z10, boolean z11) {
        if (this.f80208g != rect.width()) {
            this.f80208g = rect.width();
            g();
        }
        float fE = e();
        canvas.translate((rect.width() / 2.0f) + rect.left, Math.max(0.0f, (rect.height() - fE) / 2.0f) + (rect.height() / 2.0f) + rect.top);
        if (((LinearProgressIndicatorSpec) this.f80186a).f80066s) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f11 = this.f80208g / 2.0f;
        float f12 = fE / 2.0f;
        canvas.clipRect(-f11, -f12, f11, f12);
        this.f80209h = ((LinearProgressIndicatorSpec) this.f80186a).f80074a * f10;
        this.f80210i = Math.min(r0 / 2, r9.a()) * f10;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) this.f80186a;
        this.f80212k = linearProgressIndicatorSpec.f80085l * f10;
        this.f80211j = Math.min(linearProgressIndicatorSpec.f80074a / 2.0f, linearProgressIndicatorSpec.j()) * f10;
        if (z10 || z11) {
            if ((z10 && ((LinearProgressIndicatorSpec) this.f80186a).f80080g == 2) || (z11 && ((LinearProgressIndicatorSpec) this.f80186a).f80081h == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z10 || (z11 && ((LinearProgressIndicatorSpec) this.f80186a).f80081h != 3)) {
                canvas.translate(0.0f, ((1.0f - f10) * ((LinearProgressIndicatorSpec) this.f80186a).f80074a) / 2.0f);
            }
        }
        if (z11 && ((LinearProgressIndicatorSpec) this.f80186a).f80081h == 3) {
            this.f80216o = f10;
        } else {
            this.f80216o = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.k
    void b(@o0 Canvas canvas, @o0 Paint paint, @androidx.annotation.l int i10, @g0(from = 0, to = 255) int i11) {
        int iA = u.a(i10, i11);
        this.f80215n = false;
        int i12 = ((LinearProgressIndicatorSpec) this.f80186a).i();
        if (i12 <= 0 || iA == 0) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iA);
        S s10 = this.f80186a;
        float f10 = i12;
        l(canvas, paint, new k.b(new float[]{(this.f80208g / 2.0f) - (((LinearProgressIndicatorSpec) s10).f80068u != null ? (((LinearProgressIndicatorSpec) this.f80186a).f80067t / 2.0f) + ((LinearProgressIndicatorSpec) s10).f80068u.floatValue() : this.f80209h / 2.0f), 0.0f}, new float[]{1.0f, 0.0f}), f10, f10, (this.f80210i * f10) / this.f80209h);
    }

    @Override // com.google.android.material.progressindicator.k
    void c(@o0 Canvas canvas, @o0 Paint paint, @o0 k.a aVar, int i10) {
        int iA = u.a(aVar.f80193c, i10);
        this.f80215n = aVar.f80198h;
        float f10 = aVar.f80191a;
        float f11 = aVar.f80192b;
        int i11 = aVar.f80194d;
        k(canvas, paint, f10, f11, iA, i11, i11, aVar.f80195e, aVar.f80196f, true);
    }

    @Override // com.google.android.material.progressindicator.k
    void d(@o0 Canvas canvas, @o0 Paint paint, float f10, float f11, int i10, int i11, @u0 int i12) {
        int iA = u.a(i10, i11);
        this.f80215n = false;
        k(canvas, paint, f10, f11, iA, i12, i12, 0.0f, 0.0f, false);
    }

    @Override // com.google.android.material.progressindicator.k
    int e() {
        S s10 = this.f80186a;
        return (((LinearProgressIndicatorSpec) s10).f80085l * 2) + ((LinearProgressIndicatorSpec) s10).f80074a;
    }

    @Override // com.google.android.material.progressindicator.k
    int f() {
        return -1;
    }

    @Override // com.google.android.material.progressindicator.k
    void g() {
        this.f80187b.rewind();
        if (((LinearProgressIndicatorSpec) this.f80186a).b(this.f80215n)) {
            int i10 = this.f80215n ? ((LinearProgressIndicatorSpec) this.f80186a).f80083j : ((LinearProgressIndicatorSpec) this.f80186a).f80084k;
            float f10 = this.f80208g;
            int i11 = (int) (f10 / i10);
            this.f80213l = f10 / i11;
            for (int i12 = 0; i12 <= i11; i12++) {
                int i13 = i12 * 2;
                float f11 = i13 + 1;
                this.f80187b.cubicTo(i13 + 0.48f, 0.0f, f11 - 0.48f, 1.0f, f11, 1.0f);
                float f12 = i13 + 2;
                this.f80187b.cubicTo(f11 + 0.48f, 1.0f, f12 - 0.48f, 0.0f, f12, 0.0f);
            }
            this.f80190e.reset();
            this.f80190e.setScale(this.f80213l / 2.0f, -2.0f);
            this.f80190e.postTranslate(0.0f, 1.0f);
            this.f80187b.transform(this.f80190e);
        } else {
            this.f80187b.lineTo(this.f80208g, 0.0f);
        }
        this.f80189d.setPath(this.f80187b, false);
    }
}