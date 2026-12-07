package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: compiled from: SpringStopEngine.java */
/* JADX INFO: loaded from: classes2.dex */
public class p implements r {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final double f39262l = Double.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f39265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f39266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f39267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f39268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f39269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f39270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f39271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f39272j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f39263a = 0.5d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f39264b = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f39273k = 0;

    private void b(double d10) {
        if (d10 <= 0.0d) {
            return;
        }
        double d11 = this.f39265c;
        double d12 = this.f39263a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d11 / ((double) this.f39271i)) * d10) * 4.0d)) + 1.0d);
        double d13 = d10 / ((double) iSqrt);
        int i10 = 0;
        while (i10 < iSqrt) {
            float f10 = this.f39269g;
            double d14 = this.f39266d;
            float f11 = this.f39270h;
            double d15 = d11;
            double d16 = ((-d11) * (((double) f10) - d14)) - (((double) f11) * d12);
            float f12 = this.f39271i;
            double d17 = d12;
            double d18 = (((d16 / ((double) f12)) * d13) / 2.0d) + ((double) f11);
            double d19 = ((((-((((d13 * d18) / 2.0d) + ((double) f10)) - d14)) * d15) - (d18 * d17)) / ((double) f12)) * d13;
            double d20 = (d19 / 2.0d) + ((double) f11);
            float f13 = f11 + ((float) d19);
            this.f39270h = f13;
            float f14 = f10 + ((float) (d20 * d13));
            this.f39269g = f14;
            int i11 = this.f39273k;
            if (i11 > 0) {
                if (f14 < 0.0f && (i11 & 1) == 1) {
                    this.f39269g = -f14;
                    this.f39270h = -f13;
                }
                float f15 = this.f39269g;
                if (f15 > 1.0f && (i11 & 2) == 2) {
                    this.f39269g = 2.0f - f15;
                    this.f39270h = -this.f39270h;
                }
            }
            i10++;
            d11 = d15;
            d12 = d17;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public String A(String str, float f10) {
        return null;
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public float a() {
        return 0.0f;
    }

    public float c() {
        double d10 = this.f39265c;
        return ((float) (((-d10) * (((double) this.f39269g) - this.f39266d)) - (this.f39263a * ((double) this.f39270h)))) / this.f39271i;
    }

    void d(String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str2 = ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "() ";
        System.out.println(str2 + str);
    }

    public void e(float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i10) {
        this.f39266d = f11;
        this.f39263a = f15;
        this.f39264b = false;
        this.f39269g = f10;
        this.f39267e = f12;
        this.f39265c = f14;
        this.f39271i = f13;
        this.f39272j = f16;
        this.f39273k = i10;
        this.f39268f = 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public float getInterpolation(float f10) {
        b(f10 - this.f39268f);
        this.f39268f = f10;
        if (y()) {
            this.f39269g = (float) this.f39266d;
        }
        return this.f39269g;
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public boolean y() {
        double d10 = ((double) this.f39269g) - this.f39266d;
        double d11 = this.f39265c;
        double d12 = this.f39270h;
        return Math.sqrt((((d11 * d10) * d10) + ((d12 * d12) * ((double) this.f39271i))) / d11) <= ((double) this.f39272j);
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public float z(float f10) {
        return this.f39270h;
    }
}