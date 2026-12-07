package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ShapePath.java */
/* JADX INFO: loaded from: classes4.dex */
public class t {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f80660j = 270.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected static final float f80661k = 180.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f80662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f80663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f80664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f80665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f80666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f80667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<h> f80668g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<j> f80669h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f80670i;

    /* JADX INFO: compiled from: ShapePath.java */
    class a extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f80671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Matrix f80672d;

        a(List list, Matrix matrix) {
            this.f80671c = list;
            this.f80672d = matrix;
        }

        @Override // com.google.android.material.shape.t.j
        public void a(Matrix matrix, com.google.android.material.shadow.b bVar, int i10, Canvas canvas) {
            Iterator it = this.f80671c.iterator();
            while (it.hasNext()) {
                ((j) it.next()).a(this.f80672d, bVar, i10, canvas);
            }
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static class b extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e f80674c;

        public b(e eVar) {
            this.f80674c = eVar;
        }

        @Override // com.google.android.material.shape.t.j
        public void a(Matrix matrix, @o0 com.google.android.material.shadow.b bVar, int i10, @o0 Canvas canvas) {
            float fH = e.h(this.f80674c);
            float f10 = this.f80674c.f80688g;
            e eVar = this.f80674c;
            bVar.a(canvas, matrix, new RectF(eVar.f80683b, eVar.f80684c, eVar.f80685d, eVar.f80686e), i10, fH, f10);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static class c extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g f80675c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final g f80676d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f80677e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f80678f;

        public c(g gVar, g gVar2, float f10, float f11) {
            this.f80675c = gVar;
            this.f80676d = gVar2;
            this.f80677e = f10;
            this.f80678f = f11;
        }

        @Override // com.google.android.material.shape.t.j
        public void a(Matrix matrix, com.google.android.material.shadow.b bVar, int i10, Canvas canvas) {
            int i11;
            float fE = e();
            if (fE > 0.0f) {
                return;
            }
            double dHypot = Math.hypot(this.f80675c.f80695b - this.f80677e, this.f80675c.f80696c - this.f80678f);
            double dHypot2 = Math.hypot(this.f80676d.f80695b - this.f80675c.f80695b, this.f80676d.f80696c - this.f80675c.f80696c);
            float fMin = (float) Math.min(i10, Math.min(dHypot, dHypot2));
            double d10 = fMin;
            double dTan = Math.tan(Math.toRadians((-fE) / 2.0f)) * d10;
            if (dHypot > dTan) {
                RectF rectF = new RectF(0.0f, 0.0f, (float) (dHypot - dTan), 0.0f);
                this.f80703a.set(matrix);
                this.f80703a.preTranslate(this.f80677e, this.f80678f);
                this.f80703a.preRotate(d());
                i11 = i10;
                bVar.b(canvas, this.f80703a, rectF, i11);
            } else {
                i11 = i10;
            }
            float f10 = fMin * 2.0f;
            RectF rectF2 = new RectF(0.0f, 0.0f, f10, f10);
            this.f80703a.set(matrix);
            this.f80703a.preTranslate(this.f80675c.f80695b, this.f80675c.f80696c);
            this.f80703a.preRotate(d());
            this.f80703a.preTranslate((float) ((-dTan) - d10), (-2.0f) * fMin);
            bVar.c(canvas, this.f80703a, rectF2, (int) fMin, 450.0f, fE, new float[]{(float) (d10 + dTan), f10});
            if (dHypot2 > dTan) {
                RectF rectF3 = new RectF(0.0f, 0.0f, (float) (dHypot2 - dTan), 0.0f);
                this.f80703a.set(matrix);
                this.f80703a.preTranslate(this.f80675c.f80695b, this.f80675c.f80696c);
                this.f80703a.preRotate(c());
                this.f80703a.preTranslate((float) dTan, 0.0f);
                bVar.b(canvas, this.f80703a, rectF3, i11);
            }
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f80676d.f80696c - this.f80675c.f80696c) / (this.f80676d.f80695b - this.f80675c.f80695b)));
        }

        float d() {
            return (float) Math.toDegrees(Math.atan((this.f80675c.f80696c - this.f80678f) / (this.f80675c.f80695b - this.f80677e)));
        }

        float e() {
            float fC = ((c() - d()) + 360.0f) % 360.0f;
            return fC <= t.f80661k ? fC : fC - 360.0f;
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static class d extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g f80679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f80680d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f80681e;

        public d(g gVar, float f10, float f11) {
            this.f80679c = gVar;
            this.f80680d = f10;
            this.f80681e = f11;
        }

        @Override // com.google.android.material.shape.t.j
        public void a(Matrix matrix, @o0 com.google.android.material.shadow.b bVar, int i10, @o0 Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f80679c.f80696c - this.f80681e, this.f80679c.f80695b - this.f80680d), 0.0f);
            this.f80703a.set(matrix);
            this.f80703a.preTranslate(this.f80680d, this.f80681e);
            this.f80703a.preRotate(c());
            bVar.b(canvas, this.f80703a, rectF, i10);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f80679c.f80696c - this.f80681e) / (this.f80679c.f80695b - this.f80680d)));
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class e extends h {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final RectF f80682h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f80683b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f80684c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f80685d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f80686e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f80687f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public float f80688g;

        public e(float f10, float f11, float f12, float f13) {
            this.f80683b = f10;
            this.f80684c = f11;
            this.f80685d = f12;
            this.f80686e = f13;
        }

        static float b(e eVar) {
            return eVar.f80683b;
        }

        static float c(e eVar) {
            return eVar.f80684c;
        }

        static float d(e eVar) {
            return eVar.f80685d;
        }

        static float e(e eVar) {
            return eVar.f80686e;
        }

        static void f(e eVar, float f10) {
            eVar.f80687f = f10;
        }

        static void g(e eVar, float f10) {
            eVar.f80688g = f10;
        }

        static float h(e eVar) {
            return eVar.f80687f;
        }

        static float i(e eVar) {
            return eVar.f80688g;
        }

        private float j() {
            return this.f80686e;
        }

        private float k() {
            return this.f80683b;
        }

        private float l() {
            return this.f80685d;
        }

        private float m() {
            return this.f80687f;
        }

        private float n() {
            return this.f80688g;
        }

        private float o() {
            return this.f80684c;
        }

        private void p(float f10) {
            this.f80686e = f10;
        }

        private void q(float f10) {
            this.f80683b = f10;
        }

        private void r(float f10) {
            this.f80685d = f10;
        }

        private void s(float f10) {
            this.f80687f = f10;
        }

        private void t(float f10) {
            this.f80688g = f10;
        }

        private void u(float f10) {
            this.f80684c = f10;
        }

        @Override // com.google.android.material.shape.t.h
        public void a(@o0 Matrix matrix, @o0 Path path) {
            Matrix matrix2 = this.f80697a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f80682h;
            rectF.set(this.f80683b, this.f80684c, this.f80685d, this.f80686e);
            path.arcTo(rectF, this.f80687f, this.f80688g, false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class f extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f80689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f80690c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f80691d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f80692e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f80693f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f80694g;

        public f(float f10, float f11, float f12, float f13, float f14, float f15) {
            this.f80689b = f10;
            this.f80690c = f11;
            this.f80691d = f12;
            this.f80692e = f13;
            this.f80693f = f14;
            this.f80694g = f15;
        }

        private float b() {
            return this.f80689b;
        }

        private float c() {
            return this.f80691d;
        }

        private float d() {
            return this.f80690c;
        }

        private float e() {
            return this.f80690c;
        }

        private float f() {
            return this.f80693f;
        }

        private float g() {
            return this.f80694g;
        }

        private void h(float f10) {
            this.f80689b = f10;
        }

        private void i(float f10) {
            this.f80691d = f10;
        }

        private void j(float f10) {
            this.f80690c = f10;
        }

        private void k(float f10) {
            this.f80692e = f10;
        }

        private void l(float f10) {
            this.f80693f = f10;
        }

        private void m(float f10) {
            this.f80694g = f10;
        }

        @Override // com.google.android.material.shape.t.h
        public void a(@o0 Matrix matrix, @o0 Path path) {
            Matrix matrix2 = this.f80697a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.cubicTo(this.f80689b, this.f80690c, this.f80691d, this.f80692e, this.f80693f, this.f80694g);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class g extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f80695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f80696c;

        @Override // com.google.android.material.shape.t.h
        public void a(@o0 Matrix matrix, @o0 Path path) {
            Matrix matrix2 = this.f80697a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f80695b, this.f80696c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static abstract class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Matrix f80697a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* JADX INFO: compiled from: ShapePath.java */
    public static class i extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f80698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f80699c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f80700d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f80701e;

        static void b(i iVar, float f10) {
            iVar.f80698b = f10;
        }

        static void c(i iVar, float f10) {
            iVar.f80699c = f10;
        }

        static void d(i iVar, float f10) {
            iVar.f80700d = f10;
        }

        static void e(i iVar, float f10) {
            iVar.f80701e = f10;
        }

        private float f() {
            return this.f80698b;
        }

        private float g() {
            return this.f80699c;
        }

        private float h() {
            return this.f80700d;
        }

        private float i() {
            return this.f80701e;
        }

        private void j(float f10) {
            this.f80698b = f10;
        }

        private void k(float f10) {
            this.f80699c = f10;
        }

        private void l(float f10) {
            this.f80700d = f10;
        }

        private void m(float f10) {
            this.f80701e = f10;
        }

        @Override // com.google.android.material.shape.t.h
        public void a(@o0 Matrix matrix, @o0 Path path) {
            Matrix matrix2 = this.f80697a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.quadTo(this.f80698b, this.f80699c, this.f80700d, this.f80701e);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: ShapePath.java */
    static abstract class j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Matrix f80702b = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f80703a = new Matrix();

        j() {
        }

        public abstract void a(Matrix matrix, com.google.android.material.shadow.b bVar, int i10, Canvas canvas);

        public final void b(com.google.android.material.shadow.b bVar, int i10, Canvas canvas) {
            a(f80702b, bVar, i10, canvas);
        }
    }

    public t() {
        q(0.0f, 0.0f);
    }

    private void b(float f10) {
        float f11 = this.f80666e;
        if (f11 == f10) {
            return;
        }
        float f12 = ((f10 - f11) + 360.0f) % 360.0f;
        if (f12 > f80661k) {
            return;
        }
        e eVar = new e(j(), k(), j(), k());
        eVar.f80687f = this.f80666e;
        eVar.f80688g = f12;
        this.f80669h.add(new b(eVar));
        this.f80666e = f10;
    }

    private void c(j jVar, float f10, float f11) {
        b(f10);
        this.f80669h.add(jVar);
        this.f80666e = f11;
    }

    private float h() {
        return this.f80666e;
    }

    private float i() {
        return this.f80667f;
    }

    private void s(float f10) {
        this.f80666e = f10;
    }

    private void t(float f10) {
        this.f80667f = f10;
    }

    private void u(float f10) {
        this.f80664c = f10;
    }

    private void v(float f10) {
        this.f80665d = f10;
    }

    private void w(float f10) {
        this.f80662a = f10;
    }

    private void x(float f10) {
        this.f80663b = f10;
    }

    public void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        e eVar = new e(f10, f11, f12, f13);
        eVar.f80687f = f14;
        eVar.f80688g = f15;
        this.f80668g.add(eVar);
        b bVar = new b(eVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + f80661k) % 360.0f;
        }
        c(bVar, f14, z10 ? (f80661k + f16) % 360.0f : f16);
        double d10 = f16;
        this.f80664c = (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))) + ((f10 + f12) * 0.5f);
        this.f80665d = (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))) + ((f11 + f13) * 0.5f);
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f80668g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f80668g.get(i10).a(matrix, path);
        }
    }

    boolean e() {
        return this.f80670i;
    }

    @o0
    j f(Matrix matrix) {
        b(this.f80667f);
        return new a(new ArrayList(this.f80669h), new Matrix(matrix));
    }

    public void g(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f80668g.add(new f(f10, f11, f12, f13, f14, f15));
        this.f80670i = true;
        this.f80664c = f14;
        this.f80665d = f15;
    }

    float j() {
        return this.f80664c;
    }

    float k() {
        return this.f80665d;
    }

    float l() {
        return this.f80662a;
    }

    float m() {
        return this.f80663b;
    }

    public void n(float f10, float f11) {
        g gVar = new g();
        gVar.f80695b = f10;
        gVar.f80696c = f11;
        this.f80668g.add(gVar);
        d dVar = new d(gVar, j(), k());
        c(dVar, dVar.c() + f80660j, dVar.c() + f80660j);
        this.f80664c = f10;
        this.f80665d = f11;
    }

    public void o(float f10, float f11, float f12, float f13) {
        if ((Math.abs(f10 - j()) < 0.001f && Math.abs(f11 - k()) < 0.001f) || (Math.abs(f10 - f12) < 0.001f && Math.abs(f11 - f13) < 0.001f)) {
            n(f12, f13);
            return;
        }
        g gVar = new g();
        gVar.f80695b = f10;
        gVar.f80696c = f11;
        this.f80668g.add(gVar);
        g gVar2 = new g();
        gVar2.f80695b = f12;
        gVar2.f80696c = f13;
        this.f80668g.add(gVar2);
        c cVar = new c(gVar, gVar2, j(), k());
        if (cVar.e() > 0.0f) {
            n(f10, f11);
            n(f12, f13);
        } else {
            c(cVar, cVar.d() + f80660j, cVar.c() + f80660j);
            this.f80664c = f12;
            this.f80665d = f13;
        }
    }

    public void p(float f10, float f11, float f12, float f13) {
        i iVar = new i();
        iVar.f80698b = f10;
        iVar.f80699c = f11;
        iVar.f80700d = f12;
        iVar.f80701e = f13;
        this.f80668g.add(iVar);
        this.f80670i = true;
        this.f80664c = f12;
        this.f80665d = f13;
    }

    public void q(float f10, float f11) {
        r(f10, f11, f80660j, 0.0f);
    }

    public void r(float f10, float f11, float f12, float f13) {
        this.f80662a = f10;
        this.f80663b = f11;
        this.f80664c = f10;
        this.f80665d = f11;
        this.f80666e = f12;
        this.f80667f = (f12 + f13) % 360.0f;
        this.f80668g.clear();
        this.f80669h.clear();
        this.f80670i = false;
    }

    public t(float f10, float f11) {
        q(f10, f11);
    }
}