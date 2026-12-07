package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.core.util.t;
import java.util.Objects;

/* JADX INFO: compiled from: OutputConfigurationCompatApi28Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(28)
class n extends m {

    /* JADX INFO: compiled from: OutputConfigurationCompatApi28Impl.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        final OutputConfiguration f3321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f3322b = 1;

        a(@o0 OutputConfiguration outputConfiguration) {
            this.f3321a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f3321a, aVar.f3321a) && this.f3322b == aVar.f3322b;
        }

        public int hashCode() {
            int iHashCode = this.f3321a.hashCode() ^ 31;
            return Long.hashCode(this.f3322b) ^ ((iHashCode << 5) - iHashCode);
        }
    }

    n(@o0 Surface surface) {
        super(new a(new OutputConfiguration(surface)));
    }

    @x0(28)
    static n u(@o0 OutputConfiguration outputConfiguration) {
        return new n(new a(outputConfiguration));
    }

    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void d(@o0 Surface surface) {
        ((OutputConfiguration) p()).removeSurface(surface);
    }

    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    @q0
    public String h() {
        return null;
    }

    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public long j() {
        return ((a) this.f3324a).f3322b;
    }

    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void l(long j10) {
        ((a) this.f3324a).f3322b = j10;
    }

    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void m(@q0 String str) {
        ((OutputConfiguration) p()).setPhysicalCameraId(str);
    }

    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public int n() {
        return ((OutputConfiguration) p()).getMaxSharedSurfaceCount();
    }

    @Override // androidx.camera.camera2.internal.compat.params.m, androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    @o0
    public Object p() {
        t.a(this.f3324a instanceof a);
        return ((a) this.f3324a).f3321a;
    }

    n(int i10, @o0 Surface surface) {
        super(new a(new OutputConfiguration(i10, surface)));
    }

    n(@o0 Object obj) {
        super(obj);
    }
}