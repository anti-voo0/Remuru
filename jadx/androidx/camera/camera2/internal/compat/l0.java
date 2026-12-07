package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import androidx.annotation.b1;
import androidx.annotation.x0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraManagerCompatApi28Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(28)
class l0 extends o0 {
    l0(@androidx.annotation.o0 Context context) {
        super(context, null);
    }

    static l0 j(@androidx.annotation.o0 Context context) {
        return new l0(context, null);
    }

    private boolean k(@androidx.annotation.o0 Throwable th) {
        return Build.VERSION.SDK_INT == 28 && l(th);
    }

    private static boolean l(@androidx.annotation.o0 Throwable th) {
        StackTraceElement[] stackTrace;
        if (!th.getClass().equals(RuntimeException.class) || (stackTrace = th.getStackTrace()) == null || stackTrace.length < 0) {
            return false;
        }
        return "_enableShutterSound".equals(stackTrace[0].getMethodName());
    }

    private void m(@androidx.annotation.o0 Throwable th) throws CameraAccessExceptionCompat {
        throw new CameraAccessExceptionCompat(10001, th);
    }

    @Override // androidx.camera.camera2.internal.compat.o0, androidx.camera.camera2.internal.compat.k0.b
    public void b(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraManager.AvailabilityCallback availabilityCallback) {
        this.f3285a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    @Override // androidx.camera.camera2.internal.compat.o0, androidx.camera.camera2.internal.compat.k0.b
    @b1("android.permission.CAMERA")
    public void c(@androidx.annotation.o0 String str, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        try {
            this.f3285a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.f(e10);
        } catch (IllegalArgumentException e11) {
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            if (!k(e13)) {
                throw e13;
            }
            m(e13);
            throw null;
        }
    }

    @Override // androidx.camera.camera2.internal.compat.o0, androidx.camera.camera2.internal.compat.k0.b
    @androidx.annotation.o0
    public CameraCharacteristics e(@androidx.annotation.o0 String str) throws CameraAccessExceptionCompat {
        try {
            return super.e(str);
        } catch (RuntimeException e10) {
            if (!k(e10)) {
                throw e10;
            }
            m(e10);
            throw null;
        }
    }

    @Override // androidx.camera.camera2.internal.compat.o0, androidx.camera.camera2.internal.compat.k0.b
    public void h(@androidx.annotation.o0 CameraManager.AvailabilityCallback availabilityCallback) {
        this.f3285a.unregisterAvailabilityCallback(availabilityCallback);
    }
}