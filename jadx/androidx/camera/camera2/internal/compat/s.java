package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.c;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraCaptureSessionCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class s implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraCaptureSession f3393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f3394b;

    /* JADX INFO: compiled from: CameraCaptureSessionCompatBaseImpl.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Handler f3395a;

        a(@androidx.annotation.o0 Handler handler) {
            this.f3395a = handler;
        }
    }

    s(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.q0 Object obj) {
        cameraCaptureSession.getClass();
        this.f3393a = cameraCaptureSession;
        this.f3394b = obj;
    }

    static c.a b(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 Handler handler) {
        return new s(cameraCaptureSession, new a(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.c.a
    @androidx.annotation.o0
    public CameraCaptureSession a() {
        return this.f3393a;
    }

    @Override // androidx.camera.camera2.internal.compat.c.a
    public int g(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f3393a.captureBurst(list, new c.b(executor, captureCallback), ((a) this.f3394b).f3395a);
    }

    @Override // androidx.camera.camera2.internal.compat.c.a
    public int h(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f3393a.setRepeatingBurst(list, new c.b(executor, captureCallback), ((a) this.f3394b).f3395a);
    }

    @Override // androidx.camera.camera2.internal.compat.c.a
    public int i(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f3393a.setRepeatingRequest(captureRequest, new c.b(executor, captureCallback), ((a) this.f3394b).f3395a);
    }

    @Override // androidx.camera.camera2.internal.compat.c.a
    public int j(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f3393a.capture(captureRequest, new c.b(executor, captureCallback), ((a) this.f3394b).f3395a);
    }
}