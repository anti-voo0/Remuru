package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.x0;

/* JADX INFO: compiled from: ApiCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: androidx.camera.camera2.internal.compat.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApiCompat.java */
    public static class C0014a {
        private C0014a() {
        }

        public static void a(@androidx.annotation.o0 CameraDevice cameraDevice) {
            cameraDevice.close();
        }
    }

    /* JADX INFO: compiled from: ApiCompat.java */
    @x0(23)
    public static class b {
        private b() {
        }

        public static void a(@androidx.annotation.o0 CameraCaptureSession.StateCallback stateCallback, @androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 Surface surface) {
            stateCallback.onSurfacePrepared(cameraCaptureSession, surface);
        }
    }

    /* JADX INFO: compiled from: ApiCompat.java */
    @x0(24)
    public static class c {
        private c() {
        }

        public static void a(@androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback, @androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 Surface surface, long j10) {
            captureCallback.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j10);
        }
    }

    /* JADX INFO: compiled from: ApiCompat.java */
    @x0(26)
    public static class d {
        private d() {
        }

        @androidx.annotation.o0
        public static <T> OutputConfiguration a(@androidx.annotation.o0 Size size, @androidx.annotation.o0 Class<T> cls) {
            return new OutputConfiguration(size, cls);
        }

        public static void b(@androidx.annotation.o0 CameraCaptureSession.StateCallback stateCallback, @androidx.annotation.o0 CameraCaptureSession cameraCaptureSession) {
            stateCallback.onCaptureQueueEmpty(cameraCaptureSession);
        }
    }

    /* JADX INFO: compiled from: ApiCompat.java */
    @x0(29)
    public static class e {
        private e() {
        }

        public static void a(@androidx.annotation.o0 CameraManager.AvailabilityCallback availabilityCallback) {
            availabilityCallback.onCameraAccessPrioritiesChanged();
        }
    }

    private a() {
    }
}