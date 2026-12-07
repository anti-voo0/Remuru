package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import androidx.annotation.c1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraDeviceCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public static final int f3447b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public static final int f3448c = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3449a;

    /* JADX INFO: compiled from: CameraDeviceCompat.java */
    interface a {
        @androidx.annotation.o0
        CameraDevice a();

        void b(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.params.q qVar) throws CameraAccessExceptionCompat;
    }

    /* JADX INFO: compiled from: CameraDeviceCompat.java */
    static final class b extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CameraDevice.StateCallback f3450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f3451b;

        b(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraDevice.StateCallback stateCallback) {
            this.f3451b = executor;
            this.f3450a = stateCallback;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(@androidx.annotation.o0 final CameraDevice cameraDevice) {
            this.f3451b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3452a.f3450a.onClosed(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(@androidx.annotation.o0 final CameraDevice cameraDevice) {
            this.f3451b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.a0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3222a.f3450a.onDisconnected(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(@androidx.annotation.o0 final CameraDevice cameraDevice, final int i10) {
            this.f3451b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.z
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3454a.f3450a.onError(cameraDevice, i10);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(@androidx.annotation.o0 final CameraDevice cameraDevice) {
            this.f3451b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.b0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3224a.f3450a.onOpened(cameraDevice);
                }
            });
        }
    }

    private x(@androidx.annotation.o0 CameraDevice cameraDevice, @androidx.annotation.o0 Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3449a = new e0(cameraDevice);
        } else {
            this.f3449a = d0.i(cameraDevice, handler);
        }
    }

    @androidx.annotation.o0
    public static x c(@androidx.annotation.o0 CameraDevice cameraDevice) {
        return new x(cameraDevice, androidx.camera.core.impl.utils.q.a());
    }

    @androidx.annotation.o0
    public static x d(@androidx.annotation.o0 CameraDevice cameraDevice, @androidx.annotation.o0 Handler handler) {
        return new x(cameraDevice, handler);
    }

    public void a(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.params.q qVar) throws CameraAccessExceptionCompat {
        this.f3449a.b(qVar);
    }

    @androidx.annotation.o0
    public CameraDevice b() {
        return this.f3449a.a();
    }
}