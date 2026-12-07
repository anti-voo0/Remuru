package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.core.util.t;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: OutputConfigurationCompatApi24Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(24)
class l extends p {

    /* JADX INFO: compiled from: OutputConfigurationCompatApi24Impl.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        final OutputConfiguration f3312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        String f3313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f3315d = 1;

        a(@o0 OutputConfiguration outputConfiguration) {
            this.f3312a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f3312a, aVar.f3312a) && this.f3314c == aVar.f3314c && this.f3315d == aVar.f3315d && Objects.equals(this.f3313b, aVar.f3313b);
        }

        public int hashCode() {
            int iHashCode = this.f3312a.hashCode() ^ 31;
            int i10 = (this.f3314c ? 1 : 0) ^ ((iHashCode << 5) - iHashCode);
            int i11 = (i10 << 5) - i10;
            String str = this.f3313b;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i11;
            return Long.hashCode(this.f3315d) ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    l(@o0 Surface surface) {
        super(new a(new OutputConfiguration(surface)));
    }

    @x0(24)
    static l q(@o0 OutputConfiguration outputConfiguration) {
        return new l(new a(outputConfiguration));
    }

    @Override // androidx.camera.camera2.internal.compat.params.p
    boolean a() {
        return ((a) this.f3324a).f3314c;
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    @o0
    public List<Surface> e() {
        return Collections.singletonList(getSurface());
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public int f() {
        return ((OutputConfiguration) p()).getSurfaceGroupId();
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    @q0
    public Surface getSurface() {
        return ((OutputConfiguration) p()).getSurface();
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    @q0
    public String h() {
        return ((a) this.f3324a).f3313b;
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void i() {
        ((a) this.f3324a).f3314c = true;
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public long j() {
        return ((a) this.f3324a).f3315d;
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void l(long j10) {
        ((a) this.f3324a).f3315d = j10;
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    public void m(@q0 String str) {
        ((a) this.f3324a).f3313b = str;
    }

    @Override // androidx.camera.camera2.internal.compat.params.p, androidx.camera.camera2.internal.compat.params.k.a
    @o0
    public Object p() {
        t.a(this.f3324a instanceof a);
        return ((a) this.f3324a).f3312a;
    }

    l(int i10, @o0 Surface surface) {
        super(new a(new OutputConfiguration(i10, surface)));
    }

    l(@o0 Object obj) {
        super(obj);
    }
}