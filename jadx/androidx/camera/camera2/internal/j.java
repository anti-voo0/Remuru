package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureResult;
import android.os.Build;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.utils.l;
import java.nio.BufferUnderflowException;

/* JADX INFO: compiled from: Camera2CameraCaptureResult.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements androidx.camera.core.impl.v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3581c = "C2CameraCaptureResult";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.impl.j3 f3582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CaptureResult f3583b;

    public j(@androidx.annotation.o0 androidx.camera.core.impl.j3 j3Var, @androidx.annotation.o0 CaptureResult captureResult) {
        this.f3582a = j3Var;
        this.f3583b = captureResult;
    }

    @Override // androidx.camera.core.impl.v
    @androidx.annotation.o0
    public androidx.camera.core.impl.j3 a() {
        return this.f3582a;
    }

    @Override // androidx.camera.core.impl.v
    public void b(@androidx.annotation.o0 l.b bVar) {
        super.b(bVar);
        try {
            Integer num = (Integer) this.f3583b.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                bVar.n(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            androidx.camera.core.j2.q("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l10 = (Long) this.f3583b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l10 != null) {
            bVar.g(l10.longValue());
        }
        Float f10 = (Float) this.f3583b.get(CaptureResult.LENS_APERTURE);
        if (f10 != null) {
            bVar.m(f10.floatValue());
        }
        Integer numValueOf = (Integer) this.f3583b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            if (((Integer) this.f3583b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (r1.intValue() / 100.0f)));
            }
            bVar.l(numValueOf.intValue());
        }
        Float f11 = (Float) this.f3583b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f11 != null) {
            bVar.i(f11.floatValue());
        }
        Integer num2 = (Integer) this.f3583b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num2 != null) {
            l.c cVar = l.c.AUTO;
            if (num2.intValue() == 0) {
                cVar = l.c.MANUAL;
            }
            bVar.o(cVar);
        }
    }

    @Override // androidx.camera.core.impl.v
    @androidx.annotation.o0
    public u.d c() {
        Integer num = (Integer) this.f3583b.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return u.d.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                break;
            case 1:
            case 3:
                break;
            case 2:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            default:
                androidx.camera.core.j2.c("C2CameraCaptureResult", "Undefined af state: " + num);
                break;
        }
        return u.d.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.v
    public long d() {
        Long l10 = (Long) this.f3583b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l10 == null) {
            return -1L;
        }
        return l10.longValue();
    }

    @Override // androidx.camera.core.impl.v
    @androidx.annotation.o0
    public u.f e() {
        Integer num = (Integer) this.f3583b.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return u.f.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return u.f.INACTIVE;
        }
        if (iIntValue == 1) {
            return u.f.METERING;
        }
        if (iIntValue == 2) {
            return u.f.CONVERGED;
        }
        if (iIntValue == 3) {
            return u.f.LOCKED;
        }
        androidx.camera.core.j2.c("C2CameraCaptureResult", "Undefined awb state: " + num);
        return u.f.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.v
    @androidx.annotation.o0
    public u.c f() {
        Integer num = (Integer) this.f3583b.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return u.c.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return u.c.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return u.c.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                androidx.camera.core.j2.c("C2CameraCaptureResult", "Undefined af mode: " + num);
                return u.c.UNKNOWN;
            }
        }
        return u.c.OFF;
    }

    @Override // androidx.camera.core.impl.v
    @androidx.annotation.o0
    public u.b g() {
        Integer num = (Integer) this.f3583b.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return u.b.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return u.b.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return u.b.CONVERGED;
            }
            if (iIntValue == 3) {
                return u.b.LOCKED;
            }
            if (iIntValue == 4) {
                return u.b.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                androidx.camera.core.j2.c("C2CameraCaptureResult", "Undefined ae state: " + num);
                return u.b.UNKNOWN;
            }
        }
        return u.b.SEARCHING;
    }

    @Override // androidx.camera.core.impl.v
    @androidx.annotation.o0
    public u.g h() {
        Integer num = (Integer) this.f3583b.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return u.g.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return u.g.NONE;
        }
        if (iIntValue == 2) {
            return u.g.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return u.g.FIRED;
        }
        androidx.camera.core.j2.c("C2CameraCaptureResult", "Undefined flash state: " + num);
        return u.g.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.v
    @androidx.annotation.o0
    public u.e i() {
        Integer num = (Integer) this.f3583b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return u.e.UNKNOWN;
        }
        switch (num.intValue()) {
        }
        return u.e.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.v
    @androidx.annotation.o0
    public CaptureResult j() {
        return this.f3583b;
    }

    @Override // androidx.camera.core.impl.v
    @androidx.annotation.o0
    public u.a k() {
        Integer num = (Integer) this.f3583b.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return u.a.UNKNOWN;
        }
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? iIntValue != 5 ? u.a.UNKNOWN : Build.VERSION.SDK_INT >= 28 ? u.a.ON_EXTERNAL_FLASH : u.a.UNKNOWN : u.a.ON_AUTO_FLASH_REDEYE : u.a.ON_ALWAYS_FLASH : u.a.ON_AUTO_FLASH : u.a.ON : u.a.OFF;
    }

    public j(@androidx.annotation.o0 CaptureResult captureResult) {
        this(androidx.camera.core.impl.j3.b(), captureResult);
    }
}