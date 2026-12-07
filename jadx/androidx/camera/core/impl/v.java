package androidx.camera.core.impl;

import android.hardware.camera2.CaptureResult;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.utils.l;

/* JADX INFO: compiled from: CameraCaptureResult.java */
/* JADX INFO: loaded from: classes.dex */
public interface v {

    /* JADX INFO: compiled from: CameraCaptureResult.java */
    public static final class a implements v {
        @androidx.annotation.o0
        public static v l() {
            return new a();
        }

        @Override // androidx.camera.core.impl.v
        @androidx.annotation.o0
        public j3 a() {
            return j3.b();
        }

        @Override // androidx.camera.core.impl.v
        @androidx.annotation.o0
        public u.d c() {
            return u.d.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.v
        public long d() {
            return -1L;
        }

        @Override // androidx.camera.core.impl.v
        @androidx.annotation.o0
        public u.f e() {
            return u.f.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.v
        @androidx.annotation.o0
        public u.c f() {
            return u.c.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.v
        @androidx.annotation.o0
        public u.b g() {
            return u.b.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.v
        @androidx.annotation.o0
        public u.g h() {
            return u.g.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.v
        @androidx.annotation.o0
        public u.e i() {
            return u.e.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.v
        @androidx.annotation.q0
        public CaptureResult j() {
            return null;
        }

        @Override // androidx.camera.core.impl.v
        @androidx.annotation.o0
        public u.a k() {
            return u.a.UNKNOWN;
        }
    }

    @androidx.annotation.o0
    j3 a();

    default void b(@androidx.annotation.o0 l.b bVar) {
        bVar.h(h());
    }

    @androidx.annotation.o0
    u.d c();

    long d();

    @androidx.annotation.o0
    u.f e();

    @androidx.annotation.o0
    u.c f();

    @androidx.annotation.o0
    u.b g();

    @androidx.annotation.o0
    u.g h();

    @androidx.annotation.o0
    u.e i();

    @androidx.annotation.q0
    default CaptureResult j() {
        return null;
    }

    @androidx.annotation.o0
    u.a k();
}