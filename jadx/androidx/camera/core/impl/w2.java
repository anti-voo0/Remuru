package androidx.camera.core.impl;

/* JADX INFO: compiled from: RestrictedCameraControl.java */
/* JADX INFO: loaded from: classes.dex */
public class w2 extends m1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CameraControlInternal f4927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private final b3 f4928d;

    public w2(@androidx.annotation.o0 CameraControlInternal cameraControlInternal, @androidx.annotation.q0 b3 b3Var) {
        super(cameraControlInternal);
        this.f4927c = cameraControlInternal;
        this.f4928d = b3Var;
    }

    @Override // androidx.camera.core.impl.m1, androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> d(float f10) {
        return !androidx.camera.core.impl.utils.v.b(this.f4928d, 0) ? androidx.camera.core.impl.utils.futures.n.n(new IllegalStateException("Zoom is not supported")) : this.f4927c.d(f10);
    }

    @Override // androidx.camera.core.impl.m1, androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> e(boolean z10) {
        return !androidx.camera.core.impl.utils.v.b(this.f4928d, 6) ? androidx.camera.core.impl.utils.futures.n.n(new IllegalStateException("Torch is not supported")) : this.f4927c.e(z10);
    }

    @Override // androidx.camera.core.impl.m1, androidx.camera.core.impl.CameraControlInternal
    @androidx.annotation.o0
    public CameraControlInternal f() {
        return this.f4927c;
    }

    @Override // androidx.camera.core.impl.m1, androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<androidx.camera.core.y0> i(@androidx.annotation.o0 androidx.camera.core.x0 x0Var) {
        androidx.camera.core.x0 x0VarA = androidx.camera.core.impl.utils.v.a(this.f4928d, x0Var);
        return x0VarA == null ? androidx.camera.core.impl.utils.futures.n.n(new IllegalStateException("FocusMetering is not supported")) : this.f4927c.i(x0VarA);
    }

    @Override // androidx.camera.core.impl.m1, androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Integer> m(int i10) {
        return !androidx.camera.core.impl.utils.v.b(this.f4928d, 7) ? androidx.camera.core.impl.utils.futures.n.n(new IllegalStateException("ExposureCompensation is not supported")) : this.f4927c.m(i10);
    }

    @Override // androidx.camera.core.impl.m1, androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> o() {
        return this.f4927c.o();
    }

    @Override // androidx.camera.core.impl.m1, androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> setZoomRatio(float f10) {
        return !androidx.camera.core.impl.utils.v.b(this.f4928d, 0) ? androidx.camera.core.impl.utils.futures.n.n(new IllegalStateException("Zoom is not supported")) : this.f4927c.setZoomRatio(f10);
    }

    @androidx.annotation.q0
    public b3 w() {
        return this.f4928d;
    }
}