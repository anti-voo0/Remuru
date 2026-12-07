package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Looper;
import androidx.annotation.c1;
import androidx.annotation.l1;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class s {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected static final int f80638m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected static final int f80639n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected static final int f80640o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected static final int f80641p = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t[] f80642a = new t[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix[] f80643b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix[] f80644c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PointF f80645d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f80646e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f80647f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t f80648g = new t();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f80649h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f80650i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f80651j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Path f80652k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f80653l = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final s f80654a = new s();

        private a() {
        }
    }

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    @c1({c1.a.LIBRARY_GROUP})
    public interface b {
        void a(t tVar, Matrix matrix, int i10);

        void b(t tVar, Matrix matrix, int i10);
    }

    /* JADX INFO: compiled from: ShapeAppearancePathProvider.java */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        public final r f80655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        public final Path f80656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @o0
        public final RectF f80657c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        public final b f80658d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f80659e;

        c(@o0 r rVar, float f10, RectF rectF, @q0 b bVar, Path path) {
            this.f80658d = bVar;
            this.f80655a = rVar;
            this.f80659e = f10;
            this.f80657c = rectF;
            this.f80656b = path;
        }
    }

    public s() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f80642a[i10] = new t();
            this.f80643b[i10] = new Matrix();
            this.f80644c[i10] = new Matrix();
        }
    }

    private float a(int i10) {
        return ((i10 + 1) % 4) * 90;
    }

    private void b(@o0 c cVar, int i10) {
        this.f80649h[0] = this.f80642a[i10].l();
        this.f80649h[1] = this.f80642a[i10].m();
        this.f80643b[i10].mapPoints(this.f80649h);
        if (i10 == 0) {
            Path path = cVar.f80656b;
            float[] fArr = this.f80649h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f80656b;
            float[] fArr2 = this.f80649h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f80642a[i10].d(this.f80643b[i10], cVar.f80656b);
        b bVar = cVar.f80658d;
        if (bVar != null) {
            bVar.a(this.f80642a[i10], this.f80643b[i10], i10);
        }
    }

    private void c(@o0 c cVar, int i10) {
        int i11 = (i10 + 1) % 4;
        this.f80649h[0] = this.f80642a[i10].j();
        this.f80649h[1] = this.f80642a[i10].k();
        this.f80643b[i10].mapPoints(this.f80649h);
        this.f80650i[0] = this.f80642a[i11].l();
        this.f80650i[1] = this.f80642a[i11].m();
        this.f80643b[i11].mapPoints(this.f80650i);
        float f10 = this.f80649h[0];
        float[] fArr = this.f80650i;
        float fMax = Math.max(((float) Math.hypot(f10 - fArr[0], r1[1] - fArr[1])) - 0.001f, 0.0f);
        float fJ = j(cVar.f80657c, i10);
        this.f80648g.q(0.0f, 0.0f);
        h hVarK = k(i10, cVar.f80655a);
        hVarK.b(fMax, fJ, cVar.f80659e, this.f80648g);
        this.f80651j.reset();
        this.f80648g.d(this.f80644c[i10], this.f80651j);
        if (this.f80653l && (hVarK.a() || n(this.f80651j, i10) || n(this.f80651j, i11))) {
            Path path = this.f80651j;
            path.op(path, this.f80647f, Path.Op.DIFFERENCE);
            this.f80649h[0] = this.f80648g.l();
            this.f80649h[1] = this.f80648g.m();
            this.f80644c[i10].mapPoints(this.f80649h);
            Path path2 = this.f80646e;
            float[] fArr2 = this.f80649h;
            path2.moveTo(fArr2[0], fArr2[1]);
            this.f80648g.d(this.f80644c[i10], this.f80646e);
        } else {
            this.f80648g.d(this.f80644c[i10], cVar.f80656b);
        }
        b bVar = cVar.f80658d;
        if (bVar != null) {
            bVar.b(this.f80648g, this.f80644c[i10], i10);
        }
    }

    private void g(int i10, @o0 RectF rectF, @o0 PointF pointF) {
        if (i10 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i10 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i10 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    private f i(int i10, @o0 r rVar) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? rVar.B() : rVar.z() : rVar.r() : rVar.t();
    }

    private float j(@o0 RectF rectF, int i10) {
        float[] fArr = this.f80649h;
        t tVar = this.f80642a[i10];
        fArr[0] = tVar.f80664c;
        fArr[1] = tVar.f80665d;
        this.f80643b[i10].mapPoints(fArr);
        return (i10 == 1 || i10 == 3) ? Math.abs(rectF.centerX() - this.f80649h[0]) : Math.abs(rectF.centerY() - this.f80649h[1]);
    }

    private h k(int i10, @o0 r rVar) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? rVar.x() : rVar.y() : rVar.w() : rVar.q();
    }

    @c1({c1.a.LIBRARY_GROUP})
    @l1
    @o0
    public static s l() {
        return a.f80654a;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public static s m() {
        return Looper.getMainLooper().getThread() == Thread.currentThread() ? a.f80654a : new s();
    }

    private boolean n(Path path, int i10) {
        this.f80652k.reset();
        this.f80642a[i10].d(this.f80643b[i10], this.f80652k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f80652k.computeBounds(rectF, true);
        path.op(this.f80652k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    private void o(@o0 c cVar, int i10, @q0 float[] fArr) {
        i(i10, cVar.f80655a).c(this.f80642a[i10], 90.0f, cVar.f80659e, cVar.f80657c, fArr == null ? h(i10, cVar.f80655a) : new com.google.android.material.shape.c(fArr[i10]));
        float fA = a(i10);
        this.f80643b[i10].reset();
        g(i10, cVar.f80657c, this.f80645d);
        Matrix matrix = this.f80643b[i10];
        PointF pointF = this.f80645d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f80643b[i10].preRotate(fA);
    }

    private void q(int i10) {
        this.f80649h[0] = this.f80642a[i10].j();
        this.f80649h[1] = this.f80642a[i10].k();
        this.f80643b[i10].mapPoints(this.f80649h);
        float fA = a(i10);
        this.f80644c[i10].reset();
        Matrix matrix = this.f80644c[i10];
        float[] fArr = this.f80649h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f80644c[i10].preRotate(fA);
    }

    public void d(r rVar, float f10, RectF rectF, @o0 Path path) {
        e(rVar, f10, rectF, null, path);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void e(r rVar, float f10, RectF rectF, b bVar, @o0 Path path) {
        f(rVar, null, f10, rectF, bVar, path);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void f(@o0 r rVar, @q0 float[] fArr, float f10, RectF rectF, b bVar, @o0 Path path) {
        path.rewind();
        this.f80646e.rewind();
        this.f80647f.rewind();
        this.f80647f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(rVar, f10, rectF, bVar, path);
        for (int i10 = 0; i10 < 4; i10++) {
            o(cVar, i10, fArr);
            q(i10);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            b(cVar, i11);
            c(cVar, i11);
        }
        path.close();
        this.f80646e.close();
        if (this.f80646e.isEmpty()) {
            return;
        }
        path.op(this.f80646e, Path.Op.UNION);
    }

    @o0
    e h(int i10, @o0 r rVar) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? rVar.C() : rVar.A() : rVar.s() : rVar.u();
    }

    void p(boolean z10) {
        this.f80653l = z10;
    }
}