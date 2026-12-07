package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import android.util.Rational;

/* JADX INFO: compiled from: ExposureStateImpl.java */
/* JADX INFO: loaded from: classes.dex */
class b4 implements androidx.camera.core.v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3180a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.w f3181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private int f3182c;

    b4(androidx.camera.camera2.internal.compat.w wVar, int i10) {
        this.f3181b = wVar;
        this.f3182c = i10;
    }

    @Override // androidx.camera.core.v0
    public int a() {
        int i10;
        synchronized (this.f3180a) {
            i10 = this.f3182c;
        }
        return i10;
    }

    @Override // androidx.camera.core.v0
    @androidx.annotation.o0
    public Rational b() {
        return !c() ? Rational.ZERO : (Rational) this.f3181b.a(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
    }

    @Override // androidx.camera.core.v0
    public boolean c() {
        Range range = (Range) this.f3181b.a(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
        return (range == null || ((Integer) range.getLower()).intValue() == 0 || ((Integer) range.getUpper()).intValue() == 0) ? false : true;
    }

    @Override // androidx.camera.core.v0
    @androidx.annotation.o0
    public Range<Integer> d() {
        return (Range) this.f3181b.a(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
    }

    void e(int i10) {
        synchronized (this.f3180a) {
            this.f3182c = i10;
        }
    }
}