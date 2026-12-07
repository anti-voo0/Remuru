package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import androidx.annotation.b1;
import androidx.annotation.x0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraManagerCompatApi29Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(29)
class m0 extends l0 {
    m0(@androidx.annotation.o0 Context context) {
        super(context, null);
    }

    @Override // androidx.camera.camera2.internal.compat.l0, androidx.camera.camera2.internal.compat.o0, androidx.camera.camera2.internal.compat.k0.b
    @b1("android.permission.CAMERA")
    public void c(@androidx.annotation.o0 String str, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        try {
            this.f3285a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.f(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.l0, androidx.camera.camera2.internal.compat.o0, androidx.camera.camera2.internal.compat.k0.b
    @androidx.annotation.o0
    public CameraCharacteristics e(@androidx.annotation.o0 String str) throws CameraAccessExceptionCompat {
        try {
            return this.f3285a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.f(e10);
        }
    }
}