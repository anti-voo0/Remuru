package androidx.camera.camera2.internal;

/* JADX INFO: compiled from: ZoomStateImpl.java */
/* JADX INFO: loaded from: classes.dex */
class p6 implements androidx.camera.core.w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f3776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f3777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f3778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f3779d;

    p6(float f10, float f11) {
        this.f3777b = f10;
        this.f3778c = f11;
    }

    private float d(float f10) {
        float f11 = this.f3777b;
        float f12 = this.f3778c;
        if (f11 == f12) {
            return 0.0f;
        }
        if (f10 == f11) {
            return 1.0f;
        }
        if (f10 == f12) {
            return 0.0f;
        }
        float f13 = 1.0f / f12;
        return ((1.0f / f10) - f13) / ((1.0f / f11) - f13);
    }

    private float e(float f10) {
        if (f10 == 1.0f) {
            return this.f3777b;
        }
        if (f10 == 0.0f) {
            return this.f3778c;
        }
        float f11 = this.f3777b;
        float f12 = this.f3778c;
        double d10 = 1.0f / f12;
        return (float) o1.a.c(1.0d / (((((double) (1.0f / f11)) - d10) * ((double) f10)) + d10), f12, f11);
    }

    @Override // androidx.camera.core.w3
    public float a() {
        return this.f3777b;
    }

    @Override // androidx.camera.core.w3
    public float b() {
        return this.f3779d;
    }

    @Override // androidx.camera.core.w3
    public float c() {
        return this.f3778c;
    }

    void f(float f10) throws IllegalArgumentException {
        if (f10 <= 1.0f && f10 >= 0.0f) {
            this.f3779d = f10;
            this.f3776a = e(f10);
        } else {
            throw new IllegalArgumentException("Requested linearZoom " + f10 + " is not within valid range [0..1]");
        }
    }

    void g(float f10) throws IllegalArgumentException {
        if (f10 <= this.f3777b && f10 >= this.f3778c) {
            this.f3776a = f10;
            this.f3779d = d(f10);
            return;
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + this.f3778c + " , " + this.f3777b + "]");
    }

    @Override // androidx.camera.core.w3
    public float getZoomRatio() {
        return this.f3776a;
    }
}