package com.google.android.material.loadingindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.vectordrawable.graphics.drawable.i;
import k5.a;

/* JADX INFO: compiled from: LoadingIndicatorDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final Context f79800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final LoadingIndicatorSpec f79801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private c f79802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private a f79803e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @g0(from = 0, to = 255)
    int f79805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Drawable f79806h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.material.progressindicator.a f79799a = new com.google.android.material.progressindicator.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    Paint f79804f = new Paint();

    b(@o0 Context context, @o0 LoadingIndicatorSpec loadingIndicatorSpec, @o0 c cVar, @o0 a aVar) {
        this.f79800b = context;
        this.f79801c = loadingIndicatorSpec;
        this.f79802d = cVar;
        this.f79803e = aVar;
        aVar.j(this);
        setAlpha(255);
    }

    @o0
    public static b a(@o0 Context context, @o0 LoadingIndicatorSpec loadingIndicatorSpec) {
        b bVar = new b(context, loadingIndicatorSpec, new c(loadingIndicatorSpec), new a(loadingIndicatorSpec));
        bVar.f79806h = i.e(context.getResources(), a.g.f105620q, null);
        return bVar;
    }

    private boolean e() {
        com.google.android.material.progressindicator.a aVar = this.f79799a;
        return aVar != null && aVar.a(this.f79800b.getContentResolver()) == 0.0f;
    }

    @o0
    a b() {
        return this.f79803e;
    }

    @o0
    c c() {
        return this.f79802d;
    }

    @q0
    @c1({c1.a.LIBRARY_GROUP})
    public Drawable d() {
        return this.f79806h;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        Drawable drawable;
        Rect rect = new Rect();
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            if (e() && (drawable = this.f79806h) != null) {
                drawable.setBounds(bounds);
                this.f79806h.setTint(this.f79801c.f79781e[0]);
                this.f79806h.draw(canvas);
            } else {
                canvas.save();
                this.f79802d.a(canvas, bounds);
                this.f79802d.b(canvas, this.f79804f, this.f79801c.f79782f, this.f79805g);
                this.f79802d.c(canvas, this.f79804f, this.f79803e.f79797h, this.f79805g);
                canvas.restore();
            }
        }
    }

    void f(@o0 a aVar) {
        this.f79803e = aVar;
        aVar.j(this);
    }

    void g(@o0 c cVar) {
        this.f79802d = cVar;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f79805g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f79802d.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f79802d.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @m1
    public void h(@q0 Drawable drawable) {
        this.f79806h = drawable;
    }

    @y5.a
    public boolean i(boolean z10, boolean z11, boolean z12) {
        boolean visible = super.setVisible(z10, z11);
        this.f79803e.e();
        if (z10 && z12 && !e()) {
            this.f79803e.o();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@o0 Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@o0 Drawable drawable, @o0 Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f79805g != i10) {
            this.f79805g = i10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@q0 ColorFilter colorFilter) {
        this.f79804f.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    @y5.a
    public boolean setVisible(boolean z10, boolean z11) {
        return i(z10, z11, z10);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@o0 Drawable drawable, @o0 Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}