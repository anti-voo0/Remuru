package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.c1;
import androidx.appcompat.widget.j1;
import d.a;

/* JADX INFO: compiled from: AppCompatDrawableManager.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public final class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f3014c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static s f3016e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j1 f3017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3013b = "AppCompatDrawableManag";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final PorterDuff.Mode f3015d = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: compiled from: AppCompatDrawableManager.java */
    class a implements j1.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f3018a = {a.f.f95803y0, a.f.f95799w0, a.f.f95754a};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f3019b = {a.f.f95802y, a.f.f95769h0, a.f.F, a.f.A, a.f.B, a.f.E, a.f.D};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f3020c = {a.f.f95797v0, a.f.f95801x0, a.f.f95788r, a.f.f95789r0, a.f.f95791s0, a.f.f95793t0, a.f.f95795u0};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f3021d = {a.f.X, a.f.f95784p, a.f.W};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f3022e = {a.f.f95785p0, a.f.f95805z0};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f3023f = {a.f.f95760d, a.f.f95772j, a.f.f95762e, a.f.f95774k};

        a() {
        }

        private boolean f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(@androidx.annotation.o0 Context context) {
            return h(context, 0);
        }

        private ColorStateList h(@androidx.annotation.o0 Context context, @androidx.annotation.l int i10) {
            int iD = r1.d(context, a.b.G0);
            return new ColorStateList(new int[][]{r1.f3004c, r1.f3007f, r1.f3005d, r1.f3011j}, new int[]{r1.c(context, a.b.E0), androidx.core.graphics.h.v(iD, i10), androidx.core.graphics.h.v(iD, i10), i10});
        }

        private ColorStateList i(@androidx.annotation.o0 Context context) {
            return h(context, r1.d(context, a.b.C0));
        }

        private ColorStateList j(@androidx.annotation.o0 Context context) {
            return h(context, r1.d(context, a.b.E0));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListF = r1.f(context, a.b.L0);
            if (colorStateListF == null || !colorStateListF.isStateful()) {
                iArr[0] = r1.f3004c;
                iArr2[0] = r1.c(context, a.b.L0);
                iArr[1] = r1.f3008g;
                iArr2[1] = r1.d(context, a.b.F0);
                iArr[2] = r1.f3011j;
                iArr2[2] = r1.d(context, a.b.L0);
            } else {
                int[] iArr3 = r1.f3004c;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListF.getColorForState(iArr3, 0);
                iArr[1] = r1.f3008g;
                iArr2[1] = r1.d(context, a.b.F0);
                iArr[2] = r1.f3011j;
                iArr2[2] = colorStateListF.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(@androidx.annotation.o0 j1 j1Var, @androidx.annotation.o0 Context context, @androidx.annotation.q int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawableJ = j1Var.j(context, a.f.f95777l0);
            Drawable drawableJ2 = j1Var.j(context, a.f.f95779m0);
            if ((drawableJ instanceof BitmapDrawable) && drawableJ.getIntrinsicWidth() == dimensionPixelSize && drawableJ.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableJ;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableJ.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableJ.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableJ2 instanceof BitmapDrawable) && drawableJ2.getIntrinsicWidth() == dimensionPixelSize && drawableJ2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableJ2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableJ2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableJ2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = s.f3015d;
            }
            drawableMutate.setColorFilter(s.e(i10, mode));
        }

        @Override // androidx.appcompat.widget.j1.f
        public Drawable a(@androidx.annotation.o0 j1 j1Var, @androidx.annotation.o0 Context context, int i10) {
            if (i10 == a.f.f95786q) {
                return new LayerDrawable(new Drawable[]{j1Var.j(context, a.f.f95784p), j1Var.j(context, a.f.f95788r)});
            }
            if (i10 == a.f.Z) {
                return l(j1Var, context, a.e.f95717h0);
            }
            if (i10 == a.f.Y) {
                return l(j1Var, context, a.e.f95719i0);
            }
            if (i10 == a.f.f95755a0) {
                return l(j1Var, context, a.e.f95721j0);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.j1.f
        public ColorStateList b(@androidx.annotation.o0 Context context, int i10) {
            if (i10 == a.f.f95794u) {
                return androidx.core.content.e.getColorStateList(context, a.d.f95692v);
            }
            if (i10 == a.f.f95783o0) {
                return androidx.core.content.e.getColorStateList(context, a.d.f95698y);
            }
            if (i10 == a.f.f95781n0) {
                return k(context);
            }
            if (i10 == a.f.f95770i) {
                return j(context);
            }
            if (i10 == a.f.f95758c) {
                return h(context, 0);
            }
            if (i10 == a.f.f95768h) {
                return i(context);
            }
            if (i10 == a.f.f95773j0 || i10 == a.f.f95775k0) {
                return androidx.core.content.e.getColorStateList(context, a.d.f95696x);
            }
            if (f(this.f3019b, i10)) {
                return r1.f(context, a.b.H0);
            }
            if (f(this.f3022e, i10)) {
                return androidx.core.content.e.getColorStateList(context, a.d.f95690u);
            }
            if (f(this.f3023f, i10)) {
                return androidx.core.content.e.getColorStateList(context, a.d.f95688t);
            }
            if (i10 == a.f.f95767g0) {
                return androidx.core.content.e.getColorStateList(context, a.d.f95694w);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.j1.f
        public PorterDuff.Mode c(int i10) {
            if (i10 == a.f.f95781n0) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.j1.f
        public boolean d(@androidx.annotation.o0 Context context, int i10, @androidx.annotation.o0 Drawable drawable) {
            if (i10 == a.f.f95771i0) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), r1.d(context, a.b.H0), s.f3015d);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), r1.d(context, a.b.H0), s.f3015d);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), r1.d(context, a.b.F0), s.f3015d);
                return true;
            }
            if (i10 != a.f.Z && i10 != a.f.Y && i10 != a.f.f95755a0) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), r1.c(context, a.b.H0), s.f3015d);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), r1.d(context, a.b.F0), s.f3015d);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), r1.d(context, a.b.F0), s.f3015d);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[RETURN] */
        @Override // androidx.appcompat.widget.j1.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean e(@androidx.annotation.o0 Context context, int i10, @androidx.annotation.o0 Drawable drawable) {
            PorterDuff.Mode mode;
            int i11;
            boolean z10;
            int iRound;
            PorterDuff.Mode mode2 = s.f3015d;
            if (f(this.f3018a, i10)) {
                i11 = a.b.H0;
            } else if (f(this.f3020c, i10)) {
                i11 = a.b.F0;
            } else {
                if (f(this.f3021d, i10)) {
                    mode2 = PorterDuff.Mode.MULTIPLY;
                } else {
                    if (i10 == a.f.L) {
                        iRound = Math.round(40.8f);
                        i11 = 16842800;
                        mode = mode2;
                        z10 = true;
                        if (z10) {
                            return false;
                        }
                        Drawable drawableMutate = drawable.mutate();
                        drawableMutate.setColorFilter(s.e(r1.d(context, i11), mode));
                        if (iRound != -1) {
                            drawableMutate.setAlpha(iRound);
                        }
                        return true;
                    }
                    if (i10 != a.f.f95792t) {
                        mode = mode2;
                        i11 = 0;
                        z10 = false;
                        iRound = -1;
                        if (z10) {
                        }
                    }
                }
                mode = mode2;
                iRound = -1;
                i11 = 16842801;
                z10 = true;
                if (z10) {
                }
            }
            mode = mode2;
            z10 = true;
            iRound = -1;
            if (z10) {
            }
        }
    }

    public static synchronized s b() {
        try {
            if (f3016e == null) {
                i();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3016e;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        return j1.l(i10, mode);
    }

    public static synchronized void i() {
        if (f3016e == null) {
            s sVar = new s();
            f3016e = sVar;
            sVar.f3017a = j1.h();
            f3016e.f3017a.u(new a());
        }
    }

    static void j(Drawable drawable, u1 u1Var, int[] iArr) {
        j1.w(drawable, u1Var, iArr);
    }

    public synchronized Drawable c(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10) {
        return this.f3017a.j(context, i10);
    }

    synchronized Drawable d(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10, boolean z10) {
        return this.f3017a.k(context, i10, z10);
    }

    synchronized ColorStateList f(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10) {
        return this.f3017a.m(context, i10);
    }

    public synchronized void g(@androidx.annotation.o0 Context context) {
        this.f3017a.s(context);
    }

    synchronized Drawable h(@androidx.annotation.o0 Context context, @androidx.annotation.o0 j2 j2Var, @androidx.annotation.v int i10) {
        return this.f3017a.t(context, j2Var, i10);
    }

    boolean k(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10, @androidx.annotation.o0 Drawable drawable) {
        return this.f3017a.x(context, i10, drawable);
    }
}