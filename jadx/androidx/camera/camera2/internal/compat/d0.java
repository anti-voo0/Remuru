package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.compat.c;
import androidx.camera.camera2.internal.compat.g0;
import java.util.List;

/* JADX INFO: compiled from: CameraDeviceCompatApi24Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(24)
class d0 extends c0 {
    d0(@androidx.annotation.o0 CameraDevice cameraDevice, @androidx.annotation.q0 Object obj) {
        super(cameraDevice, obj);
    }

    static d0 i(@androidx.annotation.o0 CameraDevice cameraDevice, @androidx.annotation.o0 Handler handler) {
        return new d0(cameraDevice, new g0.a(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.c0, androidx.camera.camera2.internal.compat.g0, androidx.camera.camera2.internal.compat.x.a
    public void b(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.params.q qVar) throws CameraAccessExceptionCompat {
        g0.d(this.f3248a, qVar);
        c.C0015c c0015c = new c.C0015c(qVar.a(), qVar.f());
        List<androidx.camera.camera2.internal.compat.params.k> listC = qVar.c();
        g0.a aVar = (g0.a) this.f3249b;
        aVar.getClass();
        Handler handler = aVar.f3250a;
        androidx.camera.camera2.internal.compat.params.j jVarB = qVar.b();
        try {
            if (jVarB != null) {
                InputConfiguration inputConfiguration = (InputConfiguration) jVarB.e();
                inputConfiguration.getClass();
                this.f3248a.createReprocessableCaptureSessionByConfigurations(inputConfiguration, androidx.camera.camera2.internal.compat.params.q.i(listC), c0015c, handler);
            } else if (qVar.e() == 1) {
                this.f3248a.createConstrainedHighSpeedCaptureSession(g0.g(listC), c0015c, handler);
            } else {
                this.f3248a.createCaptureSessionByOutputConfigurations(androidx.camera.camera2.internal.compat.params.q.i(listC), c0015c, handler);
            }
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.f(e10);
        }
    }
}