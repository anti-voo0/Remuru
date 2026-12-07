package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: LottieDrawable.java */
/* JADX INFO: loaded from: classes3.dex */
public class w0 extends Drawable implements Drawable.Callback, Animatable {
    private static final Executor Q1 = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new com.airbnb.lottie.utils.e());

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final float f70850p2 = 50.0f;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final int f70851w2 = 1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final int f70852x2 = 2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public static final int f70853y2 = -1;
    private Bitmap A;
    private Canvas B;
    private Rect C;
    private RectF D;
    private Paint E;
    private Rect F;
    private Rect G;
    private RectF H;
    private RectF I;
    private Matrix L;
    private Matrix M;
    private com.airbnb.lottie.a Q;
    private final ValueAnimator.AnimatorUpdateListener X;
    private final Semaphore Y;
    private final Runnable Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f70854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.airbnb.lottie.utils.g f70855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f70856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f70857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f70858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f70859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList<b> f70860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private com.airbnb.lottie.manager.b f70861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private String f70862i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private com.airbnb.lottie.d f70863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    private com.airbnb.lottie.manager.a f70864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    private Map<String, Typeface> f70865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    String f70866m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    com.airbnb.lottie.c f70867n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.q0
    l1 f70868o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f70869p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f70870p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f70871p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f70872q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f70873r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.q0
    private com.airbnb.lottie.model.layer.c f70874s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f70875t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f70876u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f70877v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f70878w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private j1 f70879x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f70880y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Matrix f70881z;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: LottieDrawable.java */
    class a<T> extends com.airbnb.lottie.value.j<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.value.l f70882d;

        a(com.airbnb.lottie.value.l lVar) {
            this.f70882d = lVar;
        }

        @Override // com.airbnb.lottie.value.j
        public T a(com.airbnb.lottie.value.b<T> bVar) {
            return (T) this.f70882d.a(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LottieDrawable.java */
    interface b {
        void a(k kVar);
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    private enum c {
        NONE,
        PLAY,
        RESUME
    }

    /* JADX INFO: compiled from: LottieDrawable.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public w0() {
        com.airbnb.lottie.utils.g gVar = new com.airbnb.lottie.utils.g();
        this.f70855b = gVar;
        this.f70856c = true;
        this.f70857d = false;
        this.f70858e = false;
        this.f70859f = c.NONE;
        this.f70860g = new ArrayList<>();
        this.f70872q = false;
        this.f70873r = true;
        this.f70875t = 255;
        this.f70879x = j1.AUTOMATIC;
        this.f70880y = false;
        this.f70881z = new Matrix();
        this.Q = com.airbnb.lottie.a.AUTOMATIC;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.airbnb.lottie.r0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                w0.h(this.f70762a, valueAnimator);
            }
        };
        this.X = animatorUpdateListener;
        this.Y = new Semaphore(1);
        this.Z = new Runnable() { // from class: com.airbnb.lottie.s0
            @Override // java.lang.Runnable
            public final void run() {
                w0.r(this.f70765a);
            }
        };
        this.f70870p0 = -3.4028235E38f;
        this.f70871p1 = false;
        gVar.addUpdateListener(animatorUpdateListener);
    }

    private void A() {
        k kVar = this.f70854a;
        if (kVar == null) {
            return;
        }
        com.airbnb.lottie.model.layer.c cVar = new com.airbnb.lottie.model.layer.c(this, com.airbnb.lottie.parser.v.a(kVar), kVar.k(), kVar);
        this.f70874s = cVar;
        if (this.f70877v) {
            cVar.I(true);
        }
        this.f70874s.Q(this.f70873r);
    }

    private void B0(Canvas canvas, com.airbnb.lottie.model.layer.c cVar) {
        if (this.f70854a == null || cVar == null) {
            return;
        }
        N();
        canvas.getMatrix(this.L);
        canvas.getClipBounds(this.C);
        E(this.C, this.D);
        this.L.mapRect(this.D);
        F(this.D, this.C);
        if (this.f70873r) {
            this.I.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            cVar.a(this.I, null, false);
        }
        this.L.mapRect(this.I);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        F0(this.I, fWidth, fHeight);
        if (!n0()) {
            RectF rectF = this.I;
            Rect rect = this.C;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.I.width());
        int iCeil2 = (int) Math.ceil(this.I.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        M(iCeil, iCeil2);
        if (this.f70871p1) {
            this.f70881z.set(this.L);
            this.f70881z.preScale(fWidth, fHeight);
            Matrix matrix = this.f70881z;
            RectF rectF2 = this.I;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.A.eraseColor(0);
            cVar.c(this.B, this.f70881z, this.f70875t);
            this.L.invert(this.M);
            this.M.mapRect(this.H, this.I);
            F(this.H, this.G);
        }
        this.F.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.A, this.F, this.G, this.E);
    }

    private void D() {
        k kVar = this.f70854a;
        if (kVar == null) {
            return;
        }
        this.f70880y = this.f70879x.b(Build.VERSION.SDK_INT, kVar.t(), kVar.n());
    }

    private void E(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void F(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void F0(RectF rectF, float f10, float f11) {
        rectF.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
    }

    private void I(Canvas canvas) {
        com.airbnb.lottie.model.layer.c cVar = this.f70874s;
        k kVar = this.f70854a;
        if (cVar == null || kVar == null) {
            return;
        }
        this.f70881z.reset();
        if (!getBounds().isEmpty()) {
            this.f70881z.preScale(r2.width() / kVar.b().width(), r2.height() / kVar.b().height());
            this.f70881z.preTranslate(r2.left, r2.top);
        }
        cVar.c(canvas, this.f70881z, this.f70875t);
    }

    private void M(int i10, int i11) {
        Bitmap bitmap = this.A;
        if (bitmap == null || bitmap.getWidth() < i10 || this.A.getHeight() < i11) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            this.A = bitmapCreateBitmap;
            this.B.setBitmap(bitmapCreateBitmap);
            this.f70871p1 = true;
            return;
        }
        if (this.A.getWidth() > i10 || this.A.getHeight() > i11) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.A, 0, 0, i10, i11);
            this.A = bitmapCreateBitmap2;
            this.B.setBitmap(bitmapCreateBitmap2);
            this.f70871p1 = true;
        }
    }

    private void N() {
        if (this.B != null) {
            return;
        }
        this.B = new Canvas();
        this.I = new RectF();
        this.L = new Matrix();
        this.M = new Matrix();
        this.C = new Rect();
        this.D = new RectF();
        this.E = new com.airbnb.lottie.animation.a();
        this.F = new Rect();
        this.G = new Rect();
        this.H = new RectF();
    }

    @androidx.annotation.q0
    private Context T() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private com.airbnb.lottie.manager.a U() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f70864k == null) {
            com.airbnb.lottie.manager.a aVar = new com.airbnb.lottie.manager.a(getCallback(), this.f70867n);
            this.f70864k = aVar;
            String str = this.f70866m;
            if (str != null) {
                aVar.c(str);
            }
        }
        return this.f70864k;
    }

    private com.airbnb.lottie.manager.b X() {
        com.airbnb.lottie.manager.b bVar = this.f70861h;
        if (bVar != null && !bVar.c(T())) {
            this.f70861h = null;
        }
        if (this.f70861h == null) {
            this.f70861h = new com.airbnb.lottie.manager.b(getCallback(), this.f70862i, this.f70863j, this.f70854a.j());
        }
        return this.f70861h;
    }

    public static /* synthetic */ void h(w0 w0Var, ValueAnimator valueAnimator) {
        if (w0Var.P()) {
            w0Var.invalidateSelf();
            return;
        }
        com.airbnb.lottie.model.layer.c cVar = w0Var.f70874s;
        if (cVar != null) {
            cVar.K(w0Var.f70855b.j());
        }
    }

    private boolean n0() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        if (((View) callback).getParent() instanceof ViewGroup) {
            return !((ViewGroup) r0).getClipChildren();
        }
        return false;
    }

    private boolean n1() {
        k kVar = this.f70854a;
        if (kVar == null) {
            return false;
        }
        float f10 = this.f70870p0;
        float fJ = this.f70855b.j();
        this.f70870p0 = fJ;
        return Math.abs(fJ - f10) * kVar.d() >= 50.0f;
    }

    public static /* synthetic */ void r(w0 w0Var) {
        com.airbnb.lottie.model.layer.c cVar = w0Var.f70874s;
        if (cVar == null) {
            return;
        }
        try {
            w0Var.Y.acquire();
            cVar.K(w0Var.f70855b.j());
        } catch (InterruptedException unused) {
        } finally {
            w0Var.Y.release();
        }
    }

    private boolean z() {
        return this.f70856c || this.f70857d;
    }

    public void A0(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f70855b.removeUpdateListener(animatorUpdateListener);
    }

    public void B() {
        this.f70860g.clear();
        this.f70855b.cancel();
        if (isVisible()) {
            return;
        }
        this.f70859f = c.NONE;
    }

    public void C() {
        if (this.f70855b.isRunning()) {
            this.f70855b.cancel();
            if (!isVisible()) {
                this.f70859f = c.NONE;
            }
        }
        this.f70854a = null;
        this.f70874s = null;
        this.f70861h = null;
        this.f70870p0 = -3.4028235E38f;
        this.f70855b.h();
        invalidateSelf();
    }

    public List<com.airbnb.lottie.model.e> C0(com.airbnb.lottie.model.e eVar) {
        if (this.f70874s == null) {
            com.airbnb.lottie.utils.d.e("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f70874s.h(eVar, 0, arrayList, new com.airbnb.lottie.model.e(new String[0]));
        return arrayList;
    }

    @androidx.annotation.l0
    public void D0() {
        if (this.f70874s == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.n0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar) {
                    this.f70603a.D0();
                }
            });
            return;
        }
        D();
        if (z() || g0() == 0) {
            if (isVisible()) {
                this.f70855b.v();
                this.f70859f = c.NONE;
            } else {
                this.f70859f = c.RESUME;
            }
        }
        if (z()) {
            return;
        }
        N0((int) (i0() < 0.0f ? c0() : b0()));
        this.f70855b.i();
        if (isVisible()) {
            return;
        }
        this.f70859f = c.NONE;
    }

    public void E0() {
        this.f70855b.w();
    }

    @Deprecated
    public void G() {
    }

    public void G0(boolean z10) {
        this.f70878w = z10;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void H(Canvas canvas, Matrix matrix) {
        com.airbnb.lottie.model.layer.c cVar = this.f70874s;
        k kVar = this.f70854a;
        if (cVar == null || kVar == null) {
            return;
        }
        boolean zP = P();
        if (zP) {
            try {
                this.Y.acquire();
                if (n1()) {
                    e1(this.f70855b.j());
                }
            } catch (InterruptedException unused) {
                if (zP) {
                    this.Y.release();
                    if (cVar.N() != this.f70855b.j()) {
                        Q1.execute(this.Z);
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                if (zP) {
                    this.Y.release();
                    if (cVar.N() != this.f70855b.j()) {
                        Q1.execute(this.Z);
                    }
                }
                throw th;
            }
        }
        if (this.f70880y) {
            canvas.save();
            canvas.concat(matrix);
            B0(canvas, cVar);
            canvas.restore();
        } else {
            cVar.c(canvas, matrix, this.f70875t);
        }
        this.f70871p1 = false;
        if (zP) {
            this.Y.release();
            if (cVar.N() != this.f70855b.j()) {
                Q1.execute(this.Z);
            }
        }
    }

    public void H0(com.airbnb.lottie.a aVar) {
        this.Q = aVar;
    }

    public void I0(boolean z10) {
        if (z10 != this.f70873r) {
            this.f70873r = z10;
            com.airbnb.lottie.model.layer.c cVar = this.f70874s;
            if (cVar != null) {
                cVar.Q(z10);
            }
            invalidateSelf();
        }
    }

    public void J(boolean z10) {
        if (this.f70869p == z10) {
            return;
        }
        this.f70869p = z10;
        if (this.f70854a != null) {
            A();
        }
    }

    public boolean J0(k kVar) {
        if (this.f70854a == kVar) {
            return false;
        }
        this.f70871p1 = true;
        C();
        this.f70854a = kVar;
        A();
        this.f70855b.x(kVar);
        e1(this.f70855b.getAnimatedFraction());
        Iterator it = new ArrayList(this.f70860g).iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar != null) {
                bVar.a(kVar);
            }
            it.remove();
        }
        this.f70860g.clear();
        kVar.z(this.f70876u);
        D();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public boolean K() {
        return this.f70869p;
    }

    public void K0(String str) {
        this.f70866m = str;
        com.airbnb.lottie.manager.a aVarU = U();
        if (aVarU != null) {
            aVarU.c(str);
        }
    }

    @androidx.annotation.l0
    public void L() {
        this.f70860g.clear();
        this.f70855b.i();
        if (isVisible()) {
            return;
        }
        this.f70859f = c.NONE;
    }

    public void L0(com.airbnb.lottie.c cVar) {
        this.f70867n = cVar;
        com.airbnb.lottie.manager.a aVar = this.f70864k;
        if (aVar != null) {
            aVar.d(cVar);
        }
    }

    public void M0(@androidx.annotation.q0 Map<String, Typeface> map) {
        if (map == this.f70865l) {
            return;
        }
        this.f70865l = map;
        invalidateSelf();
    }

    public void N0(final int i10) {
        if (this.f70854a == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.g0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar) {
                    this.f70275a.N0(i10);
                }
            });
        } else {
            this.f70855b.y(i10);
        }
    }

    public com.airbnb.lottie.a O() {
        return this.Q;
    }

    public void O0(boolean z10) {
        this.f70857d = z10;
    }

    public boolean P() {
        return this.Q == com.airbnb.lottie.a.ENABLED;
    }

    public void P0(com.airbnb.lottie.d dVar) {
        this.f70863j = dVar;
        com.airbnb.lottie.manager.b bVar = this.f70861h;
        if (bVar != null) {
            bVar.e(dVar);
        }
    }

    @androidx.annotation.q0
    public Bitmap Q(String str) {
        com.airbnb.lottie.manager.b bVarX = X();
        if (bVarX != null) {
            return bVarX.a(str);
        }
        return null;
    }

    public void Q0(@androidx.annotation.q0 String str) {
        this.f70862i = str;
    }

    public boolean R() {
        return this.f70873r;
    }

    public void R0(boolean z10) {
        this.f70872q = z10;
    }

    public k S() {
        return this.f70854a;
    }

    public void S0(final int i10) {
        if (this.f70854a == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.j0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar) {
                    this.f70342a.S0(i10);
                }
            });
        } else {
            this.f70855b.A(i10 + 0.99f);
        }
    }

    public void T0(final String str) {
        k kVar = this.f70854a;
        if (kVar == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.p0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar2) {
                    this.f70616a.T0(str);
                }
            });
            return;
        }
        com.airbnb.lottie.model.h hVarL = kVar.l(str);
        if (hVarL == null) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("Cannot find marker with name ", str, "."));
        }
        S0((int) (hVarL.f70535b + hVarL.f70536c));
    }

    public void U0(@androidx.annotation.x(from = 0.0d, to = 1.0d) final float f10) {
        k kVar = this.f70854a;
        if (kVar == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.m0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar2) {
                    this.f70376a.U0(f10);
                }
            });
        } else {
            this.f70855b.A(com.airbnb.lottie.utils.i.k(kVar.r(), this.f70854a.f(), f10));
        }
    }

    public int V() {
        return (int) this.f70855b.k();
    }

    public void V0(final int i10, final int i11) {
        if (this.f70854a == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.i0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar) {
                    this.f70287a.V0(i10, i11);
                }
            });
        } else {
            this.f70855b.B(i10, i11 + 0.99f);
        }
    }

    @androidx.annotation.q0
    @Deprecated
    public Bitmap W(String str) {
        com.airbnb.lottie.manager.b bVarX = X();
        if (bVarX != null) {
            return bVarX.a(str);
        }
        k kVar = this.f70854a;
        x0 x0Var = kVar == null ? null : kVar.j().get(str);
        if (x0Var != null) {
            return x0Var.a();
        }
        return null;
    }

    public void W0(final String str) {
        k kVar = this.f70854a;
        if (kVar == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.f0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar2) {
                    this.f70273a.W0(str);
                }
            });
            return;
        }
        com.airbnb.lottie.model.h hVarL = kVar.l(str);
        if (hVarL == null) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("Cannot find marker with name ", str, "."));
        }
        int i10 = (int) hVarL.f70535b;
        V0(i10, ((int) hVarL.f70536c) + i10);
    }

    public void X0(final String str, final String str2, final boolean z10) {
        k kVar = this.f70854a;
        if (kVar == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.o0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar2) {
                    this.f70611a.X0(str, str2, z10);
                }
            });
            return;
        }
        com.airbnb.lottie.model.h hVarL = kVar.l(str);
        if (hVarL == null) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("Cannot find marker with name ", str, "."));
        }
        int i10 = (int) hVarL.f70535b;
        com.airbnb.lottie.model.h hVarL2 = this.f70854a.l(str2);
        if (hVarL2 == null) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("Cannot find marker with name ", str2, "."));
        }
        V0(i10, (int) (hVarL2.f70535b + (z10 ? 1.0f : 0.0f)));
    }

    @androidx.annotation.q0
    public String Y() {
        return this.f70862i;
    }

    public void Y0(@androidx.annotation.x(from = 0.0d, to = 1.0d) final float f10, @androidx.annotation.x(from = 0.0d, to = 1.0d) final float f11) {
        k kVar = this.f70854a;
        if (kVar == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.h0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar2) {
                    this.f70279a.Y0(f10, f11);
                }
            });
        } else {
            V0((int) com.airbnb.lottie.utils.i.k(kVar.r(), this.f70854a.f(), f10), (int) com.airbnb.lottie.utils.i.k(this.f70854a.r(), this.f70854a.f(), f11));
        }
    }

    @androidx.annotation.q0
    public x0 Z(String str) {
        k kVar = this.f70854a;
        if (kVar == null) {
            return null;
        }
        return kVar.j().get(str);
    }

    public void Z0(final int i10) {
        if (this.f70854a == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.k0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar) {
                    this.f70362a.Z0(i10);
                }
            });
        } else {
            this.f70855b.C(i10);
        }
    }

    public boolean a0() {
        return this.f70872q;
    }

    public void a1(final String str) {
        k kVar = this.f70854a;
        if (kVar == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.q0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar2) {
                    this.f70758a.a1(str);
                }
            });
            return;
        }
        com.airbnb.lottie.model.h hVarL = kVar.l(str);
        if (hVarL == null) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("Cannot find marker with name ", str, "."));
        }
        Z0((int) hVarL.f70535b);
    }

    public float b0() {
        return this.f70855b.m();
    }

    public void b1(final float f10) {
        k kVar = this.f70854a;
        if (kVar == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.u0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar2) {
                    this.f70772a.b1(f10);
                }
            });
        } else {
            Z0((int) com.airbnb.lottie.utils.i.k(kVar.r(), this.f70854a.f(), f10));
        }
    }

    public float c0() {
        return this.f70855b.n();
    }

    public void c1(boolean z10) {
        if (this.f70877v == z10) {
            return;
        }
        this.f70877v = z10;
        com.airbnb.lottie.model.layer.c cVar = this.f70874s;
        if (cVar != null) {
            cVar.I(z10);
        }
    }

    @androidx.annotation.q0
    public h1 d0() {
        k kVar = this.f70854a;
        if (kVar != null) {
            return kVar.o();
        }
        return null;
    }

    public void d1(boolean z10) {
        this.f70876u = z10;
        k kVar = this.f70854a;
        if (kVar != null) {
            kVar.z(z10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@androidx.annotation.o0 Canvas canvas) {
        com.airbnb.lottie.model.layer.c cVar = this.f70874s;
        if (cVar == null) {
            return;
        }
        boolean zP = P();
        if (zP) {
            try {
                this.Y.acquire();
            } catch (InterruptedException unused) {
                f.c("Drawable#draw");
                if (!zP) {
                    return;
                }
                this.Y.release();
                if (cVar.N() == this.f70855b.j()) {
                    return;
                }
            } catch (Throwable th) {
                f.c("Drawable#draw");
                if (zP) {
                    this.Y.release();
                    if (cVar.N() != this.f70855b.j()) {
                        Q1.execute(this.Z);
                    }
                }
                throw th;
            }
        }
        f.b("Drawable#draw");
        if (zP && n1()) {
            e1(this.f70855b.j());
        }
        if (this.f70858e) {
            try {
                if (this.f70880y) {
                    B0(canvas, cVar);
                } else {
                    I(canvas);
                }
            } catch (Throwable th2) {
                com.airbnb.lottie.utils.d.c("Lottie crashed in draw!", th2);
            }
        } else if (this.f70880y) {
            B0(canvas, cVar);
        } else {
            I(canvas);
        }
        this.f70871p1 = false;
        f.c("Drawable#draw");
        if (zP) {
            this.Y.release();
            if (cVar.N() == this.f70855b.j()) {
                return;
            }
            Q1.execute(this.Z);
        }
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public float e0() {
        return this.f70855b.j();
    }

    public void e1(@androidx.annotation.x(from = 0.0d, to = 1.0d) final float f10) {
        if (this.f70854a == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.v0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar) {
                    this.f70811a.e1(f10);
                }
            });
            return;
        }
        f.b("Drawable#setProgress");
        this.f70855b.y(this.f70854a.h(f10));
        f.c("Drawable#setProgress");
    }

    public j1 f0() {
        return this.f70880y ? j1.SOFTWARE : j1.HARDWARE;
    }

    public void f1(j1 j1Var) {
        this.f70879x = j1Var;
        D();
    }

    public int g0() {
        return this.f70855b.getRepeatCount();
    }

    public void g1(int i10) {
        this.f70855b.setRepeatCount(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f70875t;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        k kVar = this.f70854a;
        if (kVar == null) {
            return -1;
        }
        return kVar.b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        k kVar = this.f70854a;
        if (kVar == null) {
            return -1;
        }
        return kVar.b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @SuppressLint({"WrongConstant"})
    public int h0() {
        return this.f70855b.getRepeatMode();
    }

    public void h1(int i10) {
        this.f70855b.setRepeatMode(i10);
    }

    public float i0() {
        return this.f70855b.o();
    }

    public void i1(boolean z10) {
        this.f70858e = z10;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@androidx.annotation.o0 Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f70871p1) {
            return;
        }
        this.f70871p1 = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return o0();
    }

    @androidx.annotation.q0
    public l1 j0() {
        return this.f70868o;
    }

    public void j1(float f10) {
        this.f70855b.D(f10);
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY})
    public Typeface k0(com.airbnb.lottie.model.c cVar) {
        Map<String, Typeface> map = this.f70865l;
        if (map != null) {
            String strB = cVar.b();
            if (map.containsKey(strB)) {
                return map.get(strB);
            }
            String strC = cVar.c();
            if (map.containsKey(strC)) {
                return map.get(strC);
            }
            String str = cVar.b() + "-" + cVar.d();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        com.airbnb.lottie.manager.a aVarU = U();
        if (aVarU != null) {
            return aVarU.b(cVar);
        }
        return null;
    }

    public void k1(Boolean bool) {
        this.f70856c = bool.booleanValue();
    }

    public boolean l0() {
        com.airbnb.lottie.model.layer.c cVar = this.f70874s;
        return cVar != null && cVar.O();
    }

    public void l1(l1 l1Var) {
        this.f70868o = l1Var;
    }

    public boolean m0() {
        com.airbnb.lottie.model.layer.c cVar = this.f70874s;
        return cVar != null && cVar.P();
    }

    public void m1(boolean z10) {
        this.f70855b.E(z10);
    }

    public boolean o0() {
        com.airbnb.lottie.utils.g gVar = this.f70855b;
        if (gVar == null) {
            return false;
        }
        return gVar.isRunning();
    }

    @androidx.annotation.q0
    public Bitmap o1(String str, @androidx.annotation.q0 Bitmap bitmap) {
        com.airbnb.lottie.manager.b bVarX = X();
        if (bVarX == null) {
            com.airbnb.lottie.utils.d.e("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        Bitmap bitmapF = bVarX.f(str, bitmap);
        invalidateSelf();
        return bitmapF;
    }

    boolean p0() {
        if (isVisible()) {
            return this.f70855b.isRunning();
        }
        c cVar = this.f70859f;
        return cVar == c.PLAY || cVar == c.RESUME;
    }

    public boolean p1() {
        return this.f70865l == null && this.f70868o == null && this.f70854a.c().x() > 0;
    }

    public boolean q0() {
        return this.f70878w;
    }

    public boolean r0() {
        return this.f70855b.getRepeatCount() == -1;
    }

    public boolean s0() {
        return this.f70869p;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@androidx.annotation.o0 Drawable drawable, @androidx.annotation.o0 Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@androidx.annotation.g0(from = 0, to = 255) int i10) {
        this.f70875t = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@androidx.annotation.q0 ColorFilter colorFilter) {
        com.airbnb.lottie.utils.d.e("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            c cVar = this.f70859f;
            if (cVar == c.PLAY) {
                v0();
                return visible;
            }
            if (cVar == c.RESUME) {
                D0();
                return visible;
            }
        } else {
            if (this.f70855b.isRunning()) {
                u0();
                this.f70859f = c.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f70859f = c.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    @androidx.annotation.l0
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        v0();
    }

    @Override // android.graphics.drawable.Animatable
    @androidx.annotation.l0
    public void stop() {
        L();
    }

    @Deprecated
    public void t0(boolean z10) {
        this.f70855b.setRepeatCount(z10 ? -1 : 0);
    }

    public void u(Animator.AnimatorListener animatorListener) {
        this.f70855b.addListener(animatorListener);
    }

    public void u0() {
        this.f70860g.clear();
        this.f70855b.q();
        if (isVisible()) {
            return;
        }
        this.f70859f = c.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@androidx.annotation.o0 Drawable drawable, @androidx.annotation.o0 Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    @androidx.annotation.x0(api = 19)
    public void v(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f70855b.addPauseListener(animatorPauseListener);
    }

    @androidx.annotation.l0
    public void v0() {
        if (this.f70874s == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.t0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar) {
                    this.f70770a.v0();
                }
            });
            return;
        }
        D();
        if (z() || g0() == 0) {
            if (isVisible()) {
                this.f70855b.r();
                this.f70859f = c.NONE;
            } else {
                this.f70859f = c.PLAY;
            }
        }
        if (z()) {
            return;
        }
        N0((int) (i0() < 0.0f ? c0() : b0()));
        this.f70855b.i();
        if (isVisible()) {
            return;
        }
        this.f70859f = c.NONE;
    }

    public void w(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f70855b.addUpdateListener(animatorUpdateListener);
    }

    public void w0() {
        this.f70855b.removeAllListeners();
    }

    public <T> void x(final com.airbnb.lottie.model.e eVar, final T t10, @androidx.annotation.q0 final com.airbnb.lottie.value.j<T> jVar) {
        com.airbnb.lottie.model.layer.c cVar = this.f70874s;
        if (cVar == null) {
            this.f70860g.add(new b() { // from class: com.airbnb.lottie.l0
                @Override // com.airbnb.lottie.w0.b
                public final void a(k kVar) {
                    this.f70367a.x(eVar, t10, jVar);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (eVar == com.airbnb.lottie.model.e.f70528c) {
            cVar.g(t10, jVar);
        } else if (eVar.d() != null) {
            eVar.d().g(t10, jVar);
        } else {
            List<com.airbnb.lottie.model.e> listC0 = C0(eVar);
            for (int i10 = 0; i10 < listC0.size(); i10++) {
                listC0.get(i10).d().g(t10, jVar);
            }
            zIsEmpty = true ^ listC0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t10 == b1.E) {
                e1(e0());
            }
        }
    }

    public void x0() {
        this.f70855b.removeAllUpdateListeners();
        this.f70855b.addUpdateListener(this.X);
    }

    public <T> void y(com.airbnb.lottie.model.e eVar, T t10, com.airbnb.lottie.value.l<T> lVar) {
        x(eVar, t10, new a(lVar));
    }

    public void y0(Animator.AnimatorListener animatorListener) {
        this.f70855b.removeListener(animatorListener);
    }

    @androidx.annotation.x0(api = 19)
    public void z0(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f70855b.removePauseListener(animatorPauseListener);
    }
}