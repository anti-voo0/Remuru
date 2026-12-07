package androidx.camera.core.impl;

import androidx.camera.core.CameraControl;
import androidx.camera.core.t3;
import java.util.Collection;

/* JADX INFO: compiled from: CameraInternal.java */
/* JADX INFO: loaded from: classes.dex */
public interface i0 extends androidx.camera.core.p, t3.b {

    /* JADX INFO: compiled from: CameraInternal.java */
    public enum a {
        RELEASED(false),
        RELEASING(true),
        CLOSED(false),
        PENDING_OPEN(false),
        CLOSING(true),
        OPENING(true),
        OPEN(true),
        CONFIGURED(true);

        private final boolean mHoldsCameraSlot;

        a(boolean z10) {
            this.mHoldsCameraSlot = z10;
        }

        boolean b() {
            return this.mHoldsCameraSlot;
        }
    }

    @Override // androidx.camera.core.p
    @androidx.annotation.o0
    default CameraControl a() {
        return m();
    }

    @Override // androidx.camera.core.p
    @androidx.annotation.o0
    default androidx.camera.core.v b() {
        return f();
    }

    @androidx.annotation.o0
    k2<a> c();

    void close();

    @Override // androidx.camera.core.p
    @androidx.annotation.o0
    default x d() {
        return a0.a();
    }

    @androidx.annotation.o0
    h0 f();

    default boolean h() {
        return b().l() == 0;
    }

    default void i(@androidx.annotation.q0 x xVar) {
    }

    default void j(boolean z10) {
    }

    @androidx.annotation.o0
    CameraControlInternal m();

    default void n(boolean z10) {
    }

    void o(@androidx.annotation.o0 Collection<androidx.camera.core.t3> collection);

    void open();

    void p(@androidx.annotation.o0 Collection<androidx.camera.core.t3> collection);

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<Void> release();

    default boolean s() {
        return true;
    }
}