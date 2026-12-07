package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.core.impl.t;

/* JADX INFO: compiled from: CaptureCallbackAdapter.java */
/* JADX INFO: loaded from: classes.dex */
final class f3 extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.impl.r f3516a;

    f3(androidx.camera.core.impl.r rVar) {
        if (rVar == null) {
            throw new NullPointerException("cameraCaptureCallback is null");
        }
        this.f3516a = rVar;
    }

    private int a(CaptureRequest captureRequest) {
        Integer num;
        if ((captureRequest.getTag() instanceof androidx.camera.core.impl.j3) && (num = (Integer) ((androidx.camera.core.impl.j3) captureRequest.getTag()).d("CAPTURE_CONFIG_ID_KEY")) != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 TotalCaptureResult totalCaptureResult) {
        androidx.camera.core.impl.j3 j3VarB;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        Object tag = captureRequest.getTag();
        if (tag != null) {
            androidx.core.util.t.b(tag instanceof androidx.camera.core.impl.j3, "The tagBundle object from the CaptureResult is not a TagBundle object.");
            j3VarB = (androidx.camera.core.impl.j3) tag;
        } else {
            j3VarB = androidx.camera.core.impl.j3.b();
        }
        this.f3516a.b(a(captureRequest), new j(j3VarB, totalCaptureResult));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        this.f3516a.c(a(captureRequest), new androidx.camera.core.impl.t(t.a.ERROR));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 CaptureRequest captureRequest, long j10, long j11) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        this.f3516a.e(a(captureRequest));
    }
}