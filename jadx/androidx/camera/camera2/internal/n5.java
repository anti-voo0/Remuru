package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: SynchronizedCaptureSession.java */
/* JADX INFO: loaded from: classes.dex */
public interface n5 {

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public interface a {
        @androidx.annotation.o0
        Executor b();

        @androidx.annotation.o0
        com.google.common.util.concurrent.t1<Void> m(@androidx.annotation.o0 CameraDevice cameraDevice, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.params.q qVar, @androidx.annotation.o0 List<DeferrableSurface> list);

        boolean stop();

        @androidx.annotation.o0
        androidx.camera.camera2.internal.compat.params.q u(int i10, @androidx.annotation.o0 List<androidx.camera.camera2.internal.compat.params.k> list, @androidx.annotation.o0 c cVar);

        @androidx.annotation.o0
        com.google.common.util.concurrent.t1<List<Surface>> v(@androidx.annotation.o0 List<DeferrableSurface> list, long j10);
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f3715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScheduledExecutorService f3716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f3717c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final t3 f3718d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final androidx.camera.core.impl.t2 f3719e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final androidx.camera.core.impl.t2 f3720f;

        b(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService, @androidx.annotation.o0 Handler handler, @androidx.annotation.o0 t3 t3Var, @androidx.annotation.o0 androidx.camera.core.impl.t2 t2Var, @androidx.annotation.o0 androidx.camera.core.impl.t2 t2Var2) {
            this.f3715a = executor;
            this.f3716b = scheduledExecutorService;
            this.f3717c = handler;
            this.f3718d = t3Var;
            this.f3719e = t2Var;
            this.f3720f = t2Var2;
        }

        @androidx.annotation.o0
        a a() {
            return new x5(this.f3719e, this.f3720f, this.f3718d, this.f3715a, this.f3716b, this.f3717c);
        }
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSession.java */
    public static abstract class c {
        void A(@androidx.annotation.o0 n5 n5Var) {
        }

        void B(@androidx.annotation.o0 n5 n5Var) {
        }

        @androidx.annotation.x0(api = 23)
        void C(@androidx.annotation.o0 n5 n5Var, @androidx.annotation.o0 Surface surface) {
        }

        void a(@androidx.annotation.o0 n5 n5Var) {
        }

        @androidx.annotation.x0(api = 26)
        void w(@androidx.annotation.o0 n5 n5Var) {
        }

        public void x(@androidx.annotation.o0 n5 n5Var) {
        }

        public void y(@androidx.annotation.o0 n5 n5Var) {
        }

        void z(@androidx.annotation.o0 n5 n5Var) {
        }
    }

    @androidx.annotation.q0
    Surface c();

    void close();

    void d() throws CameraAccessException;

    void e() throws CameraAccessException;

    @androidx.annotation.o0
    c f();

    int g(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int h(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int i(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int j(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    void k(int i10);

    @androidx.annotation.o0
    CameraDevice l();

    int n(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int o(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    @androidx.annotation.o0
    androidx.camera.camera2.internal.compat.c p();

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<Void> q();

    void r();

    int s(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int t(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;
}