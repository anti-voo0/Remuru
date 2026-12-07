package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: compiled from: CaptureCallbackContainer.java */
/* JADX INFO: loaded from: classes.dex */
final class g3 extends androidx.camera.core.impl.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f3529a;

    private g3(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback == null) {
            throw new NullPointerException("captureCallback is null");
        }
        this.f3529a = captureCallback;
    }

    static g3 f(CameraCaptureSession.CaptureCallback captureCallback) {
        return new g3(captureCallback);
    }

    @androidx.annotation.o0
    CameraCaptureSession.CaptureCallback g() {
        return this.f3529a;
    }
}