package androidx.camera.camera2.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.s0;
import androidx.camera.camera2.interop.m;
import androidx.camera.camera2.interop.n;
import androidx.camera.core.impl.g2;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.m2;
import androidx.camera.core.impl.w0;

/* JADX INFO: compiled from: Camera2ImplConfig.java */
/* JADX INFO: loaded from: classes.dex */
@s0(markerClass = {n.class})
public final class a extends m {

    @c1({c1.a.LIBRARY})
    public static final String N = "camera2.captureRequest.option.";

    @c1({c1.a.LIBRARY})
    public static final w0.a<Integer> O = w0.a.a("camera2.captureRequest.templateType", Integer.TYPE);

    @c1({c1.a.LIBRARY})
    public static final w0.a<Long> P = w0.a.a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);

    @c1({c1.a.LIBRARY})
    public static final w0.a<CameraDevice.StateCallback> Q = w0.a.a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);

    @c1({c1.a.LIBRARY})
    public static final w0.a<CameraCaptureSession.StateCallback> R = w0.a.a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);

    @c1({c1.a.LIBRARY})
    public static final w0.a<CameraCaptureSession.CaptureCallback> S = w0.a.a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);

    @c1({c1.a.LIBRARY})
    public static final w0.a<Object> T = w0.a.a("camera2.captureRequest.tag", Object.class);

    @c1({c1.a.LIBRARY})
    public static final w0.a<String> U = w0.a.a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Camera2ImplConfig.java */
    public static final class C0013a implements androidx.camera.core.w0<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h2 f3148a = h2.s0();

        @Override // androidx.camera.core.w0
        @o0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a build() {
            return new a(m2.r0(this.f3148a));
        }

        @o0
        public C0013a c(@o0 w0 w0Var) {
            f(w0Var, w0.c.OPTIONAL);
            return this;
        }

        @o0
        public C0013a f(@o0 w0 w0Var, @o0 w0.c cVar) {
            for (w0.a<?> aVar : w0Var.i()) {
                this.f3148a.o(aVar, cVar, w0Var.c(aVar));
            }
            return this;
        }

        @Override // androidx.camera.core.w0
        @o0
        public g2 j() {
            return this.f3148a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @o0
        public <ValueT> C0013a l(@o0 CaptureRequest.Key<ValueT> key, @o0 ValueT valuet) {
            this.f3148a.U(a.r0(key), valuet);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @o0
        public <ValueT> C0013a m(@o0 CaptureRequest.Key<ValueT> key, @o0 ValueT valuet, @o0 w0.c cVar) {
            this.f3148a.o(a.r0(key), cVar, valuet);
            return this;
        }
    }

    public a(@o0 w0 w0Var) {
        super(w0Var);
    }

    @c1({c1.a.LIBRARY})
    @o0
    public static w0.a<Object> r0(@o0 CaptureRequest.Key<?> key) {
        return w0.a.b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    @c1({c1.a.LIBRARY})
    @o0
    public m s0() {
        return m.a.l(getConfig()).build();
    }

    @q0
    public Object t0(@q0 Object obj) {
        return getConfig().f(T, obj);
    }

    public int u0(int i10) {
        return ((Integer) getConfig().f(O, Integer.valueOf(i10))).intValue();
    }

    @q0
    public CameraDevice.StateCallback v0(@q0 CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) getConfig().f(Q, stateCallback);
    }

    @q0
    public String w0(@q0 String str) {
        return (String) getConfig().f(U, str);
    }

    @q0
    public CameraCaptureSession.CaptureCallback x0(@q0 CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) getConfig().f(S, captureCallback);
    }

    @q0
    public CameraCaptureSession.StateCallback y0(@q0 CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) getConfig().f(R, stateCallback);
    }

    public long z0(long j10) {
        return ((Long) getConfig().f(P, Long.valueOf(j10))).longValue();
    }
}