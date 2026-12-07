package androidx.camera.camera2.internal;

import android.annotation.SuppressLint;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.Set;

/* JADX INFO: compiled from: Camera2PhysicalCameraInfoImpl.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.camera.camera2.interop.n
public class t2 implements androidx.camera.core.v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    private final String f3852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.camera.camera2.internal.compat.w f3853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.camera.camera2.interop.j f3854h = new androidx.camera.camera2.interop.j(this);

    public t2(@androidx.annotation.o0 String str, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.k0 k0Var) throws CameraAccessExceptionCompat {
        this.f3852f = str;
        this.f3853g = k0Var.d(str);
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public androidx.lifecycle.v0<Integer> D() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public androidx.camera.core.v0 E() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public String H() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.v
    public float J() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @androidx.annotation.o0
    public androidx.camera.camera2.interop.j L() {
        return this.f3854h;
    }

    @androidx.annotation.o0
    public androidx.camera.camera2.internal.compat.w M() {
        return this.f3853g;
    }

    int N() {
        Integer num = (Integer) this.f3853g.a(CameraCharacteristics.SENSOR_ORIENTATION);
        num.getClass();
        return num.intValue();
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public androidx.lifecycle.v0<androidx.camera.core.y> c() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public androidx.camera.core.x g() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @androidx.annotation.o0
    public String h() {
        return this.f3852f;
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public Set<androidx.camera.core.v> i() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public Set<androidx.camera.core.m0> k(@androidx.annotation.o0 Set<androidx.camera.core.m0> set) {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.v
    public int l() {
        Integer num = (Integer) this.f3853g.a(CameraCharacteristics.LENS_FACING);
        androidx.core.util.t.b(num != null, "Unable to get the lens facing of the camera.");
        return z4.a(num.intValue());
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public Set<Range<Integer>> m() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.v
    public boolean o() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.v
    public int p(int i10) {
        return androidx.camera.core.impl.utils.e.b(androidx.camera.core.impl.utils.e.c(i10), N(), 1 == l());
    }

    @Override // androidx.camera.core.v
    @androidx.camera.core.u0
    @SuppressLint({"NullAnnotationGroup"})
    public boolean q() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public androidx.lifecycle.v0<androidx.camera.core.w3> s() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.v
    public int t() {
        return p(0);
    }

    @Override // androidx.camera.core.v
    public boolean u(@androidx.annotation.o0 androidx.camera.core.x0 x0Var) {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.v
    public boolean v() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.v
    public boolean z() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }
}