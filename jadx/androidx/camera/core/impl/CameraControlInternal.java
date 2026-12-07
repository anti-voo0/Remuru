package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.z2;
import androidx.camera.core.u1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface CameraControlInternal extends CameraControl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    public static final CameraControlInternal f4417a = new b();

    class a implements androidx.camera.core.imagecapture.k {
        a() {
        }

        @Override // androidx.camera.core.imagecapture.k
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<Void> a() {
            return androidx.camera.core.impl.utils.futures.n.p(null);
        }

        @Override // androidx.camera.core.imagecapture.k
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<Void> b() {
            return androidx.camera.core.impl.utils.futures.n.p(null);
        }
    }

    class b implements CameraControlInternal {
        b() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void a(boolean z10) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        @androidx.annotation.o0
        public z2 b() {
            return z2.b();
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void c(@androidx.annotation.o0 z2.b bVar) {
        }

        @Override // androidx.camera.core.CameraControl
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<Void> d(float f10) {
            return androidx.camera.core.impl.utils.futures.n.p(null);
        }

        @Override // androidx.camera.core.CameraControl
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<Void> e(boolean z10) {
            return androidx.camera.core.impl.utils.futures.n.p(null);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<List<Void>> h(@androidx.annotation.o0 List<u0> list, int i10, int i11) {
            return androidx.camera.core.impl.utils.futures.n.p(Collections.EMPTY_LIST);
        }

        @Override // androidx.camera.core.CameraControl
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<androidx.camera.core.y0> i(@androidx.annotation.o0 androidx.camera.core.x0 x0Var) {
            return androidx.camera.core.impl.utils.futures.n.p(androidx.camera.core.y0.b());
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void k(@androidx.annotation.o0 w0 w0Var) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public boolean l() {
            return false;
        }

        @Override // androidx.camera.core.CameraControl
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<Integer> m(int i10) {
            return androidx.camera.core.impl.utils.futures.n.p(0);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public int n() {
            return 2;
        }

        @Override // androidx.camera.core.CameraControl
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<Void> o() {
            return androidx.camera.core.impl.utils.futures.n.p(null);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        @androidx.annotation.o0
        public Rect p() {
            return new Rect();
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void q(int i10) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        @androidx.annotation.o0
        public w0 r() {
            return null;
        }

        @Override // androidx.camera.core.CameraControl
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<Void> setZoomRatio(float f10) {
            return androidx.camera.core.impl.utils.futures.n.p(null);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void v() {
        }
    }

    public interface c {
        void a(@androidx.annotation.o0 List<u0> list);

        void b();
    }

    void a(boolean z10);

    @androidx.annotation.o0
    z2 b();

    void c(@androidx.annotation.o0 z2.b bVar);

    @androidx.annotation.o0
    default CameraControlInternal f() {
        return this;
    }

    default void g() {
    }

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<List<Void>> h(@androidx.annotation.o0 List<u0> list, int i10, int i11);

    default void j() {
    }

    void k(@androidx.annotation.o0 w0 w0Var);

    boolean l();

    int n();

    @androidx.annotation.o0
    Rect p();

    void q(int i10);

    @androidx.annotation.o0
    w0 r();

    @androidx.annotation.m1
    default boolean s() {
        return false;
    }

    @androidx.annotation.o0
    default com.google.common.util.concurrent.t1<androidx.camera.core.imagecapture.k> t(int i10, int i11) {
        return androidx.camera.core.impl.utils.futures.n.p(new a());
    }

    default void u(@androidx.annotation.q0 u1.o oVar) {
    }

    void v();

    public static final class CameraControlException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.o0
        private t f4418a;

        public CameraControlException(@androidx.annotation.o0 t tVar) {
            this.f4418a = tVar;
        }

        @androidx.annotation.o0
        public t a() {
            return this.f4418a;
        }

        public CameraControlException(@androidx.annotation.o0 t tVar, @androidx.annotation.o0 Throwable th) {
            super(th);
            this.f4418a = tVar;
        }
    }
}