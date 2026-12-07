package androidx.camera.core.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.camera.core.x;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.s0(markerClass = {androidx.camera.core.q0.class})
public final class CameraValidator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4420a = "CameraValidator";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final androidx.camera.core.x f4421b;

    public static class CameraIdListIncorrectException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4422a;

        public CameraIdListIncorrectException(@androidx.annotation.q0 String str, int i10, @androidx.annotation.q0 Throwable th) {
            super(str, th);
            this.f4422a = i10;
        }

        public int a() {
            return this.f4422a;
        }
    }

    @androidx.annotation.x0(34)
    private static class a {
        private a() {
        }

        static int a(@androidx.annotation.o0 Context context) {
            return context.getDeviceId();
        }
    }

    static {
        x.a aVar = new x.a();
        aVar.d(2);
        f4421b = aVar.b();
    }

    private CameraValidator() {
    }

    public static void a(@androidx.annotation.o0 Context context, @androidx.annotation.o0 o0 o0Var, @androidx.annotation.q0 androidx.camera.core.x xVar) throws CameraIdListIncorrectException {
        Integer numD;
        int i10 = 0;
        IllegalArgumentException illegalArgumentException = null;
        if (Build.VERSION.SDK_INT >= 34 && a.a(context) != 0) {
            LinkedHashSet<i0> linkedHashSetF = o0Var.f();
            if (linkedHashSetF.isEmpty()) {
                throw new CameraIdListIncorrectException("No cameras available", 0, null);
            }
            androidx.camera.core.j2.a("CameraValidator", "Virtual device with ID: " + a.a(context) + " has " + linkedHashSetF.size() + " cameras. Skipping validation.");
            return;
        }
        if (xVar != null) {
            try {
                numD = xVar.d();
                if (numD == null) {
                    androidx.camera.core.j2.q("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e10) {
                androidx.camera.core.j2.d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e10);
                return;
            }
        } else {
            numD = null;
        }
        androidx.camera.core.j2.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + numD);
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (xVar == null || numD.intValue() == 1)) {
                androidx.camera.core.x.f5746h.f(o0Var.f());
                i10 = 1;
            }
        } catch (IllegalArgumentException e11) {
            illegalArgumentException = e11;
            androidx.camera.core.j2.r("CameraValidator", "Camera LENS_FACING_BACK verification failed", illegalArgumentException);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (xVar == null || numD.intValue() == 0)) {
                androidx.camera.core.x.f5745g.f(o0Var.f());
                i10++;
            }
        } catch (IllegalArgumentException e12) {
            illegalArgumentException = e12;
            androidx.camera.core.j2.r("CameraValidator", "Camera LENS_FACING_FRONT verification failed", illegalArgumentException);
        }
        try {
            f4421b.f(o0Var.f());
            androidx.camera.core.j2.a("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i10++;
        } catch (IllegalArgumentException unused) {
        }
        if (illegalArgumentException == null) {
            return;
        }
        androidx.camera.core.j2.c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + o0Var.f());
        throw new CameraIdListIncorrectException("Expected camera missing from device.", i10, illegalArgumentException);
    }
}