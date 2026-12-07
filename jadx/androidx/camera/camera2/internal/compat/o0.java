package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import androidx.annotation.b1;
import androidx.camera.camera2.internal.compat.k0;
import androidx.camera.camera2.internal.compat.x;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraManagerCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class o0 implements k0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraManager f3285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f3286b;

    /* JADX INFO: compiled from: CameraManagerCompatBaseImpl.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.b0("mWrapperMap")
        final Map<CameraManager.AvailabilityCallback, k0.a> f3287a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Handler f3288b;

        a(@androidx.annotation.o0 Handler handler) {
            this.f3288b = handler;
        }
    }

    o0(@androidx.annotation.o0 Context context, @androidx.annotation.q0 Object obj) {
        this.f3285a = (CameraManager) context.getSystemService("camera");
        this.f3286b = obj;
    }

    static o0 i(@androidx.annotation.o0 Context context, @androidx.annotation.o0 Handler handler) {
        return new o0(context, new a(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.k0.b
    @androidx.annotation.o0
    public CameraManager a() {
        return this.f3285a;
    }

    @Override // androidx.camera.camera2.internal.compat.k0.b
    public void b(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraManager.AvailabilityCallback availabilityCallback) {
        k0.a aVar;
        if (executor == null) {
            throw new IllegalArgumentException("executor was null");
        }
        a aVar2 = (a) this.f3286b;
        if (availabilityCallback != null) {
            synchronized (aVar2.f3287a) {
                try {
                    aVar = aVar2.f3287a.get(availabilityCallback);
                    if (aVar == null) {
                        aVar = new k0.a(executor, availabilityCallback);
                        aVar2.f3287a.put(availabilityCallback, aVar);
                    }
                } finally {
                }
            }
        } else {
            aVar = null;
        }
        this.f3285a.registerAvailabilityCallback(aVar, aVar2.f3288b);
    }

    @Override // androidx.camera.camera2.internal.compat.k0.b
    @b1("android.permission.CAMERA")
    public void c(@androidx.annotation.o0 String str, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        executor.getClass();
        stateCallback.getClass();
        try {
            this.f3285a.openCamera(str, new x.b(executor, stateCallback), ((a) this.f3286b).f3288b);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.f(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.k0.b
    @androidx.annotation.o0
    public CameraCharacteristics e(@androidx.annotation.o0 String str) throws CameraAccessExceptionCompat {
        try {
            return this.f3285a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.f(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.k0.b
    @androidx.annotation.o0
    public Set<Set<String>> f() throws CameraAccessExceptionCompat {
        return Collections.EMPTY_SET;
    }

    @Override // androidx.camera.camera2.internal.compat.k0.b
    @androidx.annotation.o0
    public String[] g() throws CameraAccessExceptionCompat {
        try {
            return this.f3285a.getCameraIdList();
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.f(e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.k0.b
    public void h(@androidx.annotation.o0 CameraManager.AvailabilityCallback availabilityCallback) {
        k0.a aVarRemove;
        if (availabilityCallback != null) {
            a aVar = (a) this.f3286b;
            synchronized (aVar.f3287a) {
                aVarRemove = aVar.f3287a.remove(availabilityCallback);
            }
        } else {
            aVarRemove = null;
        }
        if (aVarRemove != null) {
            aVarRemove.d();
        }
        this.f3285a.unregisterAvailabilityCallback(aVarRemove);
    }
}