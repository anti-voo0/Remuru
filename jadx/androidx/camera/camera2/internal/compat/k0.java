package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import androidx.annotation.b1;
import androidx.annotation.m1;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.compat.k0;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f3270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("mCameraCharacteristicsMap")
    private final Map<String, w> f3271b = new ArrayMap(4);

    /* JADX INFO: compiled from: CameraManagerCompat.java */
    static final class a extends CameraManager.AvailabilityCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f3272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final CameraManager.AvailabilityCallback f3273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f3274c = new Object();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.b0("mLock")
        private boolean f3275d = false;

        a(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraManager.AvailabilityCallback availabilityCallback) {
            this.f3272a = executor;
            this.f3273b = availabilityCallback;
        }

        public static void b(a aVar) {
            aVar.f3273b.onCameraAccessPrioritiesChanged();
        }

        void d() {
            synchronized (this.f3274c) {
                this.f3275d = true;
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        @x0(29)
        public void onCameraAccessPrioritiesChanged() {
            synchronized (this.f3274c) {
                try {
                    if (!this.f3275d) {
                        this.f3272a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.i0
                            @Override // java.lang.Runnable
                            public final void run() {
                                k0.a.b(this.f3262a);
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(@androidx.annotation.o0 final String str) {
            synchronized (this.f3274c) {
                try {
                    if (!this.f3275d) {
                        this.f3272a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.h0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f3255a.f3273b.onCameraAvailable(str);
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(@androidx.annotation.o0 final String str) {
            synchronized (this.f3274c) {
                try {
                    if (!this.f3275d) {
                        this.f3272a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.j0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f3266a.f3273b.onCameraUnavailable(str);
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: CameraManagerCompat.java */
    public interface b {
        @androidx.annotation.o0
        static b d(@androidx.annotation.o0 Context context, @androidx.annotation.o0 Handler handler) {
            int i10 = Build.VERSION.SDK_INT;
            return i10 >= 30 ? new n0(context, null) : i10 >= 29 ? new m0(context, null) : i10 >= 28 ? l0.j(context) : o0.i(context, handler);
        }

        @androidx.annotation.o0
        CameraManager a();

        void b(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraManager.AvailabilityCallback availabilityCallback);

        @b1("android.permission.CAMERA")
        void c(@androidx.annotation.o0 String str, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat;

        @androidx.annotation.o0
        CameraCharacteristics e(@androidx.annotation.o0 String str) throws CameraAccessExceptionCompat;

        @androidx.annotation.o0
        Set<Set<String>> f() throws CameraAccessExceptionCompat;

        @androidx.annotation.o0
        String[] g() throws CameraAccessExceptionCompat;

        void h(@androidx.annotation.o0 CameraManager.AvailabilityCallback availabilityCallback);
    }

    private k0(b bVar) {
        this.f3270a = bVar;
    }

    @androidx.annotation.o0
    public static k0 a(@androidx.annotation.o0 Context context) {
        return b(context, androidx.camera.core.impl.utils.q.a());
    }

    @androidx.annotation.o0
    public static k0 b(@androidx.annotation.o0 Context context, @androidx.annotation.o0 Handler handler) {
        return new k0(b.d(context, handler));
    }

    @androidx.annotation.o0
    @m1
    public static k0 c(@androidx.annotation.o0 b bVar) {
        return new k0(bVar);
    }

    @androidx.annotation.o0
    public w d(@androidx.annotation.o0 String str) throws CameraAccessExceptionCompat {
        w wVarG;
        synchronized (this.f3271b) {
            wVarG = this.f3271b.get(str);
            if (wVarG == null) {
                try {
                    wVarG = w.g(this.f3270a.e(str), str);
                    this.f3271b.put(str, wVarG);
                } catch (AssertionError e10) {
                    throw new CameraAccessExceptionCompat(CameraAccessExceptionCompat.f3218k, e10.getMessage(), e10);
                }
            }
        }
        return wVarG;
    }

    @androidx.annotation.o0
    public String[] e() throws CameraAccessExceptionCompat {
        return this.f3270a.g();
    }

    @androidx.annotation.o0
    public Set<Set<String>> f() throws CameraAccessExceptionCompat {
        return this.f3270a.f();
    }

    @b1("android.permission.CAMERA")
    public void g(@androidx.annotation.o0 String str, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        this.f3270a.c(str, executor, stateCallback);
    }

    public void h(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraManager.AvailabilityCallback availabilityCallback) {
        this.f3270a.b(executor, availabilityCallback);
    }

    public void i(@androidx.annotation.o0 CameraManager.AvailabilityCallback availabilityCallback) {
        this.f3270a.h(availabilityCallback);
    }

    @androidx.annotation.o0
    public CameraManager j() {
        return this.f3270a.a();
    }
}