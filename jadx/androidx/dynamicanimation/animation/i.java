package androidx.dynamicanimation.animation;

import androidx.annotation.x;
import androidx.dynamicanimation.animation.h;

/* JADX INFO: compiled from: FlingAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends h<i> {
    private final a H;

    /* JADX INFO: compiled from: FlingAnimation.java */
    static final class a implements l {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final float f45417d = -4.2f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final float f45418e = 62.5f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f45420b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f45419a = f45417d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final h.p f45421c = new h.p();

        a() {
        }

        @Override // androidx.dynamicanimation.animation.l
        public float a(float f10, float f11) {
            return f11 * this.f45419a;
        }

        @Override // androidx.dynamicanimation.animation.l
        public boolean b(float f10, float f11) {
            return Math.abs(f11) < this.f45420b;
        }

        float c() {
            return this.f45419a / f45417d;
        }

        void d(float f10) {
            this.f45419a = f10 * f45417d;
        }

        void e(float f10) {
            this.f45420b = f10 * f45418e;
        }

        h.p f(float f10, float f11, long j10) {
            this.f45421c.f45416b = (float) (Math.exp((j10 / 1000.0f) * this.f45419a) * ((double) f11));
            h.p pVar = this.f45421c;
            float f12 = pVar.f45416b;
            float f13 = ((f12 - f11) / this.f45419a) + f10;
            pVar.f45415a = f13;
            if (b(f13, f12)) {
                this.f45421c.f45416b = 0.0f;
            }
            return this.f45421c;
        }
    }

    public i(k kVar) {
        super(kVar);
        a aVar = new a();
        this.H = aVar;
        aVar.e(k());
    }

    @Override // androidx.dynamicanimation.animation.h
    boolean B(long j10) {
        h.p pVarF = this.H.f(this.f45401b, this.f45400a, j10);
        float f10 = pVarF.f45415a;
        this.f45401b = f10;
        float f11 = pVarF.f45416b;
        this.f45400a = f11;
        float f12 = this.f45407h;
        if (f10 < f12) {
            this.f45401b = f12;
            return true;
        }
        float f13 = this.f45406g;
        if (f10 <= f13) {
            return l(f10, f11);
        }
        this.f45401b = f13;
        return true;
    }

    public float C() {
        return this.H.c();
    }

    public i D(@x(from = 0.0d, fromInclusive = false) float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Friction must be positive");
        }
        this.H.d(f10);
        return this;
    }

    public i E(float f10) {
        this.f45406g = f10;
        return this;
    }

    public i F(float f10) {
        this.f45407h = f10;
        return this;
    }

    public i G(float f10) {
        this.f45400a = f10;
        return this;
    }

    @Override // androidx.dynamicanimation.animation.h
    float f(float f10, float f11) {
        return this.H.a(f10, f11);
    }

    @Override // androidx.dynamicanimation.animation.h
    boolean l(float f10, float f11) {
        return f10 >= this.f45406g || f10 <= this.f45407h || this.H.b(f10, f11);
    }

    @Override // androidx.dynamicanimation.animation.h
    public h r(float f10) {
        this.f45406g = f10;
        return this;
    }

    @Override // androidx.dynamicanimation.animation.h
    public h s(float f10) {
        this.f45407h = f10;
        return this;
    }

    @Override // androidx.dynamicanimation.animation.h
    public h x(float f10) {
        this.f45400a = f10;
        return this;
    }

    @Override // androidx.dynamicanimation.animation.h
    void y(float f10) {
        this.H.e(f10);
    }

    public <K> i(K k10, j<K> jVar) {
        super(k10, jVar);
        a aVar = new a();
        this.H = aVar;
        aVar.e(k());
    }
}