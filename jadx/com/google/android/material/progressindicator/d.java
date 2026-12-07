package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Pair;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.u0;
import androidx.annotation.x;
import com.google.android.material.color.u;
import com.google.android.material.progressindicator.k;
import java.util.ArrayList;

/* JADX INFO: compiled from: CircularDrawingDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
final class d extends k<CircularProgressIndicatorSpec> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final float f80090s = 0.01f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final float f80091t = 0.5522848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f80092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f80093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f80094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f80095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f80096k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f80097l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f80098m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f80099n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f80100o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @x(from = 0.0d, to = 1.0d)
    private float f80101p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final RectF f80102q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Pair<k<CircularProgressIndicatorSpec>.b, k<CircularProgressIndicatorSpec>.b> f80103r;

    d(@o0 CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(circularProgressIndicatorSpec);
        this.f80102q = new RectF();
        this.f80103r = new Pair<>(new k.b(), new k.b());
    }

    private void j(@o0 Path path, @o0 k<CircularProgressIndicatorSpec>.b bVar, @o0 k<CircularProgressIndicatorSpec>.b bVar2) {
        float f10 = (this.f80096k / 2.0f) * 0.48f;
        k.b bVar3 = new k.b(this, bVar);
        k.b bVar4 = new k.b(this, bVar2);
        bVar3.c(f10);
        bVar4.c(-f10);
        float[] fArr = bVar3.f80199a;
        float f11 = fArr[0];
        float f12 = fArr[1];
        float[] fArr2 = bVar4.f80199a;
        float f13 = fArr2[0];
        float f14 = fArr2[1];
        float[] fArr3 = bVar2.f80199a;
        path.cubicTo(f11, f12, f13, f14, fArr3[0], fArr3[1]);
    }

    private void k(@o0 PathMeasure pathMeasure, @o0 Path path, @o0 Pair<k<CircularProgressIndicatorSpec>.b, k<CircularProgressIndicatorSpec>.b> pair, float f10, float f11, float f12, float f13) {
        float f14 = this.f80094i * f12;
        int i10 = this.f80100o ? ((CircularProgressIndicatorSpec) this.f80186a).f80083j : ((CircularProgressIndicatorSpec) this.f80186a).f80084k;
        float f15 = this.f80095j;
        if (f15 != this.f80099n || (pathMeasure == this.f80189d && (f14 != this.f80097l || i10 != this.f80098m))) {
            this.f80097l = f14;
            this.f80098m = i10;
            this.f80099n = f15;
            g();
        }
        path.rewind();
        float f16 = 0.0f;
        float fD = o1.a.d(f11, 0.0f, 1.0f);
        if (((CircularProgressIndicatorSpec) this.f80186a).b(this.f80100o)) {
            float f17 = f13 / ((float) ((((double) this.f80095j) * 6.283185307179586d) / ((double) this.f80096k)));
            f10 += f17;
            f16 = 0.0f - (f17 * 360.0f);
        }
        float f18 = f10 % 1.0f;
        float length = (pathMeasure.getLength() * f18) / 2.0f;
        float length2 = (pathMeasure.getLength() * (f18 + fD)) / 2.0f;
        pathMeasure.getSegment(length, length2, path, true);
        k.b bVar = (k.b) pair.first;
        bVar.d();
        pathMeasure.getPosTan(length, bVar.f80199a, bVar.f80200b);
        k.b bVar2 = (k.b) pair.second;
        bVar2.d();
        pathMeasure.getPosTan(length2, bVar2.f80199a, bVar2.f80200b);
        this.f80190e.reset();
        this.f80190e.setRotate(f16);
        bVar.e(f16);
        bVar2.e(f16);
        path.transform(this.f80190e);
    }

    private void l(@o0 PathMeasure pathMeasure, @o0 Path path, float f10) {
        path.rewind();
        float length = pathMeasure.getLength();
        int iMax = Math.max(3, (int) ((length / (this.f80100o ? ((CircularProgressIndicatorSpec) this.f80186a).f80083j : ((CircularProgressIndicatorSpec) this.f80186a).f80084k)) / 2.0f)) * 2;
        this.f80096k = length / iMax;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < iMax; i10++) {
            k.b bVar = new k.b();
            float f11 = i10;
            pathMeasure.getPosTan(this.f80096k * f11, bVar.f80199a, bVar.f80200b);
            k.b bVar2 = new k.b();
            float f12 = this.f80096k;
            pathMeasure.getPosTan((f12 / 2.0f) + (f11 * f12), bVar2.f80199a, bVar2.f80200b);
            arrayList.add(bVar);
            bVar2.b(f10 * 2.0f);
            arrayList.add(bVar2);
        }
        arrayList.add((k.b) arrayList.get(0));
        k<CircularProgressIndicatorSpec>.b bVar3 = (k.b) arrayList.get(0);
        float[] fArr = bVar3.f80199a;
        int i11 = 1;
        path.moveTo(fArr[0], fArr[1]);
        while (i11 < arrayList.size()) {
            k<CircularProgressIndicatorSpec>.b bVar4 = (k.b) arrayList.get(i11);
            j(path, bVar3, bVar4);
            i11++;
            bVar3 = bVar4;
        }
    }

    private void m(@o0 Canvas canvas, @o0 Paint paint, float f10, float f11, @androidx.annotation.l int i10, @u0 int i11, @u0 int i12, float f12, float f13, boolean z10) {
        float f14 = f11 >= f10 ? f11 - f10 : (f11 + 1.0f) - f10;
        float f15 = f10 % 1.0f;
        if (f15 < 0.0f) {
            f15 += 1.0f;
        }
        if (this.f80101p < 1.0f) {
            float f16 = f15 + f14;
            if (f16 > 1.0f) {
                m(canvas, paint, f15, 1.0f, i10, i11, 0, f12, f13, z10);
                m(canvas, paint, 1.0f, f16, i10, 0, i12, f12, f13, z10);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.f80093h / this.f80095j);
        float f17 = f14 - 0.99f;
        if (f17 >= 0.0f) {
            float f18 = ((f17 * degrees) / 180.0f) / 0.01f;
            f14 += f18;
            if (!z10) {
                f15 -= f18 / 2.0f;
            }
        }
        float fG = p5.a.g(1.0f - this.f80101p, 1.0f, f15);
        float fG2 = p5.a.g(0.0f, this.f80101p, f14);
        float degrees2 = (float) Math.toDegrees(i11 / this.f80095j);
        float degrees3 = ((fG2 * 360.0f) - degrees2) - ((float) Math.toDegrees(i12 / this.f80095j));
        float f19 = (fG * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        boolean z11 = ((CircularProgressIndicatorSpec) this.f80186a).b(this.f80100o) && z10 && f12 > 0.0f;
        paint.setAntiAlias(true);
        paint.setColor(i10);
        paint.setStrokeWidth(this.f80092g);
        float f20 = this.f80093h * 2.0f;
        float f21 = degrees * 2.0f;
        if (degrees3 < f21) {
            float f22 = degrees3 / f21;
            float f23 = (degrees * f22) + f19;
            k<CircularProgressIndicatorSpec>.b bVar = new k.b();
            if (z11) {
                float length = (this.f80189d.getLength() * (f23 / 360.0f)) / 2.0f;
                float f24 = this.f80094i * f12;
                float f25 = this.f80095j;
                if (f25 != this.f80099n || f24 != this.f80097l) {
                    this.f80097l = f24;
                    this.f80099n = f25;
                    g();
                }
                this.f80189d.getPosTan(length, bVar.f80199a, bVar.f80200b);
            } else {
                bVar.e(f23 + 90.0f);
                bVar.b(-this.f80095j);
            }
            paint.setStyle(Paint.Style.FILL);
            o(canvas, paint, bVar, f20, this.f80092g, f22);
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(((CircularProgressIndicatorSpec) this.f80186a).g() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f26 = f19 + degrees;
        float f27 = degrees3 - f21;
        ((k.b) this.f80103r.first).d();
        ((k.b) this.f80103r.second).d();
        if (z11) {
            k(this.f80189d, this.f80188c, this.f80103r, f26 / 360.0f, f27 / 360.0f, f12, f13);
            canvas.drawPath(this.f80188c, paint);
        } else {
            ((k.b) this.f80103r.first).e(f26 + 90.0f);
            ((k.b) this.f80103r.first).b(-this.f80095j);
            ((k.b) this.f80103r.second).e(f26 + f27 + 90.0f);
            ((k.b) this.f80103r.second).b(-this.f80095j);
            RectF rectF = this.f80102q;
            float f28 = this.f80095j;
            float f29 = -f28;
            rectF.set(f29, f29, f28, f28);
            canvas.drawArc(this.f80102q, f26, f27, false, paint);
        }
        if (((CircularProgressIndicatorSpec) this.f80186a).g() || this.f80093h <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        n(canvas, paint, (k.b) this.f80103r.first, f20, this.f80092g);
        n(canvas, paint, (k.b) this.f80103r.second, f20, this.f80092g);
    }

    private void n(@o0 Canvas canvas, @o0 Paint paint, @o0 k<CircularProgressIndicatorSpec>.b bVar, float f10, float f11) {
        o(canvas, paint, bVar, f10, f11, 1.0f);
    }

    private void o(@o0 Canvas canvas, @o0 Paint paint, @o0 k<CircularProgressIndicatorSpec>.b bVar, float f10, float f11, float f12) {
        float fMin = Math.min(f11, this.f80092g);
        float f13 = f10 / 2.0f;
        float fMin2 = Math.min(f13, (this.f80093h * fMin) / this.f80092g);
        RectF rectF = new RectF((-f10) / 2.0f, (-fMin) / 2.0f, f13, fMin / 2.0f);
        canvas.save();
        float[] fArr = bVar.f80199a;
        canvas.translate(fArr[0], fArr[1]);
        canvas.rotate(i(bVar.f80200b));
        canvas.scale(f12, f12);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    private int p() {
        S s10 = this.f80186a;
        return (((CircularProgressIndicatorSpec) s10).f80061s * 2) + ((CircularProgressIndicatorSpec) s10).f80060r;
    }

    @Override // com.google.android.material.progressindicator.k
    void a(@o0 Canvas canvas, @o0 Rect rect, @x(from = 0.0d, to = 1.0d) float f10, boolean z10, boolean z11) {
        float fWidth = rect.width() / p();
        float fHeight = rect.height() / p();
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = (CircularProgressIndicatorSpec) this.f80186a;
        float f11 = (circularProgressIndicatorSpec.f80060r / 2.0f) + circularProgressIndicatorSpec.f80061s;
        canvas.translate((f11 * fWidth) + rect.left, (f11 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (((CircularProgressIndicatorSpec) this.f80186a).f80062t != 0) {
            canvas.scale(1.0f, -1.0f);
            if (Build.VERSION.SDK_INT == 29) {
                canvas.rotate(0.1f);
            }
        }
        float f12 = -f11;
        canvas.clipRect(f12, f12, f11, f11);
        this.f80092g = ((CircularProgressIndicatorSpec) this.f80186a).f80074a * f10;
        this.f80093h = Math.min(r9 / 2, r8.a()) * f10;
        CircularProgressIndicatorSpec circularProgressIndicatorSpec2 = (CircularProgressIndicatorSpec) this.f80186a;
        this.f80094i = circularProgressIndicatorSpec2.f80085l * f10;
        int i10 = circularProgressIndicatorSpec2.f80060r;
        int i11 = circularProgressIndicatorSpec2.f80074a;
        float f13 = (i10 - i11) / 2.0f;
        this.f80095j = f13;
        if (z10 || z11) {
            float f14 = ((1.0f - f10) * i11) / 2.0f;
            if ((z10 && circularProgressIndicatorSpec2.f80080g == 2) || (z11 && circularProgressIndicatorSpec2.f80081h == 1)) {
                this.f80095j = f13 + f14;
            } else if ((z10 && circularProgressIndicatorSpec2.f80080g == 1) || (z11 && circularProgressIndicatorSpec2.f80081h == 2)) {
                this.f80095j = f13 - f14;
            }
        }
        if (z11 && circularProgressIndicatorSpec2.f80081h == 3) {
            this.f80101p = f10;
        } else {
            this.f80101p = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.k
    void b(@o0 Canvas canvas, @o0 Paint paint, @androidx.annotation.l int i10, @g0(from = 0, to = 255) int i11) {
    }

    @Override // com.google.android.material.progressindicator.k
    void c(@o0 Canvas canvas, @o0 Paint paint, @o0 k.a aVar, @g0(from = 0, to = 255) int i10) {
        int iA = u.a(aVar.f80193c, i10);
        canvas.save();
        canvas.rotate(aVar.f80197g);
        this.f80100o = aVar.f80198h;
        float f10 = aVar.f80191a;
        float f11 = aVar.f80192b;
        int i11 = aVar.f80194d;
        m(canvas, paint, f10, f11, iA, i11, i11, aVar.f80195e, aVar.f80196f, true);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.k
    void d(@o0 Canvas canvas, @o0 Paint paint, float f10, float f11, @androidx.annotation.l int i10, @g0(from = 0, to = 255) int i11, int i12) {
        int iA = u.a(i10, i11);
        this.f80100o = false;
        m(canvas, paint, f10, f11, iA, i12, i12, 0.0f, 0.0f, false);
    }

    @Override // com.google.android.material.progressindicator.k
    int e() {
        return p();
    }

    @Override // com.google.android.material.progressindicator.k
    int f() {
        return p();
    }

    @Override // com.google.android.material.progressindicator.k
    void g() {
        this.f80187b.rewind();
        this.f80187b.moveTo(1.0f, 0.0f);
        for (int i10 = 0; i10 < 2; i10++) {
            this.f80187b.cubicTo(1.0f, f80091t, f80091t, 1.0f, 0.0f, 1.0f);
            this.f80187b.cubicTo(-0.5522848f, 1.0f, -1.0f, f80091t, -1.0f, 0.0f);
            this.f80187b.cubicTo(-1.0f, -0.5522848f, -0.5522848f, -1.0f, 0.0f, -1.0f);
            this.f80187b.cubicTo(f80091t, -1.0f, 1.0f, -0.5522848f, 1.0f, 0.0f);
        }
        this.f80190e.reset();
        Matrix matrix = this.f80190e;
        float f10 = this.f80095j;
        matrix.setScale(f10, f10);
        this.f80187b.transform(this.f80190e);
        if (((CircularProgressIndicatorSpec) this.f80186a).b(this.f80100o)) {
            this.f80189d.setPath(this.f80187b, false);
            l(this.f80189d, this.f80187b, this.f80097l);
        }
        this.f80189d.setPath(this.f80187b, false);
    }
}