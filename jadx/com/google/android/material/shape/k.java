package com.google.android.material.shape;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.i1;
import com.google.android.material.shape.r;
import com.google.android.material.shape.s;
import com.google.android.material.shape.t;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.BitSet;
import java.util.Objects;
import k5.a;

/* JADX INFO: compiled from: MaterialShapeDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
public class k extends Drawable implements androidx.core.graphics.drawable.i, v {
    private static final String F = "k";
    private static final float G = 0.75f;
    private static final float H = 0.25f;
    static final r I;
    public static final int L = 0;
    public static final int M = 1;
    public static final int Q = 2;
    private static final Paint X;
    private static final f[] Y;

    @q0
    private androidx.dynamicanimation.animation.o A;

    @o0
    androidx.dynamicanimation.animation.n[] B;

    @q0
    private float[] C;

    @q0
    private float[] D;

    @q0
    private e E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r.c f80525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f80526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t.j[] f80527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t.j[] f80528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BitSet f80529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f80530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f80531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Matrix f80532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Path f80533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f80534j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f80535k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final RectF f80536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Region f80537m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Region f80538n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Paint f80539o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Paint f80540p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.material.shadow.b f80541q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @o0
    private final s.b f80542r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final s f80543s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @q0
    private PorterDuffColorFilter f80544t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private PorterDuffColorFilter f80545u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f80546v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @o0
    private final RectF f80547w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f80548x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f80549y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @o0
    private r f80550z;

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    class a implements r.c {
        a() {
        }

        @Override // com.google.android.material.shape.r.c
        @o0
        public com.google.android.material.shape.e a(@o0 com.google.android.material.shape.e eVar) {
            return eVar instanceof o ? eVar : new com.google.android.material.shape.b(-k.this.b0(), eVar);
        }
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    class b implements s.b {
        b() {
        }

        @Override // com.google.android.material.shape.s.b
        public void a(@o0 t tVar, Matrix matrix, int i10) {
            k.this.f80529e.set(i10, tVar.e());
            k.this.f80527c[i10] = tVar.f(matrix);
        }

        @Override // com.google.android.material.shape.s.b
        public void b(@o0 t tVar, Matrix matrix, int i10) {
            k.this.f80529e.set(i10 + 4, tVar.e());
            k.this.f80528d[i10] = tVar.f(matrix);
        }
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    @c1({c1.a.LIBRARY_GROUP})
    public interface e {
        void a(float f10);
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    private static class f extends androidx.dynamicanimation.animation.j<k> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f80575b;

        f(int i10) {
            super(android.support.v4.media.a.a("cornerSizeAtIndex", i10));
            this.f80575b = i10;
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(@o0 k kVar) {
            if (kVar.C != null) {
                return kVar.C[this.f80575b];
            }
            return 0.0f;
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(@o0 k kVar, float f10) {
            if (kVar.C == null || kVar.C[this.f80575b] == f10) {
                return;
            }
            kVar.C[this.f80575b] = f10;
            if (kVar.E != null) {
                kVar.E.a(kVar.G());
            }
            kVar.invalidateSelf();
        }
    }

    static {
        r.b bVar = new r.b();
        int i10 = 0;
        bVar.q(0, 0.0f);
        I = bVar.m();
        Paint paint = new Paint(1);
        X = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Y = new f[4];
        while (true) {
            f[] fVarArr = Y;
            if (i10 >= fVarArr.length) {
                return;
            }
            fVarArr[i10] = new f(i10);
            i10++;
        }
    }

    public k() {
        this(new r());
    }

    private void A(@o0 Canvas canvas, @o0 Paint paint, @o0 Path path, @o0 r rVar, @q0 float[] fArr, @o0 RectF rectF) {
        float fP = p(rectF, rVar, fArr);
        if (fP < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f10 = fP * this.f80526b.f80563k;
            canvas.drawRoundRect(rectF, f10, f10, paint);
        }
    }

    @o0
    private RectF F() {
        this.f80536l.set(E());
        float fB0 = b0();
        this.f80536l.inset(fB0, fB0);
        return this.f80536l;
    }

    @c1({c1.a.LIBRARY_GROUP})
    private void U0(@o0 b0 b0Var) {
        d dVar = this.f80526b;
        if (dVar.f80553a != b0Var) {
            dVar.f80553a = b0Var;
            h1(getState(), true);
            invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float b0() {
        if (l0()) {
            return this.f80540p.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean e1() {
        return j0() || !s0();
    }

    private boolean f1(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f80526b.f80556d == null || color2 == (colorForState2 = this.f80526b.f80556d.getColorForState(iArr, (color2 = this.f80539o.getColor())))) {
            z10 = false;
        } else {
            this.f80539o.setColor(colorForState2);
            z10 = true;
        }
        if (this.f80526b.f80557e == null || color == (colorForState = this.f80526b.f80557e.getColorForState(iArr, (color = this.f80540p.getColor())))) {
            return z10;
        }
        this.f80540p.setColor(colorForState);
        return true;
    }

    private void g1(int[] iArr) {
        h1(iArr, false);
    }

    private void h1(int[] iArr, boolean z10) {
        RectF rectFE = E();
        if (!this.f80526b.f80553a.f() || rectFE.isEmpty()) {
            return;
        }
        boolean z11 = z10 | (this.A == null);
        if (this.C == null) {
            this.C = new float[4];
        }
        r rVarB = this.f80526b.f80553a.b(iArr);
        boolean z12 = p5.a.a(this.C) && rVarB.E(E());
        this.f80549y = z12;
        if (!z12) {
            this.f80530f = true;
            this.f80531g = true;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            float fA = this.f80543s.h(i10, rVarB).a(rectFE);
            if (z11) {
                this.C[i10] = fA;
            }
            androidx.dynamicanimation.animation.n nVar = this.B[i10];
            if (nVar != null) {
                nVar.C(fA);
                if (z11) {
                    this.B[i10].H();
                }
            }
        }
        if (z11) {
            invalidateSelf();
        }
    }

    private void i1() {
        this.f80550z = f().G(this.f80525a);
        float[] fArr = this.C;
        if (fArr == null) {
            this.D = null;
            return;
        }
        if (this.D == null) {
            this.D = new float[fArr.length];
        }
        float fB0 = b0();
        int i10 = 0;
        while (true) {
            float[] fArr2 = this.C;
            if (i10 >= fArr2.length) {
                return;
            }
            this.D[i10] = Math.max(0.0f, fArr2[i10] - fB0);
            i10++;
        }
    }

    private boolean j0() {
        d dVar = this.f80526b;
        int i10 = dVar.f80569q;
        if (i10 == 1 || dVar.f80570r <= 0) {
            return false;
        }
        return i10 == 2 || x0();
    }

    private boolean j1() {
        PorterDuffColorFilter porterDuffColorFilter = this.f80544t;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f80545u;
        d dVar = this.f80526b;
        this.f80544t = s(dVar.f80559g, dVar.f80560h, this.f80539o, true);
        d dVar2 = this.f80526b;
        this.f80545u = s(dVar2.f80558f, dVar2.f80560h, this.f80540p, false);
        d dVar3 = this.f80526b;
        if (dVar3.f80573u) {
            this.f80541q.e(dVar3.f80559g.getColorForState(getState(), 0));
        }
        return (Objects.equals(porterDuffColorFilter, this.f80544t) && Objects.equals(porterDuffColorFilter2, this.f80545u)) ? false : true;
    }

    @q0
    private PorterDuffColorFilter k(@o0 Paint paint, boolean z10) {
        if (!z10) {
            return null;
        }
        int color = paint.getColor();
        int iT = t(color);
        this.f80546v = iT;
        if (iT != color) {
            return new PorterDuffColorFilter(iT, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private boolean k0() {
        Paint.Style style = this.f80526b.f80574v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private void k1() {
        float fI0 = i0();
        this.f80526b.f80570r = (int) Math.ceil(0.75f * fI0);
        this.f80526b.f80571s = (int) Math.ceil(fI0 * H);
        j1();
        if (e1()) {
            invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    private void l(@o0 RectF rectF, @o0 Path path) {
        m(rectF, path);
        if (this.f80526b.f80562j != 1.0f) {
            this.f80532h.reset();
            Matrix matrix = this.f80532h;
            float f10 = this.f80526b.f80562j;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f80532h);
        }
        path.computeBounds(this.f80547w, true);
    }

    private boolean l0() {
        Paint.Style style = this.f80526b.f80574v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f80540p.getStrokeWidth() > 0.0f;
    }

    private void n0() {
        super.invalidateSelf();
    }

    private boolean o0() {
        for (androidx.dynamicanimation.animation.n nVar : this.B) {
            if (nVar != null && nVar.m()) {
                return true;
            }
        }
        return false;
    }

    private float p(@o0 RectF rectF, @o0 r rVar, @q0 float[] fArr) {
        if (fArr == null) {
            if (rVar.E(rectF)) {
                return rVar.A().a(rectF);
            }
            return -1.0f;
        }
        if (this.f80549y) {
            return fArr[0];
        }
        return -1.0f;
    }

    private void q() {
        this.f80543s.f(this.f80550z, this.D, this.f80526b.f80563k, F(), null, this.f80534j);
    }

    @o0
    private PorterDuffColorFilter r(@o0 ColorStateList colorStateList, @o0 PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = t(colorForState);
        }
        this.f80546v = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    @o0
    private PorterDuffColorFilter s(@q0 ColorStateList colorStateList, @q0 PorterDuff.Mode mode, @o0 Paint paint, boolean z10) {
        return (colorStateList == null || mode == null) ? k(paint, z10) : r(colorStateList, mode, z10);
    }

    @o0
    public static k u(Context context) {
        return w(context, 0.0f, null);
    }

    private void u0(@o0 Canvas canvas) {
        if (j0()) {
            canvas.save();
            w0(canvas);
            if (!this.f80548x) {
                x(canvas);
                canvas.restore();
                return;
            }
            Rect bounds = getBounds();
            int iWidth = (int) (this.f80547w.width() - bounds.width());
            int iHeight = (int) (this.f80547w.height() - bounds.height());
            if (iWidth < 0 || iHeight < 0) {
                StringBuilder sbA = i1.a("Invalid shadow bounds. Check that the treatments result in a valid path. extra width: ", iWidth, " extra height: ", iHeight, " path bounds: ");
                sbA.append(this.f80547w);
                throw new IllegalStateException(sbA.toString());
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(androidx.compose.runtime.composer.gapbuffer.b.a(this.f80526b.f80570r, 2, (int) this.f80547w.width(), iWidth), androidx.compose.runtime.composer.gapbuffer.b.a(this.f80526b.f80570r, 2, (int) this.f80547w.height(), iHeight), Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            int i10 = bounds.left;
            int i11 = this.f80526b.f80570r;
            float f10 = (i10 - i11) - iWidth;
            float f11 = (bounds.top - i11) - iHeight;
            canvas2.translate(-f10, -f11);
            x(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f10, f11, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    @o0
    public static k v(@o0 Context context, float f10) {
        return w(context, f10, null);
    }

    private static int v0(int i10, int i11) {
        return ((i11 + (i11 >>> 7)) * i10) >>> 8;
    }

    @o0
    public static k w(@o0 Context context, float f10, @q0 ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(com.google.android.material.color.u.c(context, a.c.f104679s2, k.class.getSimpleName()));
        }
        k kVar = new k();
        kVar.m0(context);
        kVar.D0(colorStateList);
        kVar.C0(f10);
        return kVar;
    }

    private void w0(@o0 Canvas canvas) {
        canvas.translate(U(), V());
    }

    private void x(@o0 Canvas canvas) {
        this.f80529e.cardinality();
        if (this.f80526b.f80571s != 0) {
            canvas.drawPath(this.f80533i, this.f80541q.d());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f80527c[i10].b(this.f80541q, this.f80526b.f80570r, canvas);
            this.f80528d[i10].b(this.f80541q, this.f80526b.f80570r, canvas);
        }
        if (this.f80548x) {
            int iU = U();
            int iV = V();
            canvas.translate(-iU, -iV);
            canvas.drawPath(this.f80533i, X);
            canvas.translate(iU, iV);
        }
    }

    private void y(@o0 Canvas canvas) {
        A(canvas, this.f80539o, this.f80533i, this.f80526b.f80553a.d(), this.C, E());
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void A0(@o0 androidx.dynamicanimation.animation.o oVar) {
        if (this.A == oVar) {
            return;
        }
        this.A = oVar;
        int i10 = 0;
        while (true) {
            androidx.dynamicanimation.animation.n[] nVarArr = this.B;
            if (i10 >= nVarArr.length) {
                h1(getState(), true);
                invalidateSelf();
                return;
            }
            if (nVarArr[i10] == null) {
                nVarArr[i10] = new androidx.dynamicanimation.animation.n(this, Y[i10]);
            }
            androidx.dynamicanimation.animation.n nVar = this.B[i10];
            androidx.dynamicanimation.animation.o oVar2 = new androidx.dynamicanimation.animation.o();
            oVar2.g(oVar.c());
            oVar2.i(oVar.e());
            nVar.G(oVar2);
            i10++;
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    protected void B(@o0 Canvas canvas) {
        A(canvas, this.f80540p, this.f80534j, this.f80550z, this.D, F());
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void B0(boolean z10) {
        this.f80543s.p(z10);
    }

    public float C() {
        float[] fArr = this.C;
        return fArr != null ? fArr[2] : this.f80526b.f80553a.d().s().a(E());
    }

    public void C0(float f10) {
        d dVar = this.f80526b;
        if (dVar.f80567o != f10) {
            dVar.f80567o = f10;
            k1();
        }
    }

    public float D() {
        float[] fArr = this.C;
        return fArr != null ? fArr[1] : this.f80526b.f80553a.d().u().a(E());
    }

    public void D0(@q0 ColorStateList colorStateList) {
        d dVar = this.f80526b;
        if (dVar.f80556d != colorStateList) {
            dVar.f80556d = colorStateList;
            onStateChange(getState());
        }
    }

    @o0
    protected RectF E() {
        this.f80535k.set(getBounds());
        return this.f80535k;
    }

    public void E0(float f10) {
        d dVar = this.f80526b;
        if (dVar.f80563k != f10) {
            dVar.f80563k = f10;
            this.f80530f = true;
            this.f80531g = true;
            invalidateSelf();
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void F0(@q0 e eVar) {
        this.E = eVar;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public float G() {
        float[] fArr = this.C;
        if (fArr != null) {
            return (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
        }
        RectF rectFE = E();
        return (((this.f80543s.h(2, f()).a(rectFE) + this.f80543s.h(3, f()).a(rectFE)) - this.f80543s.h(1, f()).a(rectFE)) - this.f80543s.h(0, f()).a(rectFE)) / 2.0f;
    }

    public void G0(int i10, int i11, int i12, int i13) {
        d dVar = this.f80526b;
        if (dVar.f80561i == null) {
            dVar.f80561i = new Rect();
        }
        this.f80526b.f80561i.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    @q0
    @c1({c1.a.LIBRARY_GROUP})
    public androidx.dynamicanimation.animation.o H() {
        return this.A;
    }

    public void H0(Paint.Style style) {
        this.f80526b.f80574v = style;
        super.invalidateSelf();
    }

    public float I() {
        return this.f80526b.f80567o;
    }

    public void I0(float f10) {
        d dVar = this.f80526b;
        if (dVar.f80566n != f10) {
            dVar.f80566n = f10;
            k1();
        }
    }

    @q0
    public ColorStateList J() {
        return this.f80526b.f80556d;
    }

    public void J0(float f10) {
        d dVar = this.f80526b;
        if (dVar.f80562j != f10) {
            dVar.f80562j = f10;
            invalidateSelf();
        }
    }

    public float K() {
        return this.f80526b.f80563k;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void K0(boolean z10) {
        this.f80548x = z10;
    }

    public Paint.Style L() {
        return this.f80526b.f80574v;
    }

    public void L0(int i10) {
        this.f80541q.e(i10);
        this.f80526b.f80573u = false;
        super.invalidateSelf();
    }

    public float M() {
        return this.f80526b.f80566n;
    }

    public void M0(int i10) {
        d dVar = this.f80526b;
        if (dVar.f80572t != i10) {
            dVar.f80572t = i10;
            super.invalidateSelf();
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    public Path N() {
        return this.f80533i;
    }

    public void N0(int i10) {
        d dVar = this.f80526b;
        if (dVar.f80569q != i10) {
            dVar.f80569q = i10;
            super.invalidateSelf();
        }
    }

    @Deprecated
    public void O(int i10, int i11, @o0 Path path) {
        m(new RectF(0.0f, 0.0f, i10, i11), path);
    }

    @Deprecated
    public void O0(int i10) {
        C0(i10);
    }

    @androidx.annotation.l
    public int P() {
        return this.f80546v;
    }

    @Deprecated
    public void P0(boolean z10) {
        N0(!z10 ? 1 : 0);
    }

    public float Q() {
        return this.f80526b.f80562j;
    }

    @Deprecated
    public void Q0(int i10) {
        this.f80526b.f80570r = i10;
    }

    public int R() {
        return this.f80526b.f80572t;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void R0(int i10) {
        d dVar = this.f80526b;
        if (dVar.f80571s != i10) {
            dVar.f80571s = i10;
            super.invalidateSelf();
        }
    }

    public int S() {
        return this.f80526b.f80569q;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void S0(@o0 q qVar) {
        if (qVar instanceof r) {
            n((r) qVar);
        } else {
            U0((b0) qVar);
        }
    }

    @Deprecated
    public int T() {
        return (int) I();
    }

    @Deprecated
    public void T0(@o0 u uVar) {
        n(uVar);
    }

    public int U() {
        return (int) (Math.sin(Math.toRadians(r0.f80572t)) * ((double) this.f80526b.f80571s));
    }

    public int V() {
        return (int) (Math.cos(Math.toRadians(r0.f80572t)) * ((double) this.f80526b.f80571s));
    }

    public void V0(float f10, @androidx.annotation.l int i10) {
        a1(f10);
        X0(ColorStateList.valueOf(i10));
    }

    public int W() {
        return this.f80526b.f80570r;
    }

    public void W0(float f10, @q0 ColorStateList colorStateList) {
        a1(f10);
        X0(colorStateList);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public int X() {
        return this.f80526b.f80571s;
    }

    public void X0(@q0 ColorStateList colorStateList) {
        d dVar = this.f80526b;
        if (dVar.f80557e != colorStateList) {
            dVar.f80557e = colorStateList;
            onStateChange(getState());
        }
    }

    @q0
    @Deprecated
    public u Y() {
        r rVarF = f();
        if (rVarF instanceof u) {
            return (u) rVarF;
        }
        return null;
    }

    public void Y0(@androidx.annotation.l int i10) {
        Z0(ColorStateList.valueOf(i10));
    }

    @q0
    @c1({c1.a.LIBRARY_GROUP})
    public b0 Z() {
        q qVar = this.f80526b.f80553a;
        if (qVar instanceof b0) {
            return (b0) qVar;
        }
        return null;
    }

    public void Z0(ColorStateList colorStateList) {
        this.f80526b.f80558f = colorStateList;
        j1();
        super.invalidateSelf();
    }

    @q0
    public ColorStateList a0() {
        return this.f80526b.f80557e;
    }

    public void a1(float f10) {
        this.f80526b.f80564l = f10;
        invalidateSelf();
    }

    public void b1(float f10) {
        d dVar = this.f80526b;
        if (dVar.f80568p != f10) {
            dVar.f80568p = f10;
            k1();
        }
    }

    @q0
    public ColorStateList c0() {
        return this.f80526b.f80558f;
    }

    public void c1(boolean z10) {
        d dVar = this.f80526b;
        if (dVar.f80573u != z10) {
            dVar.f80573u = z10;
            invalidateSelf();
        }
    }

    public float d0() {
        return this.f80526b.f80564l;
    }

    public void d1(float f10) {
        b1(f10 - I());
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        this.f80539o.setColorFilter(this.f80544t);
        int alpha = this.f80539o.getAlpha();
        this.f80539o.setAlpha(v0(alpha, this.f80526b.f80565m));
        this.f80540p.setColorFilter(this.f80545u);
        this.f80540p.setStrokeWidth(this.f80526b.f80564l);
        int alpha2 = this.f80540p.getAlpha();
        this.f80540p.setAlpha(v0(alpha2, this.f80526b.f80565m));
        boolean zE1 = e1();
        if (k0()) {
            if (this.f80530f) {
                if (zE1) {
                    l(E(), this.f80533i);
                }
                this.f80530f = false;
            }
            u0(canvas);
            y(canvas);
        }
        if (l0()) {
            if (this.f80531g) {
                i1();
                if (zE1) {
                    q();
                }
                this.f80531g = false;
            }
            B(canvas);
        }
        this.f80539o.setAlpha(alpha);
        this.f80540p.setAlpha(alpha2);
    }

    @q0
    public ColorStateList e0() {
        return this.f80526b.f80559g;
    }

    @Override // com.google.android.material.shape.v
    @o0
    public r f() {
        return this.f80526b.f80553a.d();
    }

    public float f0() {
        float[] fArr = this.C;
        return fArr != null ? fArr[3] : this.f80526b.f80553a.d().A().a(E());
    }

    public float g0() {
        float[] fArr = this.C;
        return fArr != null ? fArr[0] : this.f80526b.f80553a.d().C().a(E());
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f80526b.f80565m;
    }

    @Override // android.graphics.drawable.Drawable
    @q0
    public Drawable.ConstantState getConstantState() {
        return this.f80526b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@o0 Outline outline) {
        if (this.f80526b.f80569q == 2) {
            return;
        }
        RectF rectFE = E();
        if (rectFE.isEmpty()) {
            return;
        }
        float fP = p(rectFE, this.f80526b.f80553a.d(), this.C);
        if (fP >= 0.0f) {
            outline.setRoundRect(getBounds(), fP * this.f80526b.f80563k);
            return;
        }
        if (this.f80530f) {
            l(rectFE, this.f80533i);
            this.f80530f = false;
        }
        com.google.android.material.drawable.d.l(outline, this.f80533i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@o0 Rect rect) {
        Rect rect2 = this.f80526b.f80561i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f80537m.set(getBounds());
        l(E(), this.f80533i);
        this.f80538n.setPath(this.f80533i, this.f80537m);
        this.f80537m.op(this.f80538n, Region.Op.DIFFERENCE);
        return this.f80537m;
    }

    public float h0() {
        return this.f80526b.f80568p;
    }

    public float i0() {
        return h0() + I();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f80530f = true;
        this.f80531g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f80526b.f80559g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f80526b.f80558f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f80526b.f80557e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f80526b.f80556d;
        return (colorStateList4 != null && colorStateList4.isStateful()) || this.f80526b.f80553a.f();
    }

    @c1({c1.a.LIBRARY_GROUP})
    protected final void m(@o0 RectF rectF, @o0 Path path) {
        this.f80543s.f(this.f80526b.f80553a.d(), this.C, this.f80526b.f80563k, rectF, this.f80542r, path);
    }

    public void m0(Context context) {
        this.f80526b.f80554b = new n5.a(context);
        k1();
    }

    @Override // android.graphics.drawable.Drawable
    @o0
    public Drawable mutate() {
        this.f80526b = new d(this.f80526b);
        return this;
    }

    @Override // com.google.android.material.shape.v
    public void n(@o0 r rVar) {
        this.f80526b.f80553a = rVar;
        this.C = null;
        this.D = null;
        invalidateSelf();
    }

    @c1({c1.a.LIBRARY_GROUP})
    public float o() {
        float fP = p(E(), this.f80526b.f80553a.d(), this.C);
        return fP >= 0.0f ? fP * this.f80526b.f80563k : fP;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f80530f = true;
        this.f80531g = true;
        super.onBoundsChange(rect);
        if (!this.f80526b.f80553a.f() || rect.isEmpty()) {
            return;
        }
        h1(getState(), true ^ o0());
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.z.b
    protected boolean onStateChange(int[] iArr) {
        if (this.f80526b.f80553a.f()) {
            h1(iArr, false);
        }
        boolean z10 = f1(iArr) || j1();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    public boolean p0() {
        n5.a aVar = this.f80526b.f80554b;
        return aVar != null && aVar.l();
    }

    public boolean q0() {
        return this.f80526b.f80554b != null;
    }

    public boolean r0(int i10, int i11) {
        return getTransparentRegion().contains(i10, i11);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean s0() {
        if (this.f80526b.f80553a.b(getState()).E(E())) {
            return this.C == null || this.f80549y;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@g0(from = 0, to = 255) int i10) {
        d dVar = this.f80526b;
        if (dVar.f80565m != i10) {
            dVar.f80565m = i10;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@q0 ColorFilter colorFilter) {
        this.f80526b.f80555c = colorFilter;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTint(@androidx.annotation.l int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTintList(@q0 ColorStateList colorStateList) {
        this.f80526b.f80559g = colorStateList;
        j1();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTintMode(@q0 PorterDuff.Mode mode) {
        d dVar = this.f80526b;
        if (dVar.f80560h != mode) {
            dVar.f80560h = mode;
            j1();
            super.invalidateSelf();
        }
    }

    @androidx.annotation.l
    @c1({c1.a.LIBRARY_GROUP})
    protected int t(@androidx.annotation.l int i10) {
        float fM = M() + i0();
        n5.a aVar = this.f80526b.f80554b;
        return aVar != null ? aVar.e(i10, fM) : i10;
    }

    @Deprecated
    public boolean t0() {
        int i10 = this.f80526b.f80569q;
        return i10 == 0 || i10 == 2;
    }

    public boolean x0() {
        return (s0() || this.f80533i.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void y0(float f10) {
        n(this.f80526b.f80553a.a(f10));
    }

    @c1({c1.a.LIBRARY_GROUP})
    protected void z(@o0 Canvas canvas, @o0 Paint paint, @o0 Path path, @o0 RectF rectF) {
        A(canvas, paint, path, this.f80526b.f80553a.d(), this.C, rectF);
    }

    public void z0(@o0 com.google.android.material.shape.e eVar) {
        n(this.f80526b.f80553a.c(eVar));
    }

    @Deprecated
    public k(@o0 u uVar) {
        this((r) uVar);
    }

    public k(@o0 r rVar) {
        this(new d(rVar, null));
    }

    @c1({c1.a.LIBRARY_GROUP})
    public k(@o0 q qVar) {
        this(new d(qVar, null));
    }

    @c1({c1.a.LIBRARY_GROUP})
    protected k(@o0 d dVar) {
        this.f80525a = new a();
        this.f80527c = new t.j[4];
        this.f80528d = new t.j[4];
        this.f80529e = new BitSet(8);
        this.f80532h = new Matrix();
        this.f80533i = new Path();
        this.f80534j = new Path();
        this.f80535k = new RectF();
        this.f80536l = new RectF();
        this.f80537m = new Region();
        this.f80538n = new Region();
        Paint paint = new Paint(1);
        this.f80539o = paint;
        Paint paint2 = new Paint(1);
        this.f80540p = paint2;
        this.f80541q = new com.google.android.material.shadow.b();
        this.f80543s = s.m();
        this.f80547w = new RectF();
        this.f80548x = true;
        this.f80549y = true;
        this.B = new androidx.dynamicanimation.animation.n[4];
        this.f80526b = dVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        j1();
        f1(getState());
        this.f80542r = new b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    @c1({c1.a.LIBRARY_GROUP})
    public static class d extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        q f80553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        n5.a f80554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        ColorFilter f80555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        ColorStateList f80556d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        ColorStateList f80557e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        ColorStateList f80558f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @q0
        ColorStateList f80559g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @q0
        PorterDuff.Mode f80560h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @q0
        Rect f80561i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f80562j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f80563k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f80564l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f80565m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        float f80566n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f80567o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f80568p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f80569q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f80570r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f80571s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f80572t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f80573u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Paint.Style f80574v;

        public d(@o0 q qVar, @q0 n5.a aVar) {
            this.f80556d = null;
            this.f80557e = null;
            this.f80558f = null;
            this.f80559g = null;
            this.f80560h = PorterDuff.Mode.SRC_IN;
            this.f80561i = null;
            this.f80562j = 1.0f;
            this.f80563k = 1.0f;
            this.f80565m = 255;
            this.f80566n = 0.0f;
            this.f80567o = 0.0f;
            this.f80568p = 0.0f;
            this.f80569q = 0;
            this.f80570r = 0;
            this.f80571s = 0;
            this.f80572t = 0;
            this.f80573u = false;
            this.f80574v = Paint.Style.FILL_AND_STROKE;
            this.f80553a = qVar;
            this.f80554b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable() {
            k kVar = new k(this);
            kVar.f80530f = true;
            kVar.f80531g = true;
            return kVar;
        }

        public d(@o0 d dVar) {
            this.f80556d = null;
            this.f80557e = null;
            this.f80558f = null;
            this.f80559g = null;
            this.f80560h = PorterDuff.Mode.SRC_IN;
            this.f80561i = null;
            this.f80562j = 1.0f;
            this.f80563k = 1.0f;
            this.f80565m = 255;
            this.f80566n = 0.0f;
            this.f80567o = 0.0f;
            this.f80568p = 0.0f;
            this.f80569q = 0;
            this.f80570r = 0;
            this.f80571s = 0;
            this.f80572t = 0;
            this.f80573u = false;
            this.f80574v = Paint.Style.FILL_AND_STROKE;
            this.f80553a = dVar.f80553a;
            this.f80554b = dVar.f80554b;
            this.f80564l = dVar.f80564l;
            this.f80555c = dVar.f80555c;
            this.f80556d = dVar.f80556d;
            this.f80557e = dVar.f80557e;
            this.f80560h = dVar.f80560h;
            this.f80559g = dVar.f80559g;
            this.f80565m = dVar.f80565m;
            this.f80562j = dVar.f80562j;
            this.f80571s = dVar.f80571s;
            this.f80569q = dVar.f80569q;
            this.f80573u = dVar.f80573u;
            this.f80563k = dVar.f80563k;
            this.f80566n = dVar.f80566n;
            this.f80567o = dVar.f80567o;
            this.f80568p = dVar.f80568p;
            this.f80570r = dVar.f80570r;
            this.f80572t = dVar.f80572t;
            this.f80558f = dVar.f80558f;
            this.f80574v = dVar.f80574v;
            if (dVar.f80561i != null) {
                this.f80561i = new Rect(dVar.f80561i);
            }
        }
    }

    public k(@o0 Context context, @q0 AttributeSet attributeSet, @androidx.annotation.f int i10, @h1 int i11) {
        this(r.l(context, attributeSet, i10, i11, 0).m());
    }
}