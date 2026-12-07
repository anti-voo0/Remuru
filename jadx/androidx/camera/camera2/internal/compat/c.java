package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.compat.c;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraCaptureSessionCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3226a;

    /* JADX INFO: compiled from: CameraCaptureSessionCompat.java */
    interface a {
        @androidx.annotation.o0
        CameraCaptureSession a();

        int g(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

        int h(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

        int i(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

        int j(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;
    }

    /* JADX INFO: compiled from: CameraCaptureSessionCompat.java */
    static final class b extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CameraCaptureSession.CaptureCallback f3227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f3228b;

        b(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) {
            this.f3228b = executor;
            this.f3227a = captureCallback;
        }

        public static void e(b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j10) {
            bVar.f3227a.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j10);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        @x0(24)
        public void onCaptureBufferLost(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 final CaptureRequest captureRequest, @androidx.annotation.o0 final Surface surface, final long j10) {
            this.f3228b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.i
                @Override // java.lang.Runnable
                public final void run() {
                    c.b.e(this.f3257a, cameraCaptureSession, captureRequest, surface, j10);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 final CaptureRequest captureRequest, @androidx.annotation.o0 final TotalCaptureResult totalCaptureResult) {
            this.f3228b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3236a.f3227a.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 final CaptureRequest captureRequest, @androidx.annotation.o0 final CaptureFailure captureFailure) {
            this.f3228b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3251a.f3227a.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 final CaptureRequest captureRequest, @androidx.annotation.o0 final CaptureResult captureResult) {
            this.f3228b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3240a.f3227a.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession, final int i10) {
            this.f3228b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3263a.f3227a.onCaptureSequenceAborted(cameraCaptureSession, i10);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession, final int i10, final long j10) {
            this.f3228b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3244a.f3227a.onCaptureSequenceCompleted(cameraCaptureSession, i10, j10);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 final CaptureRequest captureRequest, final long j10, final long j11) {
            this.f3228b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3231a.f3227a.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.internal.compat.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraCaptureSessionCompat.java */
    static final class C0015c extends CameraCaptureSession.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CameraCaptureSession.StateCallback f3229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f3230b;

        C0015c(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.StateCallback stateCallback) {
            this.f3230b = executor;
            this.f3229a = stateCallback;
        }

        public static void a(C0015c c0015c, CameraCaptureSession cameraCaptureSession) {
            c0015c.f3229a.onCaptureQueueEmpty(cameraCaptureSession);
        }

        public static void d(C0015c c0015c, CameraCaptureSession cameraCaptureSession, Surface surface) {
            c0015c.f3229a.onSurfacePrepared(cameraCaptureSession, surface);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession) {
            this.f3230b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3268a.f3229a.onActive(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        @x0(26)
        public void onCaptureQueueEmpty(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession) {
            this.f3230b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.n
                @Override // java.lang.Runnable
                public final void run() {
                    c.C0015c.a(this.f3281a, cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession) {
            this.f3230b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3276a.f3229a.onClosed(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession) {
            this.f3230b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3348a.f3229a.onConfigureFailed(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession) {
            this.f3230b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3283a.f3229a.onConfigured(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession) {
            this.f3230b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3289a.f3229a.onReady(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        @x0(23)
        public void onSurfacePrepared(@androidx.annotation.o0 final CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 final Surface surface) {
            this.f3230b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.m
                @Override // java.lang.Runnable
                public final void run() {
                    c.C0015c.d(this.f3278a, cameraCaptureSession, surface);
                }
            });
        }
    }

    private c(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3226a = new r(cameraCaptureSession, null);
        } else {
            this.f3226a = s.b(cameraCaptureSession, handler);
        }
    }

    @androidx.annotation.o0
    public static c f(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession) {
        return new c(cameraCaptureSession, androidx.camera.core.impl.utils.q.a());
    }

    @androidx.annotation.o0
    public static c g(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 Handler handler) {
        return new c(cameraCaptureSession, handler);
    }

    public int a(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f3226a.g(list, executor, captureCallback);
    }

    public int b(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f3226a.j(captureRequest, executor, captureCallback);
    }

    public int c(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f3226a.h(list, executor, captureCallback);
    }

    public int d(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f3226a.i(captureRequest, executor, captureCallback);
    }

    @androidx.annotation.o0
    public CameraCaptureSession e() {
        return this.f3226a.a();
    }
}