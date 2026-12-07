package androidx.dynamicanimation.animation;

import android.util.AndroidRuntimeException;
import androidx.annotation.l0;
import androidx.dynamicanimation.animation.h;

/* JADX INFO: compiled from: SpringAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n extends h<n> {
    private static final float K = Float.MAX_VALUE;
    private o H;
    private float I;
    private boolean J;

    public n(k kVar) {
        super(kVar);
        this.H = null;
        this.I = Float.MAX_VALUE;
        this.J = false;
    }

    private void F() {
        o oVar = this.H;
        if (oVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double d10 = oVar.d();
        if (d10 > this.f45406g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d10 < this.f45407h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // androidx.dynamicanimation.animation.h
    boolean B(long j10) {
        if (this.J) {
            float f10 = this.I;
            if (f10 != Float.MAX_VALUE) {
                this.H.h(f10);
                this.I = Float.MAX_VALUE;
            }
            this.f45401b = this.H.d();
            this.f45400a = 0.0f;
            this.J = false;
            return true;
        }
        if (this.I != Float.MAX_VALUE) {
            long j11 = j10 / 2;
            h.p pVarK = this.H.k(this.f45401b, this.f45400a, j11);
            this.H.h(this.I);
            this.I = Float.MAX_VALUE;
            h.p pVarK2 = this.H.k(pVarK.f45415a, pVarK.f45416b, j11);
            this.f45401b = pVarK2.f45415a;
            this.f45400a = pVarK2.f45416b;
        } else {
            h.p pVarK3 = this.H.k(this.f45401b, this.f45400a, j10);
            this.f45401b = pVarK3.f45415a;
            this.f45400a = pVarK3.f45416b;
        }
        float fMax = Math.max(this.f45401b, this.f45407h);
        this.f45401b = fMax;
        float fMin = Math.min(fMax, this.f45406g);
        this.f45401b = fMin;
        if (!this.H.b(fMin, this.f45400a)) {
            return false;
        }
        this.f45401b = this.H.d();
        this.f45400a = 0.0f;
        return true;
    }

    public void C(float f10) {
        if (this.f45405f) {
            this.I = f10;
            return;
        }
        if (this.H == null) {
            this.H = new o(f10);
        }
        this.H.h(f10);
        z();
    }

    public boolean D() {
        return this.H.f45436b > 0.0d;
    }

    public o E() {
        return this.H;
    }

    public n G(o oVar) {
        this.H = oVar;
        return this;
    }

    public void H() {
        if (!D()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (!g().k()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f45405f) {
            this.J = true;
        }
    }

    @Override // androidx.dynamicanimation.animation.h
    @l0
    public void d() {
        super.d();
        float f10 = this.I;
        if (f10 != Float.MAX_VALUE) {
            o oVar = this.H;
            if (oVar == null) {
                this.H = new o(f10);
            } else {
                oVar.h(f10);
            }
            this.I = Float.MAX_VALUE;
        }
    }

    @Override // androidx.dynamicanimation.animation.h
    float f(float f10, float f11) {
        return this.H.a(f10, f11);
    }

    @Override // androidx.dynamicanimation.animation.h
    boolean l(float f10, float f11) {
        return this.H.b(f10, f11);
    }

    @Override // androidx.dynamicanimation.animation.h
    void y(float f10) {
    }

    @Override // androidx.dynamicanimation.animation.h
    @l0
    public void z() {
        F();
        this.H.j(k());
        super.z();
    }

    public n(k kVar, float f10) {
        super(kVar);
        this.H = null;
        this.I = Float.MAX_VALUE;
        this.J = false;
        this.H = new o(f10);
    }

    public <K> n(K k10, j<K> jVar) {
        super(k10, jVar);
        this.H = null;
        this.I = Float.MAX_VALUE;
        this.J = false;
    }

    public <K> n(K k10, j<K> jVar, float f10) {
        super(k10, jVar);
        this.H = null;
        this.I = Float.MAX_VALUE;
        this.J = false;
        this.H = new o(f10);
    }
}