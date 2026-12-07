package androidx.camera.camera2.internal.compat.params;

import android.annotation.SuppressLint;
import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.camera.core.j2;
import androidx.core.util.t;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: OutputConfigurationCompatApi26Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(26)
class m extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3316c = "MAX_SURFACES_COUNT";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3317d = "mSurfaces";

    /* JADX INFO: compiled from: OutputConfigurationCompatApi26Impl.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        final OutputConfiguration f3318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        String f3319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f3320c = 1;

        a(@o0 OutputConfiguration outputConfiguration) {
            this.f3318a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f3318a, aVar.f3318a) && this.f3320c == aVar.f3320c && Objects.equals(this.f3319b, aVar.f3319b);
        }

        public int hashCode() {
            int iHashCode = this.f3318a.hashCode() ^ 31;
            int i10 = (iHashCode << 5) - iHashCode;
            String str = this.f3319b;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i10;
            return Long.hashCode(this.f3320c) ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    m(@o0 Surface surface) {
        super(new a(new OutputConfiguration(surface)));
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    private static int r() throws IllegalAccessException, NoSuchFieldException {
        Field declaredField = OutputConfiguration.class.getDeclaredField("MAX_SURFACES_COUNT");
        declaredField.setAccessible(true);
        return declaredField.getInt(null);
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    private static List<Surface> s(OutputConfiguration outputConfiguration) throws IllegalAccessException, NoSuchFieldException {
        Field declaredField = OutputConfiguration.class.getDeclaredField("mSurfaces");
        declaredField.setAccessible(true);
        return (List) declaredField.get(outputConfiguration);
    }

    @x0(26)
    static m t(@o0 OutputConfiguration outputConfiguration) {
        return new m(new a(outputConfiguration));
    }

    @Override // androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p
    final boolean a() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void c(@o0 Surface surface) {
        ((OutputConfiguration) p()).addSurface(surface);
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void d(@o0 Surface surface) {
        if (getSurface() == surface) {
            throw new IllegalArgumentException("Cannot remove surface associated with this output configuration");
        }
        try {
            if (s((OutputConfiguration) p()).remove(surface)) {
            } else {
                throw new IllegalArgumentException("Surface is not part of this output configuration");
            }
        } catch (IllegalAccessException | NoSuchFieldException e10) {
            j2.d("OutputConfigCompat", "Unable to remove surface from this output configuration.", e10);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    @o0
    public List<Surface> e() {
        return ((OutputConfiguration) p()).getSurfaces();
    }

    @Override // androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    @q0
    public String h() {
        return ((a) this.f3324a).f3319b;
    }

    @Override // androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void i() {
        ((OutputConfiguration) p()).enableSurfaceSharing();
    }

    @Override // androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public long j() {
        return ((a) this.f3324a).f3320c;
    }

    @Override // androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void l(long j10) {
        ((a) this.f3324a).f3320c = j10;
    }

    @Override // androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void m(@q0 String str) {
        ((a) this.f3324a).f3319b = str;
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public int n() {
        try {
            return r();
        } catch (IllegalAccessException | NoSuchFieldException e10) {
            j2.d("OutputConfigCompat", "Unable to retrieve max shared surface count.", e10);
            return 1;
        }
    }

    @Override // androidx.camera.camera2.internal.compat.params.l, androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    @o0
    public Object p() {
        t.a(this.f3324a instanceof a);
        return ((a) this.f3324a).f3318a;
    }

    m(@o0 Object obj) {
        super(obj);
    }

    m(int i10, @o0 Surface surface) {
        super(new a(new OutputConfiguration(i10, surface)));
    }
}