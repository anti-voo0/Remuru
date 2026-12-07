package androidx.appcompat.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: DrawableContainerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final boolean f1859m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f1860n = "DrawableContainerCompat";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final boolean f1861o = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f1862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f1863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f1864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f1865d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1867f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f1870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f1871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f1872k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f1873l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1866e = 255;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1868g = -1;

    /* JADX INFO: compiled from: DrawableContainerCompat.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.graphics.drawable.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DrawableContainerCompat.java */
    @x0(21)
    private static class C0007b {
        private C0007b() {
        }

        public static boolean a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        public static Resources c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    /* JADX INFO: compiled from: DrawableContainerCompat.java */
    static class c implements Drawable.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Drawable.Callback f1875a;

        c() {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f1875a;
            this.f1875a = null;
            return callback;
        }

        public c b(Drawable.Callback callback) {
            this.f1875a = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@o0 Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@o0 Drawable drawable, @o0 Runnable runnable, long j10) {
            Drawable.Callback callback = this.f1875a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j10);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@o0 Drawable drawable, @o0 Runnable runnable) {
            Drawable.Callback callback = this.f1875a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* JADX INFO: compiled from: DrawableContainerCompat.java */
    static abstract class d extends Drawable.ConstantState {
        int A;
        int B;
        boolean C;
        ColorFilter D;
        boolean E;
        ColorStateList F;
        PorterDuff.Mode G;
        boolean H;
        boolean I;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f1876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Resources f1877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1880e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        SparseArray<Drawable.ConstantState> f1881f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Drawable[] f1882g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f1883h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f1884i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f1885j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Rect f1886k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f1887l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f1888m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f1889n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f1890o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f1891p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f1892q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f1893r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f1894s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f1895t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f1896u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f1897v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f1898w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f1899x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f1900y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f1901z;

        d(d dVar, b bVar, Resources resources) {
            this.f1884i = false;
            this.f1887l = false;
            this.f1899x = true;
            this.A = 0;
            this.B = 0;
            this.f1876a = bVar;
            this.f1877b = resources != null ? resources : dVar != null ? dVar.f1877b : null;
            int iG = b.g(resources, dVar != null ? dVar.f1878c : 0);
            this.f1878c = iG;
            if (dVar == null) {
                this.f1882g = new Drawable[10];
                this.f1883h = 0;
                return;
            }
            this.f1879d = dVar.f1879d;
            this.f1880e = dVar.f1880e;
            this.f1897v = true;
            this.f1898w = true;
            this.f1884i = dVar.f1884i;
            this.f1887l = dVar.f1887l;
            this.f1899x = dVar.f1899x;
            this.f1900y = dVar.f1900y;
            this.f1901z = dVar.f1901z;
            this.A = dVar.A;
            this.B = dVar.B;
            this.C = dVar.C;
            this.D = dVar.D;
            this.E = dVar.E;
            this.F = dVar.F;
            this.G = dVar.G;
            this.H = dVar.H;
            this.I = dVar.I;
            if (dVar.f1878c == iG) {
                if (dVar.f1885j) {
                    this.f1886k = dVar.f1886k != null ? new Rect(dVar.f1886k) : null;
                    this.f1885j = true;
                }
                if (dVar.f1888m) {
                    this.f1889n = dVar.f1889n;
                    this.f1890o = dVar.f1890o;
                    this.f1891p = dVar.f1891p;
                    this.f1892q = dVar.f1892q;
                    this.f1888m = true;
                }
            }
            if (dVar.f1893r) {
                this.f1894s = dVar.f1894s;
                this.f1893r = true;
            }
            if (dVar.f1895t) {
                this.f1896u = dVar.f1896u;
                this.f1895t = true;
            }
            Drawable[] drawableArr = dVar.f1882g;
            this.f1882g = new Drawable[drawableArr.length];
            this.f1883h = dVar.f1883h;
            SparseArray<Drawable.ConstantState> sparseArray = dVar.f1881f;
            if (sparseArray != null) {
                this.f1881f = sparseArray.clone();
            } else {
                this.f1881f = new SparseArray<>(this.f1883h);
            }
            int i10 = this.f1883h;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f1881f.put(i11, constantState);
                    } else {
                        this.f1882g[i11] = drawableArr[i11];
                    }
                }
            }
        }

        private void f() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f1881f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f1882g[this.f1881f.keyAt(i10)] = w(this.f1881f.valueAt(i10).newDrawable(this.f1877b));
                }
                this.f1881f = null;
            }
        }

        private Drawable w(Drawable drawable) {
            drawable.setLayoutDirection(this.f1901z);
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.f1876a);
            return drawableMutate;
        }

        final boolean A(int i10, int i11) {
            int i12 = this.f1883h;
            Drawable[] drawableArr = this.f1882g;
            boolean z10 = false;
            for (int i13 = 0; i13 < i12; i13++) {
                Drawable drawable = drawableArr[i13];
                if (drawable != null) {
                    boolean layoutDirection = drawable.setLayoutDirection(i10);
                    if (i13 == i11) {
                        z10 = layoutDirection;
                    }
                }
            }
            this.f1901z = i10;
            return z10;
        }

        public final void B(boolean z10) {
            this.f1884i = z10;
        }

        final void C(Resources resources) {
            if (resources != null) {
                this.f1877b = resources;
                int iG = b.g(resources, this.f1878c);
                int i10 = this.f1878c;
                this.f1878c = iG;
                if (i10 != iG) {
                    this.f1888m = false;
                    this.f1885j = false;
                }
            }
        }

        public final int a(Drawable drawable) {
            int i10 = this.f1883h;
            if (i10 >= this.f1882g.length) {
                r(i10, i10 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f1876a);
            this.f1882g[i10] = drawable;
            this.f1883h++;
            this.f1880e = drawable.getChangingConfigurations() | this.f1880e;
            s();
            this.f1886k = null;
            this.f1885j = false;
            this.f1888m = false;
            this.f1897v = false;
            return i10;
        }

        @x0(21)
        final void b(Resources.Theme theme) {
            if (theme != null) {
                f();
                int i10 = this.f1883h;
                Drawable[] drawableArr = this.f1882g;
                for (int i11 = 0; i11 < i10; i11++) {
                    Drawable drawable = drawableArr[i11];
                    if (drawable != null && drawable.canApplyTheme()) {
                        drawableArr[i11].applyTheme(theme);
                        this.f1880e |= drawableArr[i11].getChangingConfigurations();
                    }
                }
                C(theme.getResources());
            }
        }

        public boolean c() {
            if (this.f1897v) {
                return this.f1898w;
            }
            f();
            this.f1897v = true;
            int i10 = this.f1883h;
            Drawable[] drawableArr = this.f1882g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getConstantState() == null) {
                    this.f1898w = false;
                    return false;
                }
            }
            this.f1898w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @x0(21)
        public boolean canApplyTheme() {
            int i10 = this.f1883h;
            Drawable[] drawableArr = this.f1882g;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f1881f.get(i11);
                    if (constantState != null && constantState.canApplyTheme()) {
                        return true;
                    }
                } else if (drawable.canApplyTheme()) {
                    return true;
                }
            }
            return false;
        }

        final void d() {
            this.f1900y = false;
        }

        protected void e() {
            this.f1888m = true;
            f();
            int i10 = this.f1883h;
            Drawable[] drawableArr = this.f1882g;
            this.f1890o = -1;
            this.f1889n = -1;
            this.f1892q = 0;
            this.f1891p = 0;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f1889n) {
                    this.f1889n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f1890o) {
                    this.f1890o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f1891p) {
                    this.f1891p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f1892q) {
                    this.f1892q = minimumHeight;
                }
            }
        }

        final int g() {
            return this.f1882g.length;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f1879d | this.f1880e;
        }

        public final Drawable h(int i10) {
            int iIndexOfKey;
            Drawable drawable = this.f1882g[i10];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f1881f;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i10)) < 0) {
                return null;
            }
            Drawable drawableW = w(this.f1881f.valueAt(iIndexOfKey).newDrawable(this.f1877b));
            this.f1882g[i10] = drawableW;
            this.f1881f.removeAt(iIndexOfKey);
            if (this.f1881f.size() == 0) {
                this.f1881f = null;
            }
            return drawableW;
        }

        public final int i() {
            return this.f1883h;
        }

        public final int j() {
            if (!this.f1888m) {
                e();
            }
            return this.f1890o;
        }

        public final int k() {
            if (!this.f1888m) {
                e();
            }
            return this.f1892q;
        }

        public final int l() {
            if (!this.f1888m) {
                e();
            }
            return this.f1891p;
        }

        public final Rect m() {
            Rect rect = null;
            if (this.f1884i) {
                return null;
            }
            Rect rect2 = this.f1886k;
            if (rect2 != null || this.f1885j) {
                return rect2;
            }
            f();
            Rect rect3 = new Rect();
            int i10 = this.f1883h;
            Drawable[] drawableArr = this.f1882g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i12 = rect3.left;
                    if (i12 > rect.left) {
                        rect.left = i12;
                    }
                    int i13 = rect3.top;
                    if (i13 > rect.top) {
                        rect.top = i13;
                    }
                    int i14 = rect3.right;
                    if (i14 > rect.right) {
                        rect.right = i14;
                    }
                    int i15 = rect3.bottom;
                    if (i15 > rect.bottom) {
                        rect.bottom = i15;
                    }
                }
            }
            this.f1885j = true;
            this.f1886k = rect;
            return rect;
        }

        public final int n() {
            if (!this.f1888m) {
                e();
            }
            return this.f1889n;
        }

        public final int o() {
            return this.A;
        }

        public final int p() {
            return this.B;
        }

        public final int q() {
            if (this.f1893r) {
                return this.f1894s;
            }
            f();
            int i10 = this.f1883h;
            Drawable[] drawableArr = this.f1882g;
            int opacity = i10 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i11 = 1; i11 < i10; i11++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i11].getOpacity());
            }
            this.f1894s = opacity;
            this.f1893r = true;
            return opacity;
        }

        public void r(int i10, int i11) {
            Drawable[] drawableArr = new Drawable[i11];
            Drawable[] drawableArr2 = this.f1882g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i10);
            }
            this.f1882g = drawableArr;
        }

        void s() {
            this.f1893r = false;
            this.f1895t = false;
        }

        public final boolean t() {
            return this.f1887l;
        }

        public final boolean u() {
            if (this.f1895t) {
                return this.f1896u;
            }
            f();
            int i10 = this.f1883h;
            Drawable[] drawableArr = this.f1882g;
            boolean z10 = false;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    break;
                }
                if (drawableArr[i11].isStateful()) {
                    z10 = true;
                    break;
                }
                i11++;
            }
            this.f1896u = z10;
            this.f1895t = true;
            return z10;
        }

        void v() {
            int i10 = this.f1883h;
            Drawable[] drawableArr = this.f1882g;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable != null) {
                    drawable.mutate();
                }
            }
            this.f1900y = true;
        }

        public final void x(boolean z10) {
            this.f1887l = z10;
        }

        public final void y(int i10) {
            this.A = i10;
        }

        public final void z(int i10) {
            this.B = i10;
        }
    }

    private void e(Drawable drawable) {
        if (this.f1873l == null) {
            this.f1873l = new c();
        }
        drawable.setCallback(this.f1873l.b(drawable.getCallback()));
        try {
            if (this.f1862a.A <= 0 && this.f1867f) {
                drawable.setAlpha(this.f1866e);
            }
            d dVar = this.f1862a;
            if (dVar.E) {
                drawable.setColorFilter(dVar.D);
            } else {
                if (dVar.H) {
                    drawable.setTintList(dVar.F);
                }
                d dVar2 = this.f1862a;
                if (dVar2.I) {
                    drawable.setTintMode(dVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f1862a.f1899x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            drawable.setLayoutDirection(getLayoutDirection());
            drawable.setAutoMirrored(this.f1862a.C);
            Rect rect = this.f1863b;
            if (rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
            drawable.setCallback(this.f1873l.a());
        } catch (Throwable th) {
            drawable.setCallback(this.f1873l.a());
            throw th;
        }
    }

    private boolean f() {
        return isAutoMirrored() && getLayoutDirection() == 1;
    }

    static int g(@q0 Resources resources, int i10) {
        if (resources != null) {
            i10 = resources.getDisplayMetrics().densityDpi;
        }
        if (i10 == 0) {
            return 160;
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void a(boolean z10) {
        boolean z11;
        Drawable drawable;
        boolean z12 = true;
        this.f1867f = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f1864c;
        if (drawable2 != null) {
            long j10 = this.f1871j;
            if (j10 != 0) {
                if (j10 <= jUptimeMillis) {
                    drawable2.setAlpha(this.f1866e);
                    this.f1871j = 0L;
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j10 - jUptimeMillis) * 255)) / this.f1862a.A)) * this.f1866e) / 255);
                    z11 = true;
                }
            }
            drawable = this.f1865d;
            if (drawable == null) {
                long j11 = this.f1872k;
                if (j11 != 0) {
                    if (j11 <= jUptimeMillis) {
                        drawable.setVisible(false, false);
                        this.f1865d = null;
                        this.f1872k = 0L;
                    } else {
                        drawable.setAlpha(((((int) ((j11 - jUptimeMillis) * 255)) / this.f1862a.B) * this.f1866e) / 255);
                    }
                }
                if (z10 && z12) {
                    scheduleSelf(this.f1870i, jUptimeMillis + 16);
                    return;
                }
                return;
            }
            this.f1872k = 0L;
            z12 = z11;
            if (z10) {
                return;
            } else {
                return;
            }
        }
        this.f1871j = 0L;
        z11 = false;
        drawable = this.f1865d;
        if (drawable == null) {
        }
        z12 = z11;
        if (z10) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    @x0(21)
    public void applyTheme(@o0 Resources.Theme theme) {
        this.f1862a.b(theme);
    }

    void b() {
        this.f1862a.f1900y = false;
        this.f1869h = false;
    }

    d c() {
        return this.f1862a;
    }

    @Override // android.graphics.drawable.Drawable
    @x0(21)
    public boolean canApplyTheme() {
        return this.f1862a.canApplyTheme();
    }

    int d() {
        return this.f1868g;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        Drawable drawable = this.f1864c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f1865d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f1866e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f1862a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f1862a.c()) {
            return null;
        }
        this.f1862a.f1879d = getChangingConfigurations();
        return this.f1862a;
    }

    @Override // android.graphics.drawable.Drawable
    @o0
    public Drawable getCurrent() {
        return this.f1864c;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(@o0 Rect rect) {
        Rect rect2 = this.f1863b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        d dVar = this.f1862a;
        if (dVar.f1887l) {
            return dVar.j();
        }
        Drawable drawable = this.f1864c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        d dVar = this.f1862a;
        if (dVar.f1887l) {
            return dVar.n();
        }
        Drawable drawable = this.f1864c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        d dVar = this.f1862a;
        if (dVar.f1887l) {
            return dVar.k();
        }
        Drawable drawable = this.f1864c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        d dVar = this.f1862a;
        if (dVar.f1887l) {
            return dVar.l();
        }
        Drawable drawable = this.f1864c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f1864c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f1862a.q();
    }

    @Override // android.graphics.drawable.Drawable
    @x0(21)
    public void getOutline(@o0 Outline outline) {
        Drawable drawable = this.f1864c;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@o0 Rect rect) {
        boolean padding;
        Rect rectM = this.f1862a.m();
        if (rectM != null) {
            rect.set(rectM);
            padding = (rectM.right | ((rectM.left | rectM.top) | rectM.bottom)) != 0;
        } else {
            Drawable drawable = this.f1864c;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (f()) {
            int i10 = rect.left;
            rect.left = rect.right;
            rect.right = i10;
        }
        return padding;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean h(int i10) {
        if (i10 == this.f1868g) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f1862a.B > 0) {
            Drawable drawable = this.f1865d;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f1864c;
            if (drawable2 != null) {
                this.f1865d = drawable2;
                this.f1872k = ((long) this.f1862a.B) + jUptimeMillis;
            } else {
                this.f1865d = null;
                this.f1872k = 0L;
            }
        } else {
            Drawable drawable3 = this.f1864c;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i10 >= 0) {
            d dVar = this.f1862a;
            if (i10 < dVar.f1883h) {
                Drawable drawableH = dVar.h(i10);
                this.f1864c = drawableH;
                this.f1868g = i10;
                if (drawableH != null) {
                    int i11 = this.f1862a.A;
                    if (i11 > 0) {
                        this.f1871j = jUptimeMillis + ((long) i11);
                    }
                    e(drawableH);
                }
            } else {
                this.f1864c = null;
                this.f1868g = -1;
            }
        }
        if (this.f1871j != 0 || this.f1872k != 0) {
            Runnable runnable = this.f1870i;
            if (runnable == null) {
                this.f1870i = new a();
            } else {
                unscheduleSelf(runnable);
            }
            a(true);
        }
        invalidateSelf();
        return true;
    }

    void i(d dVar) {
        this.f1862a = dVar;
        int i10 = this.f1868g;
        if (i10 >= 0) {
            Drawable drawableH = dVar.h(i10);
            this.f1864c = drawableH;
            if (drawableH != null) {
                e(drawableH);
            }
        }
        this.f1865d = null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@o0 Drawable drawable) {
        d dVar = this.f1862a;
        if (dVar != null) {
            dVar.s();
        }
        if (drawable != this.f1864c || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f1862a.C;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f1862a.u();
    }

    void j(int i10) {
        h(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z10;
        Drawable drawable = this.f1865d;
        boolean z11 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f1865d = null;
            z10 = true;
        } else {
            z10 = false;
        }
        Drawable drawable2 = this.f1864c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f1867f) {
                this.f1864c.setAlpha(this.f1866e);
            }
        }
        if (this.f1872k != 0) {
            this.f1872k = 0L;
            z10 = true;
        }
        if (this.f1871j != 0) {
            this.f1871j = 0L;
        } else {
            z11 = z10;
        }
        if (z11) {
            invalidateSelf();
        }
    }

    public void k(int i10) {
        this.f1862a.A = i10;
    }

    public void l(int i10) {
        this.f1862a.B = i10;
    }

    final void m(Resources resources) {
        this.f1862a.C(resources);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f1869h && super.mutate() == this) {
            d dVarC = c();
            dVarC.v();
            i(dVarC);
            this.f1869h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f1865d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f1864c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        return this.f1862a.A(i10, d());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        Drawable drawable = this.f1865d;
        if (drawable != null) {
            return drawable.setLevel(i10);
        }
        Drawable drawable2 = this.f1864c;
        if (drawable2 != null) {
            return drawable2.setLevel(i10);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(@o0 int[] iArr) {
        Drawable drawable = this.f1865d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f1864c;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@o0 Drawable drawable, @o0 Runnable runnable, long j10) {
        if (drawable != this.f1864c || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f1867f && this.f1866e == i10) {
            return;
        }
        this.f1867f = true;
        this.f1866e = i10;
        Drawable drawable = this.f1864c;
        if (drawable != null) {
            if (this.f1871j == 0) {
                drawable.setAlpha(i10);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        d dVar = this.f1862a;
        if (dVar.C != z10) {
            dVar.C = z10;
            Drawable drawable = this.f1864c;
            if (drawable != null) {
                drawable.setAutoMirrored(z10);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f1862a;
        dVar.E = true;
        if (dVar.D != colorFilter) {
            dVar.D = colorFilter;
            Drawable drawable = this.f1864c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        d dVar = this.f1862a;
        if (dVar.f1899x != z10) {
            dVar.f1899x = z10;
            Drawable drawable = this.f1864c;
            if (drawable != null) {
                drawable.setDither(z10);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f10, float f11) {
        Drawable drawable = this.f1864c;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i10, int i11, int i12, int i13) {
        Rect rect = this.f1863b;
        if (rect == null) {
            this.f1863b = new Rect(i10, i11, i12, i13);
        } else {
            rect.set(i10, i11, i12, i13);
        }
        Drawable drawable = this.f1864c;
        if (drawable != null) {
            drawable.setHotspotBounds(i10, i11, i12, i13);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(@l int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f1862a;
        dVar.H = true;
        if (dVar.F != colorStateList) {
            dVar.F = colorStateList;
            androidx.core.graphics.drawable.c.o(this.f1864c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@o0 PorterDuff.Mode mode) {
        d dVar = this.f1862a;
        dVar.I = true;
        if (dVar.G != mode) {
            dVar.G = mode;
            androidx.core.graphics.drawable.c.p(this.f1864c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        Drawable drawable = this.f1865d;
        if (drawable != null) {
            drawable.setVisible(z10, z11);
        }
        Drawable drawable2 = this.f1864c;
        if (drawable2 != null) {
            drawable2.setVisible(z10, z11);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@o0 Drawable drawable, @o0 Runnable runnable) {
        if (drawable != this.f1864c || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}