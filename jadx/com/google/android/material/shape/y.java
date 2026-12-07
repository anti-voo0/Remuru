package com.google.android.material.shape;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: ShapeableDelegateV22.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(22)
class y extends w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f80709f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f80710g = 0.0f;

    /* JADX INFO: compiled from: ShapeableDelegateV22.java */
    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            y yVar = y.this;
            if (yVar.f80706c == null || yVar.f80707d.isEmpty()) {
                return;
            }
            y yVar2 = y.this;
            RectF rectF = yVar2.f80707d;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, yVar2.f80710g);
        }
    }

    y(@o0 View view) {
        o(view);
    }

    private float n() {
        RectF rectF;
        r rVar = this.f80706c;
        if (rVar == null || (rectF = this.f80707d) == null) {
            return 0.0f;
        }
        return rVar.f80619f.a(rectF);
    }

    @androidx.annotation.u
    private void o(View view) {
        view.setOutlineProvider(new a());
    }

    private boolean p() {
        r rVar;
        if (this.f80707d.isEmpty() || (rVar = this.f80706c) == null) {
            return false;
        }
        return rVar.E(this.f80707d);
    }

    private boolean q() {
        r rVar;
        if (this.f80707d.isEmpty() || (rVar = this.f80706c) == null || !this.f80705b || rVar.E(this.f80707d) || !r(this.f80706c)) {
            return false;
        }
        float fA = this.f80706c.A().a(this.f80707d);
        float fA2 = this.f80706c.C().a(this.f80707d);
        float fA3 = this.f80706c.s().a(this.f80707d);
        float fA4 = this.f80706c.u().a(this.f80707d);
        if (fA == 0.0f && fA3 == 0.0f && fA2 == fA4) {
            RectF rectF = this.f80707d;
            rectF.set(rectF.left - fA2, rectF.top, rectF.right, rectF.bottom);
            this.f80710g = fA2;
            return true;
        }
        if (fA == 0.0f && fA2 == 0.0f && fA3 == fA4) {
            RectF rectF2 = this.f80707d;
            rectF2.set(rectF2.left, rectF2.top - fA3, rectF2.right, rectF2.bottom);
            this.f80710g = fA3;
            return true;
        }
        if (fA2 == 0.0f && fA4 == 0.0f && fA == fA3) {
            RectF rectF3 = this.f80707d;
            rectF3.set(rectF3.left, rectF3.top, rectF3.right + fA, rectF3.bottom);
            this.f80710g = fA;
            return true;
        }
        if (fA3 != 0.0f || fA4 != 0.0f || fA != fA2) {
            return false;
        }
        RectF rectF4 = this.f80707d;
        rectF4.set(rectF4.left, rectF4.top, rectF4.right, rectF4.bottom + fA);
        this.f80710g = fA;
        return true;
    }

    private static boolean r(r rVar) {
        return (rVar.z() instanceof p) && (rVar.B() instanceof p) && (rVar.r() instanceof p) && (rVar.t() instanceof p);
    }

    @Override // com.google.android.material.shape.w
    void b(@o0 View view) {
        this.f80710g = n();
        this.f80709f = p() || q();
        view.setClipToOutline(!j());
        if (j()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    @Override // com.google.android.material.shape.w
    boolean j() {
        return !this.f80709f || this.f80704a;
    }

    @m1
    float m() {
        return this.f80710g;
    }
}