package androidx.camera.camera2.interop;

import android.annotation.SuppressLint;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.x0;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.w0;
import androidx.camera.core.w0;

/* JADX INFO: compiled from: Camera2Interop.java */
/* JADX INFO: loaded from: classes.dex */
@n
public final class k {

    /* JADX INFO: compiled from: Camera2Interop.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        w0<T> f4097a;

        public a(@o0 w0<T> w0Var) {
            this.f4097a = w0Var;
        }

        @o0
        public <ValueT> a<T> a(@o0 CaptureRequest.Key<ValueT> key, @o0 ValueT valuet) {
            w0.a<ValueT> aVarR0 = androidx.camera.camera2.impl.a.r0(key);
            ((h2) this.f4097a.j()).o(aVarR0, w0.c.ALWAYS_OVERRIDE, valuet);
            return this;
        }

        @c1({c1.a.LIBRARY})
        @o0
        public a<T> b(int i10) {
            ((h2) this.f4097a.j()).U(androidx.camera.camera2.impl.a.O, Integer.valueOf(i10));
            return this;
        }

        @o0
        @SuppressLint({"ExecutorRegistration"})
        public a<T> c(@o0 CameraDevice.StateCallback stateCallback) {
            ((h2) this.f4097a.j()).U(androidx.camera.camera2.impl.a.Q, stateCallback);
            return this;
        }

        @o0
        @x0(28)
        public a<T> d(@o0 String str) {
            ((h2) this.f4097a.j()).U(androidx.camera.camera2.impl.a.U, str);
            return this;
        }

        @o0
        @SuppressLint({"ExecutorRegistration"})
        public a<T> e(@o0 CameraCaptureSession.CaptureCallback captureCallback) {
            ((h2) this.f4097a.j()).U(androidx.camera.camera2.impl.a.S, captureCallback);
            return this;
        }

        @o0
        @SuppressLint({"ExecutorRegistration"})
        public a<T> f(@o0 CameraCaptureSession.StateCallback stateCallback) {
            ((h2) this.f4097a.j()).U(androidx.camera.camera2.impl.a.R, stateCallback);
            return this;
        }

        @o0
        @x0(33)
        public a<T> g(long j10) {
            ((h2) this.f4097a.j()).U(androidx.camera.camera2.impl.a.P, Long.valueOf(j10));
            return this;
        }
    }

    private k() {
    }
}