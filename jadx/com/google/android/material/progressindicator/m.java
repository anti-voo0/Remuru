package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.progressindicator.c;
import com.google.android.material.progressindicator.k;
import k5.a;

/* JADX INFO: compiled from: IndeterminateDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
public final class m<S extends c> extends j {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private k<S> f80205u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private l<ObjectAnimator> f80206v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Drawable f80207w;

    m(@o0 Context context, @o0 c cVar, @o0 k<S> kVar, @o0 l<ObjectAnimator> lVar) {
        super(context, cVar);
        this.f80205u = kVar;
        J(lVar);
    }

    @o0
    public static m<CircularProgressIndicatorSpec> B(@o0 Context context, @o0 CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return C(context, circularProgressIndicatorSpec, new d(circularProgressIndicatorSpec));
    }

    @o0
    static m<CircularProgressIndicatorSpec> C(@o0 Context context, @o0 CircularProgressIndicatorSpec circularProgressIndicatorSpec, @o0 d dVar) {
        m<CircularProgressIndicatorSpec> mVar = new m<>(context, circularProgressIndicatorSpec, dVar, circularProgressIndicatorSpec.f80059q == 1 ? new f(context, circularProgressIndicatorSpec) : new e(circularProgressIndicatorSpec));
        ((m) mVar).f80207w = androidx.vectordrawable.graphics.drawable.i.e(context.getResources(), a.g.f105620q, null);
        return mVar;
    }

    @o0
    public static m<LinearProgressIndicatorSpec> D(@o0 Context context, @o0 LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return E(context, linearProgressIndicatorSpec, new n(linearProgressIndicatorSpec));
    }

    @o0
    static m<LinearProgressIndicatorSpec> E(@o0 Context context, @o0 LinearProgressIndicatorSpec linearProgressIndicatorSpec, @o0 n nVar) {
        return new m<>(context, linearProgressIndicatorSpec, nVar, linearProgressIndicatorSpec.f80064q == 0 ? new o(linearProgressIndicatorSpec) : new p(context, linearProgressIndicatorSpec));
    }

    private boolean I() {
        a aVar = this.f80169c;
        return aVar != null && aVar.a(this.f80167a.getContentResolver()) == 0.0f;
    }

    @Override // com.google.android.material.progressindicator.j
    boolean A(boolean z10, boolean z11, boolean z12) {
        Drawable drawable;
        boolean zA = super.A(z10, z11, z12);
        if (I() && (drawable = this.f80207w) != null) {
            return drawable.setVisible(z10, z11);
        }
        if (!super.isRunning()) {
            this.f80206v.a();
        }
        if (!z10 || !z12) {
            return zA;
        }
        this.f80206v.i();
        return zA;
    }

    @o0
    l<ObjectAnimator> F() {
        return this.f80206v;
    }

    @o0
    k<S> G() {
        return this.f80205u;
    }

    @q0
    @c1({c1.a.LIBRARY_GROUP})
    public Drawable H() {
        return this.f80207w;
    }

    void J(@o0 l<ObjectAnimator> lVar) {
        this.f80206v = lVar;
        lVar.e(this);
    }

    void K(@o0 k<S> kVar) {
        this.f80205u = kVar;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @m1
    public void L(@q0 Drawable drawable) {
        this.f80207w = drawable;
    }

    @Override // com.google.android.material.progressindicator.j, androidx.vectordrawable.graphics.drawable.b
    public /* bridge */ /* synthetic */ boolean b(@o0 b.a aVar) {
        return super.b(aVar);
    }

    @Override // com.google.android.material.progressindicator.j, androidx.vectordrawable.graphics.drawable.b
    public /* bridge */ /* synthetic */ void c(@o0 b.a aVar) {
        super.c(aVar);
    }

    @Override // com.google.android.material.progressindicator.j, androidx.vectordrawable.graphics.drawable.b
    public /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0104  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(@o0 Canvas canvas) {
        Canvas canvas2;
        int i10;
        Drawable drawable;
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.f80182p)) {
            int i11 = 0;
            if (I() && (drawable = this.f80207w) != null) {
                drawable.setBounds(getBounds());
                this.f80207w.setTint(this.f80168b.f80078e[0]);
                this.f80207w.draw(canvas);
                return;
            }
            canvas.save();
            this.f80205u.h(canvas, getBounds(), k(), super.q(), super.p());
            int i12 = this.f80168b.f80082i;
            int alpha = super.getAlpha();
            c cVar = this.f80168b;
            boolean z10 = (cVar instanceof LinearProgressIndicatorSpec) || ((cVar instanceof CircularProgressIndicatorSpec) && ((CircularProgressIndicatorSpec) cVar).f80063u);
            boolean z11 = z10 && i12 == 0 && !cVar.b(false);
            if (z11) {
                canvas2 = canvas;
                this.f80205u.d(canvas2, this.f80180n, 0.0f, 1.0f, this.f80168b.f80079f, alpha, 0);
            } else {
                if (z10) {
                    k.a aVar = this.f80206v.f80204b.get(0);
                    k.a aVar2 = (k.a) androidx.appcompat.view.menu.d.a(this.f80206v.f80204b, 1);
                    k<S> kVar = this.f80205u;
                    if (kVar instanceof n) {
                        i10 = i12;
                        kVar.d(canvas, this.f80180n, 0.0f, aVar.f80191a, this.f80168b.f80079f, alpha, i10);
                        canvas2 = canvas;
                        this.f80205u.d(canvas2, this.f80180n, aVar2.f80192b, 1.0f, this.f80168b.f80079f, alpha, i10);
                    } else {
                        canvas2 = canvas;
                        i10 = i12;
                        canvas.save();
                        canvas.rotate(aVar2.f80197g);
                        this.f80205u.d(canvas2, this.f80180n, aVar2.f80192b, aVar.f80191a + 1.0f, this.f80168b.f80079f, alpha, i10);
                        canvas.restore();
                    }
                    while (i11 < this.f80206v.f80204b.size()) {
                        k.a aVar3 = this.f80206v.f80204b.get(i11);
                        aVar3.f80196f = m();
                        this.f80205u.c(canvas, this.f80180n, aVar3, super.getAlpha());
                        if (i11 > 0 && !z11 && z10) {
                            this.f80205u.d(canvas2, this.f80180n, this.f80206v.f80204b.get(i11 - 1).f80192b, aVar3.f80191a, this.f80168b.f80079f, alpha, i10);
                        }
                        i11++;
                        canvas2 = canvas;
                    }
                    canvas.restore();
                }
                canvas2 = canvas;
            }
            i10 = i12;
            while (i11 < this.f80206v.f80204b.size()) {
            }
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f80205u.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f80205u.f();
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return -3;
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.j
    public boolean n() {
        return z(false, false, false);
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean p() {
        return super.p();
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean q() {
        return super.q();
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(@g0(from = 0, to = 255) int i10) {
        super.setAlpha(i10);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(@q0 ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        return z(z10, z11, true);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean z(boolean z10, boolean z11, boolean z12) {
        return super.z(z10, z11, z12);
    }
}