package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: compiled from: StopLogicEngine.java */
/* JADX INFO: loaded from: classes2.dex */
public class s implements r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f39276q = 1.0E-5f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f39277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f39278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f39279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f39280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f39281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f39282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f39283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f39284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f39285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f39286j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f39287k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f39289m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f39290n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f39291o;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f39288l = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f39292p = false;

    /* JADX INFO: compiled from: StopLogicEngine.java */
    public static class a implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f39293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f39294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f39295c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f39296d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f39297e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f39298f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f39299g = false;

        @Override // androidx.constraintlayout.core.motion.utils.r
        public String A(String str, float f10) {
            return this.f39297e + " " + this.f39296d;
        }

        @Override // androidx.constraintlayout.core.motion.utils.r
        public float a() {
            return this.f39296d;
        }

        public void b(float f10, float f11, float f12) {
            this.f39299g = false;
            this.f39293a = f11;
            this.f39294b = f12;
            this.f39298f = f10;
            float f13 = (f11 - f10) / (f12 / 2.0f);
            this.f39297e = f13;
            this.f39295c = (-f12) / f13;
        }

        @Override // androidx.constraintlayout.core.motion.utils.r
        public float getInterpolation(float f10) {
            if (f10 > this.f39297e) {
                this.f39299g = true;
                return this.f39293a;
            }
            z(f10);
            return ((((this.f39295c * f10) / 2.0f) + this.f39294b) * f10) + this.f39298f;
        }

        @Override // androidx.constraintlayout.core.motion.utils.r
        public boolean y() {
            return this.f39299g;
        }

        @Override // androidx.constraintlayout.core.motion.utils.r
        public float z(float f10) {
            if (f10 > this.f39297e) {
                return 0.0f;
            }
            float f11 = (this.f39295c * f10) + this.f39294b;
            this.f39296d = f11;
            return f11;
        }
    }

    private float b(float f10) {
        this.f39292p = false;
        float f11 = this.f39280d;
        if (f10 <= f11) {
            float f12 = this.f39277a;
            return ((((this.f39278b - f12) * f10) * f10) / (f11 * 2.0f)) + (f12 * f10);
        }
        int i10 = this.f39286j;
        if (i10 == 1) {
            return this.f39283g;
        }
        float f13 = f10 - f11;
        float f14 = this.f39281e;
        if (f13 < f14) {
            float f15 = this.f39283g;
            float f16 = this.f39278b;
            return ((((this.f39279c - f16) * f13) * f13) / (f14 * 2.0f)) + (f16 * f13) + f15;
        }
        if (i10 == 2) {
            return this.f39284h;
        }
        float f17 = f13 - f14;
        float f18 = this.f39282f;
        if (f17 > f18) {
            this.f39292p = true;
            return this.f39285i;
        }
        float f19 = this.f39284h;
        float f20 = this.f39279c;
        return ((f20 * f17) + f19) - (((f20 * f17) * f17) / (f18 * 2.0f));
    }

    private void d(float f10, float f11, float f12, float f13, float f14) {
        this.f39292p = false;
        this.f39285i = f11;
        if (f10 == 0.0f) {
            f10 = 1.0E-4f;
        }
        float f15 = f10 / f12;
        float f16 = (f15 * f10) / 2.0f;
        if (f10 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f11 - ((((-f10) / f12) * f10) / 2.0f)) * f12);
            if (fSqrt < f13) {
                this.f39287k = "backward accelerate, decelerate";
                this.f39286j = 2;
                this.f39277a = f10;
                this.f39278b = fSqrt;
                this.f39279c = 0.0f;
                float f17 = (fSqrt - f10) / f12;
                this.f39280d = f17;
                this.f39281e = fSqrt / f12;
                this.f39283g = ((f10 + fSqrt) * f17) / 2.0f;
                this.f39284h = f11;
                this.f39285i = f11;
                return;
            }
            this.f39287k = "backward accelerate cruse decelerate";
            this.f39286j = 3;
            this.f39277a = f10;
            this.f39278b = f13;
            this.f39279c = f13;
            float f18 = (f13 - f10) / f12;
            this.f39280d = f18;
            float f19 = f13 / f12;
            this.f39282f = f19;
            float f20 = ((f10 + f13) * f18) / 2.0f;
            float f21 = (f19 * f13) / 2.0f;
            this.f39281e = ((f11 - f20) - f21) / f13;
            this.f39283g = f20;
            this.f39284h = f11 - f21;
            this.f39285i = f11;
            return;
        }
        if (f16 >= f11) {
            this.f39287k = "hard stop";
            this.f39286j = 1;
            this.f39277a = f10;
            this.f39278b = 0.0f;
            this.f39283g = f11;
            this.f39280d = (2.0f * f11) / f10;
            return;
        }
        float f22 = f11 - f16;
        float f23 = f22 / f10;
        if (f23 + f15 < f14) {
            this.f39287k = "cruse decelerate";
            this.f39286j = 2;
            this.f39277a = f10;
            this.f39278b = f10;
            this.f39279c = 0.0f;
            this.f39283g = f22;
            this.f39284h = f11;
            this.f39280d = f23;
            this.f39281e = f15;
            return;
        }
        float fSqrt2 = (float) Math.sqrt(((f10 * f10) / 2.0f) + (f12 * f11));
        float f24 = (fSqrt2 - f10) / f12;
        this.f39280d = f24;
        float f25 = fSqrt2 / f12;
        this.f39281e = f25;
        if (fSqrt2 < f13) {
            this.f39287k = "accelerate decelerate";
            this.f39286j = 2;
            this.f39277a = f10;
            this.f39278b = fSqrt2;
            this.f39279c = 0.0f;
            this.f39280d = f24;
            this.f39281e = f25;
            this.f39283g = ((f10 + fSqrt2) * f24) / 2.0f;
            this.f39284h = f11;
            return;
        }
        this.f39287k = "accelerate cruse decelerate";
        this.f39286j = 3;
        this.f39277a = f10;
        this.f39278b = f13;
        this.f39279c = f13;
        float f26 = (f13 - f10) / f12;
        this.f39280d = f26;
        float f27 = f13 / f12;
        this.f39282f = f27;
        float f28 = ((f10 + f13) * f26) / 2.0f;
        float f29 = (f27 * f13) / 2.0f;
        this.f39281e = ((f11 - f28) - f29) / f13;
        this.f39283g = f28;
        this.f39284h = f11 - f29;
        this.f39285i = f11;
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public String A(String str, float f10) {
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(android.support.v4.media.c.a(androidx.camera.core.processing.util.e.a(str, " ===== "), this.f39287k, "\n"), str);
        sbA.append(this.f39288l ? "backwards" : "forward ");
        sbA.append(" time = ");
        sbA.append(f10);
        sbA.append("  stages ");
        String str2 = android.support.v4.media.b.a(sbA, this.f39286j, "\n") + str + " dur " + this.f39280d + " vel " + this.f39277a + " pos " + this.f39283g + "\n";
        if (this.f39286j > 1) {
            str2 = str2 + str + " dur " + this.f39281e + " vel " + this.f39278b + " pos " + this.f39284h + "\n";
        }
        if (this.f39286j > 2) {
            str2 = str2 + str + " dur " + this.f39282f + " vel " + this.f39279c + " pos " + this.f39285i + "\n";
        }
        float f11 = this.f39280d;
        if (f10 <= f11) {
            return androidx.camera.core.impl.utils.i.a(str2, str, "stage 0\n");
        }
        int i10 = this.f39286j;
        if (i10 == 1) {
            return androidx.camera.core.impl.utils.i.a(str2, str, "end stage 0\n");
        }
        float f12 = f10 - f11;
        float f13 = this.f39281e;
        return f12 < f13 ? androidx.camera.core.impl.utils.i.a(str2, str, " stage 1\n") : i10 == 2 ? androidx.camera.core.impl.utils.i.a(str2, str, "end stage 1\n") : f12 - f13 < this.f39282f ? androidx.camera.core.impl.utils.i.a(str2, str, " stage 2\n") : androidx.camera.core.impl.utils.i.a(str2, str, " end stage 2\n");
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public float a() {
        return this.f39288l ? -z(this.f39291o) : z(this.f39291o);
    }

    public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f39292p = false;
        this.f39289m = f10;
        boolean z10 = f10 > f11;
        this.f39288l = z10;
        if (z10) {
            d(-f12, f10 - f11, f14, f15, f13);
        } else {
            d(f12, f11 - f10, f14, f15, f13);
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public float getInterpolation(float f10) {
        float fB = b(f10);
        this.f39290n = fB;
        this.f39291o = f10;
        return this.f39288l ? this.f39289m - fB : this.f39289m + fB;
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public boolean y() {
        return a() < f39276q && Math.abs(this.f39285i - this.f39290n) < f39276q;
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public float z(float f10) {
        float f11;
        float f12;
        float f13 = this.f39280d;
        if (f10 <= f13) {
            f11 = this.f39277a;
            f12 = this.f39278b;
        } else {
            int i10 = this.f39286j;
            if (i10 == 1) {
                return 0.0f;
            }
            f10 -= f13;
            f13 = this.f39281e;
            if (f10 >= f13) {
                if (i10 == 2) {
                    return 0.0f;
                }
                float f14 = f10 - f13;
                float f15 = this.f39282f;
                if (f14 >= f15) {
                    return 0.0f;
                }
                float f16 = this.f39279c;
                return f16 - ((f14 * f16) / f15);
            }
            f11 = this.f39278b;
            f12 = this.f39279c;
        }
        return (((f12 - f11) * f10) / f13) + f11;
    }
}