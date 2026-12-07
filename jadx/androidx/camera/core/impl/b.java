package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.t3;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_AttachedSurfaceInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h3 f4453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Size f4455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.camera.core.m0 f4456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<t3.b> f4457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w0 f4458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Range<Integer> f4459g;

    b(h3 h3Var, int i10, Size size, androidx.camera.core.m0 m0Var, List<t3.b> list, @androidx.annotation.q0 w0 w0Var, @androidx.annotation.q0 Range<Integer> range) {
        if (h3Var == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.f4453a = h3Var;
        this.f4454b = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f4455c = size;
        if (m0Var == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.f4456d = m0Var;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.f4457e = list;
        this.f4458f = w0Var;
        this.f4459g = range;
    }

    @Override // androidx.camera.core.impl.a
    @androidx.annotation.o0
    public List<t3.b> b() {
        return this.f4457e;
    }

    @Override // androidx.camera.core.impl.a
    @androidx.annotation.o0
    public androidx.camera.core.m0 c() {
        return this.f4456d;
    }

    @Override // androidx.camera.core.impl.a
    public int d() {
        return this.f4454b;
    }

    @Override // androidx.camera.core.impl.a
    @androidx.annotation.q0
    public w0 e() {
        return this.f4458f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!this.f4453a.equals(aVar.g()) || this.f4454b != aVar.d() || !this.f4455c.equals(aVar.f()) || !this.f4456d.equals(aVar.c()) || !this.f4457e.equals(aVar.b())) {
            return false;
        }
        w0 w0Var = this.f4458f;
        if (w0Var == null) {
            if (aVar.e() != null) {
                return false;
            }
        } else if (!w0Var.equals(aVar.e())) {
            return false;
        }
        Range<Integer> range = this.f4459g;
        return range == null ? aVar.h() == null : range.equals(aVar.h());
    }

    @Override // androidx.camera.core.impl.a
    @androidx.annotation.o0
    public Size f() {
        return this.f4455c;
    }

    @Override // androidx.camera.core.impl.a
    @androidx.annotation.o0
    public h3 g() {
        return this.f4453a;
    }

    @Override // androidx.camera.core.impl.a
    @androidx.annotation.q0
    public Range<Integer> h() {
        return this.f4459g;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f4453a.hashCode() ^ 1000003) * 1000003) ^ this.f4454b) * 1000003) ^ this.f4455c.hashCode()) * 1000003) ^ this.f4456d.hashCode()) * 1000003) ^ this.f4457e.hashCode()) * 1000003;
        w0 w0Var = this.f4458f;
        int iHashCode2 = (iHashCode ^ (w0Var == null ? 0 : w0Var.hashCode())) * 1000003;
        Range<Integer> range = this.f4459g;
        return iHashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f4453a + ", imageFormat=" + this.f4454b + ", size=" + this.f4455c + ", dynamicRange=" + this.f4456d + ", captureTypes=" + this.f4457e + ", implementationOptions=" + this.f4458f + ", targetFrameRate=" + this.f4459g + "}";
    }
}