package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.vectordrawable.graphics.drawable.b;
import com.bumptech.glide.load.m;
import com.bumptech.glide.load.resource.gif.g;
import com.bumptech.glide.util.k;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: GifDrawable.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends Drawable implements g.b, Animatable, androidx.vectordrawable.graphics.drawable.b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f75822l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f75823m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f75824n = 119;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f75825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f75826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f75827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f75828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f75829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f75830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f75831g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f75832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f75833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f75834j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<b.a> f75835k;

    /* JADX INFO: compiled from: GifDrawable.java */
    static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @m1
        final g f75836a;

        a(g gVar) {
            this.f75836a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable() {
            return new c(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable(Resources resources) {
            return new c(this);
        }
    }

    @Deprecated
    public c(Context context, com.bumptech.glide.gifdecoder.a aVar, com.bumptech.glide.load.engine.bitmap_recycle.e eVar, m<Bitmap> mVar, int i10, int i11, Bitmap bitmap) {
        this(context, aVar, mVar, i10, i11, bitmap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback e() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect g() {
        if (this.f75834j == null) {
            this.f75834j = new Rect();
        }
        return this.f75834j;
    }

    private Paint l() {
        if (this.f75833i == null) {
            this.f75833i = new Paint(2);
        }
        return this.f75833i;
    }

    private void o() {
        List<b.a> list = this.f75835k;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f75835k.get(i10).b(this);
            }
        }
    }

    private void q() {
        this.f75830f = 0;
    }

    private void v() {
        k.a(!this.f75828d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f75825a.f75836a.f() == 1) {
            invalidateSelf();
        } else {
            if (this.f75826b) {
                return;
            }
            this.f75826b = true;
            this.f75825a.f75836a.v(this);
            invalidateSelf();
        }
    }

    private void w() {
        this.f75826b = false;
        this.f75825a.f75836a.w(this);
    }

    @Override // com.bumptech.glide.load.resource.gif.g.b
    public void a() {
        if (e() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (j() == i() - 1) {
            this.f75830f++;
        }
        int i10 = this.f75831g;
        if (i10 == -1 || this.f75830f < i10) {
            return;
        }
        o();
        stop();
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public boolean b(@o0 b.a aVar) {
        List<b.a> list = this.f75835k;
        if (list == null || aVar == null) {
            return false;
        }
        return list.remove(aVar);
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public void c(@o0 b.a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.f75835k == null) {
            this.f75835k = new ArrayList();
        }
        this.f75835k.add(aVar);
    }

    @Override // androidx.vectordrawable.graphics.drawable.b
    public void d() {
        List<b.a> list = this.f75835k;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        if (this.f75828d) {
            return;
        }
        if (this.f75832h) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), g());
            this.f75832h = false;
        }
        canvas.drawBitmap(this.f75825a.f75836a.c(), (Rect) null, g(), l());
    }

    public ByteBuffer f() {
        return this.f75825a.f75836a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f75825a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f75825a.f75836a.i();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f75825a.f75836a.m();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public Bitmap h() {
        return this.f75825a.f75836a.e();
    }

    public int i() {
        return this.f75825a.f75836a.f();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f75826b;
    }

    public int j() {
        return this.f75825a.f75836a.d();
    }

    public m<Bitmap> k() {
        return this.f75825a.f75836a.h();
    }

    public int m() {
        return this.f75825a.f75836a.l();
    }

    boolean n() {
        return this.f75828d;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f75832h = true;
    }

    public void p() {
        this.f75828d = true;
        this.f75825a.f75836a.a();
    }

    public void r(m<Bitmap> mVar, Bitmap bitmap) {
        this.f75825a.f75836a.q(mVar, bitmap);
    }

    void s(boolean z10) {
        this.f75826b = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        l().setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        l().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        k.a(!this.f75828d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f75829e = z10;
        if (!z10) {
            w();
        } else if (this.f75827c) {
            v();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f75827c = true;
        this.f75830f = 0;
        if (this.f75829e) {
            v();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f75827c = false;
        w();
    }

    public void t(int i10) {
        if (i10 <= 0 && i10 != -1 && i10 != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        }
        if (i10 != 0) {
            this.f75831g = i10;
        } else {
            int iJ = this.f75825a.f75836a.j();
            this.f75831g = iJ != 0 ? iJ : -1;
        }
    }

    public void u() {
        k.a(!this.f75826b, "You cannot restart a currently running animation.");
        this.f75825a.f75836a.r();
        start();
    }

    public c(Context context, com.bumptech.glide.gifdecoder.a aVar, m<Bitmap> mVar, int i10, int i11, Bitmap bitmap) {
        this(new a(new g(com.bumptech.glide.b.d(context), aVar, i10, i11, mVar, bitmap)));
    }

    c(a aVar) {
        this.f75829e = true;
        this.f75831g = -1;
        k.e(aVar, "Argument must not be null");
        this.f75825a = aVar;
    }

    @m1
    c(g gVar, Paint paint) {
        this(new a(gVar));
        this.f75833i = paint;
    }
}