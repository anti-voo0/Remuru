package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.camera.core.impl.z2;
import androidx.camera.core.u1;
import java.util.List;

/* JADX INFO: compiled from: ForwardingCameraControl.java */
/* JADX INFO: loaded from: classes.dex */
public class m1 implements CameraControlInternal {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CameraControlInternal f4588b;

    public m1(@androidx.annotation.o0 CameraControlInternal cameraControlInternal) {
        this.f4588b = cameraControlInternal;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void a(boolean z10) {
        this.f4588b.a(z10);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    @androidx.annotation.o0
    public z2 b() {
        return this.f4588b.b();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void c(@androidx.annotation.o0 z2.b bVar) {
        this.f4588b.c(bVar);
    }

    @Override // androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> d(float f10) {
        return this.f4588b.d(f10);
    }

    @Override // androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> e(boolean z10) {
        return this.f4588b.e(z10);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    @androidx.annotation.o0
    public CameraControlInternal f() {
        return this.f4588b.f();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void g() {
        this.f4588b.g();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<List<Void>> h(@androidx.annotation.o0 List<u0> list, int i10, int i11) {
        return this.f4588b.h(list, i10, i11);
    }

    @Override // androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<androidx.camera.core.y0> i(@androidx.annotation.o0 androidx.camera.core.x0 x0Var) {
        return this.f4588b.i(x0Var);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void j() {
        this.f4588b.j();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void k(@androidx.annotation.o0 w0 w0Var) {
        this.f4588b.k(w0Var);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public boolean l() {
        return this.f4588b.l();
    }

    @Override // androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Integer> m(int i10) {
        return this.f4588b.m(i10);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public int n() {
        return this.f4588b.n();
    }

    @Override // androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> o() {
        return this.f4588b.o();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    @androidx.annotation.o0
    public Rect p() {
        return this.f4588b.p();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void q(int i10) {
        this.f4588b.q(i10);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    @androidx.annotation.o0
    public w0 r() {
        return this.f4588b.r();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    @androidx.annotation.m1
    public boolean s() {
        return this.f4588b.s();
    }

    @Override // androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> setZoomRatio(float f10) {
        return this.f4588b.setZoomRatio(f10);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<androidx.camera.core.imagecapture.k> t(int i10, int i11) {
        return this.f4588b.t(i10, i11);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void u(@androidx.annotation.q0 u1.o oVar) {
        this.f4588b.u(oVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void v() {
        this.f4588b.v();
    }
}