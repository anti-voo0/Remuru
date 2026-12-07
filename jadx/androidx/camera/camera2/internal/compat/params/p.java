package androidx.camera.camera2.internal.compat.params;

import android.annotation.SuppressLint;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.compat.params.k;
import androidx.camera.core.j2;
import androidx.core.util.t;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: OutputConfigurationCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class p implements k.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f3323b = "OutputConfigCompat";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f3324a;

    /* JADX INFO: compiled from: OutputConfigurationCompatBaseImpl.java */
    private static final class a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final int f3325h = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f3326i = "android.hardware.camera2.legacy.LegacyCameraDevice";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f3327j = "getSurfaceSize";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f3328k = "detectSurfaceType";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f3329l = "getGenerationId";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Surface> f3330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Size f3331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f3332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f3333d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        String f3334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f3335f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f3336g = 1;

        a(@o0 Surface surface) {
            t.m(surface, "Surface must not be null");
            this.f3330a = Collections.singletonList(surface);
            this.f3331b = c(surface);
            this.f3332c = a(surface);
            this.f3333d = b(surface);
        }

        @SuppressLint({"BlockedPrivateApi", "BanUncheckedReflection"})
        private static int a(@o0 Surface surface) {
            try {
                return ((Integer) Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("detectSurfaceType", Surface.class).invoke(null, surface)).intValue();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                j2.d("OutputConfigCompat", "Unable to retrieve surface format.", e10);
                return 0;
            }
        }

        @SuppressLint({"SoonBlockedPrivateApi", "BlockedPrivateApi", "BanUncheckedReflection"})
        private static int b(@o0 Surface surface) {
            try {
                return ((Integer) Surface.class.getDeclaredMethod("getGenerationId", null).invoke(surface, null)).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                j2.d("OutputConfigCompat", "Unable to retrieve surface generation id.", e10);
                return -1;
            }
        }

        @SuppressLint({"BlockedPrivateApi", "BanUncheckedReflection"})
        private static Size c(@o0 Surface surface) {
            try {
                Method declaredMethod = Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("getSurfaceSize", Surface.class);
                declaredMethod.setAccessible(true);
                return (Size) declaredMethod.invoke(null, surface);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                j2.d("OutputConfigCompat", "Unable to retrieve surface size.", e10);
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f3331b.equals(aVar.f3331b) || this.f3332c != aVar.f3332c || this.f3333d != aVar.f3333d || this.f3335f != aVar.f3335f || this.f3336g != aVar.f3336g || !Objects.equals(this.f3334e, aVar.f3334e)) {
                return false;
            }
            int iMin = Math.min(this.f3330a.size(), aVar.f3330a.size());
            for (int i10 = 0; i10 < iMin; i10++) {
                if (this.f3330a.get(i10) != aVar.f3330a.get(i10)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            int iHashCode = this.f3330a.hashCode() ^ 31;
            int i10 = this.f3333d ^ ((iHashCode << 5) - iHashCode);
            int iHashCode2 = this.f3331b.hashCode() ^ ((i10 << 5) - i10);
            int i11 = this.f3332c ^ ((iHashCode2 << 5) - iHashCode2);
            int i12 = (this.f3335f ? 1 : 0) ^ ((i11 << 5) - i11);
            int i13 = (i12 << 5) - i12;
            String str = this.f3334e;
            int iHashCode3 = (str == null ? 0 : str.hashCode()) ^ i13;
            return Long.hashCode(this.f3336g) ^ ((iHashCode3 << 5) - iHashCode3);
        }
    }

    p(@o0 Surface surface) {
        this.f3324a = new a(surface);
    }

    boolean a() {
        return ((a) this.f3324a).f3335f;
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    public void b(int i10) {
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    public void c(@o0 Surface surface) {
        t.m(surface, "Surface must not be null");
        if (getSurface() == surface) {
            throw new IllegalStateException("Surface is already added!");
        }
        if (!a()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        }
        throw new IllegalArgumentException("Exceeds maximum number of surfaces");
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    public void d(@o0 Surface surface) {
        if (getSurface() != surface) {
            throw new IllegalArgumentException("Surface is not part of this output configuration");
        }
        throw new IllegalArgumentException("Cannot remove surface associated with this output configuration");
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    @o0
    public List<Surface> e() {
        return ((a) this.f3324a).f3330a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            return Objects.equals(this.f3324a, ((p) obj).f3324a);
        }
        return false;
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    public int f() {
        return -1;
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    public int g() {
        return 0;
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    @q0
    public Surface getSurface() {
        List<Surface> list = ((a) this.f3324a).f3330a;
        if (list.size() == 0) {
            return null;
        }
        return list.get(0);
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    @q0
    public String h() {
        return ((a) this.f3324a).f3334e;
    }

    public int hashCode() {
        return this.f3324a.hashCode();
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    public void i() {
        ((a) this.f3324a).f3335f = true;
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    public long j() {
        return ((a) this.f3324a).f3336g;
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    public void k(long j10) {
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    public void l(long j10) {
        ((a) this.f3324a).f3336g = j10;
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    public void m(@q0 String str) {
        ((a) this.f3324a).f3334e = str;
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    public int n() {
        return 1;
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    public long o() {
        return -1L;
    }

    @Override // androidx.camera.camera2.internal.compat.params.k.a
    @q0
    public Object p() {
        return null;
    }

    p(@o0 Object obj) {
        this.f3324a = obj;
    }
}