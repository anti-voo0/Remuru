package androidx.camera.camera2.internal.compat;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.compat.p0;
import androidx.camera.core.j2;

/* JADX INFO: compiled from: StreamConfigurationMapCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class r0 implements p0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3391b = "StreamConfigurationMapCompatBaseImpl";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final StreamConfigurationMap f3392a;

    /* JADX INFO: compiled from: StreamConfigurationMapCompatBaseImpl.java */
    @x0(23)
    static class a {
        private a() {
        }

        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    r0(@androidx.annotation.o0 StreamConfigurationMap streamConfigurationMap) {
        this.f3392a = streamConfigurationMap;
    }

    @Override // androidx.camera.camera2.internal.compat.p0.a
    @androidx.annotation.o0
    public StreamConfigurationMap a() {
        return this.f3392a;
    }

    @Override // androidx.camera.camera2.internal.compat.p0.a
    @androidx.annotation.q0
    public Size[] b(int i10) {
        return i10 == 34 ? this.f3392a.getOutputSizes(SurfaceTexture.class) : this.f3392a.getOutputSizes(i10);
    }

    @Override // androidx.camera.camera2.internal.compat.p0.a
    @androidx.annotation.q0
    public int[] c() {
        try {
            return this.f3392a.getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e10) {
            j2.r("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e10);
            return null;
        }
    }

    @Override // androidx.camera.camera2.internal.compat.p0.a
    @androidx.annotation.q0
    public <T> Size[] d(@androidx.annotation.o0 Class<T> cls) {
        return this.f3392a.getOutputSizes(cls);
    }

    @Override // androidx.camera.camera2.internal.compat.p0.a
    @androidx.annotation.q0
    public Size[] e(int i10) {
        return this.f3392a.getHighResolutionOutputSizes(i10);
    }
}