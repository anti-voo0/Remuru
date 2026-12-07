package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import androidx.annotation.m1;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CameraCharacteristicsCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final a f3399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private final String f3400c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.b0("this")
    @androidx.annotation.o0
    private final Map<CameraCharacteristics.Key<?>, Object> f3398a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private p0 f3401d = null;

    /* JADX INFO: compiled from: CameraCharacteristicsCompat.java */
    public interface a {
        @androidx.annotation.o0
        CameraCharacteristics a();

        @androidx.annotation.q0
        <T> T b(@androidx.annotation.o0 CameraCharacteristics.Key<T> key);

        @androidx.annotation.o0
        Set<String> c();
    }

    private w(@androidx.annotation.o0 CameraCharacteristics cameraCharacteristics, @androidx.annotation.o0 String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3399b = new t(cameraCharacteristics);
        } else {
            this.f3399b = new u(cameraCharacteristics);
        }
        this.f3400c = str;
    }

    private boolean d(@androidx.annotation.o0 CameraCharacteristics.Key<?> key) {
        return key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }

    @androidx.annotation.o0
    @m1
    public static w g(@androidx.annotation.o0 CameraCharacteristics cameraCharacteristics, @androidx.annotation.o0 String str) {
        return new w(cameraCharacteristics, str);
    }

    @androidx.annotation.q0
    public <T> T a(@androidx.annotation.o0 CameraCharacteristics.Key<T> key) {
        if (key.equals(CameraCharacteristics.SENSOR_ORIENTATION)) {
            return (T) this.f3399b.b(key);
        }
        synchronized (this) {
            try {
                T t10 = (T) this.f3398a.get(key);
                if (t10 != null) {
                    return t10;
                }
                T t11 = (T) this.f3399b.b(key);
                if (t11 != null) {
                    this.f3398a.put((CameraCharacteristics.Key<?>) key, t11);
                }
                return t11;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.o0
    public Set<String> b() {
        return this.f3399b.c();
    }

    @androidx.annotation.o0
    public p0 c() {
        if (this.f3401d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
                this.f3401d = p0.f(streamConfigurationMap, new androidx.camera.camera2.internal.compat.workaround.m(this.f3400c));
            } catch (AssertionError | NullPointerException e10) {
                throw new IllegalArgumentException(e10.getMessage());
            }
        }
        return this.f3401d;
    }

    public boolean e() {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 34 && (iArr = (int[]) this.f3399b.b(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES)) != null) {
            for (int i10 : iArr) {
                if (i10 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @androidx.annotation.o0
    public CameraCharacteristics f() {
        return this.f3399b.a();
    }
}