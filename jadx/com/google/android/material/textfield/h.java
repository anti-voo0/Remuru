package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.shape.k;

/* JADX INFO: compiled from: CutoutDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
class h extends com.google.android.material.shape.k {

    @o0
    b Z;

    /* JADX INFO: compiled from: CutoutDrawable.java */
    private static class c extends h {
        c(@o0 b bVar) {
            super(bVar);
        }

        @Override // com.google.android.material.shape.k
        protected void B(@o0 Canvas canvas) {
            if (this.Z.f81187w.isEmpty()) {
                super.B(canvas);
                return;
            }
            canvas.save();
            canvas.clipOutRect(this.Z.f81187w);
            super.B(canvas);
            canvas.restore();
        }
    }

    static h m1(@q0 com.google.android.material.shape.r rVar) {
        if (rVar == null) {
            rVar = new com.google.android.material.shape.r();
        }
        return n1(new b(rVar, new RectF()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h n1(@o0 b bVar) {
        return new c(bVar);
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable
    @o0
    public Drawable mutate() {
        this.Z = new b(this.Z);
        return this;
    }

    boolean o1() {
        return !this.Z.f81187w.isEmpty();
    }

    void p1() {
        q1(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void q1(float f10, float f11, float f12, float f13) {
        if (f10 == this.Z.f81187w.left && f11 == this.Z.f81187w.top && f12 == this.Z.f81187w.right && f13 == this.Z.f81187w.bottom) {
            return;
        }
        this.Z.f81187w.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    void r1(@o0 RectF rectF) {
        q1(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: compiled from: CutoutDrawable.java */
    private static final class b extends k.d {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @o0
        private final RectF f81187w;

        @Override // com.google.android.material.shape.k.d, android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable() {
            h hVarN1 = h.n1(this);
            hVarN1.invalidateSelf();
            return hVarN1;
        }

        private b(@o0 com.google.android.material.shape.r rVar, @o0 RectF rectF) {
            super(rVar, null);
            this.f81187w = rectF;
        }

        private b(@o0 b bVar) {
            super(bVar);
            this.f81187w = bVar.f81187w;
        }
    }

    private h(@o0 b bVar) {
        super(bVar);
        this.Z = bVar;
    }
}