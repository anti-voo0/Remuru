package androidx.camera.core.impl;

import androidx.camera.core.impl.z2;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class m extends z2.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeferrableSurface f4575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<DeferrableSurface> f4576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.camera.core.m0 f4580g;

    /* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
    static final class b extends z2.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DeferrableSurface f4581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<DeferrableSurface> f4582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4583c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f4584d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f4585e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private androidx.camera.core.m0 f4586f;

        b() {
        }

        @Override // androidx.camera.core.impl.z2.f.a
        public z2.f a() {
            String strA = this.f4581a == null ? " surface" : "";
            if (this.f4582b == null) {
                strA = androidx.camera.core.k.a(strA, " sharedSurfaces");
            }
            if (this.f4584d == null) {
                strA = androidx.camera.core.k.a(strA, " mirrorMode");
            }
            if (this.f4585e == null) {
                strA = androidx.camera.core.k.a(strA, " surfaceGroupId");
            }
            if (this.f4586f == null) {
                strA = androidx.camera.core.k.a(strA, " dynamicRange");
            }
            if (strA.isEmpty()) {
                return new m(this.f4581a, this.f4582b, this.f4583c, this.f4584d.intValue(), this.f4585e.intValue(), this.f4586f);
            }
            throw new IllegalStateException("Missing required properties:".concat(strA));
        }

        @Override // androidx.camera.core.impl.z2.f.a
        public z2.f.a b(androidx.camera.core.m0 m0Var) {
            if (m0Var == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f4586f = m0Var;
            return this;
        }

        @Override // androidx.camera.core.impl.z2.f.a
        public z2.f.a c(int i10) {
            this.f4584d = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.z2.f.a
        public z2.f.a d(@androidx.annotation.q0 String str) {
            this.f4583c = str;
            return this;
        }

        @Override // androidx.camera.core.impl.z2.f.a
        public z2.f.a e(List<DeferrableSurface> list) {
            if (list == null) {
                throw new NullPointerException("Null sharedSurfaces");
            }
            this.f4582b = list;
            return this;
        }

        @Override // androidx.camera.core.impl.z2.f.a
        public z2.f.a f(DeferrableSurface deferrableSurface) {
            if (deferrableSurface == null) {
                throw new NullPointerException("Null surface");
            }
            this.f4581a = deferrableSurface;
            return this;
        }

        @Override // androidx.camera.core.impl.z2.f.a
        public z2.f.a g(int i10) {
            this.f4585e = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // androidx.camera.core.impl.z2.f
    @androidx.annotation.o0
    public androidx.camera.core.m0 b() {
        return this.f4580g;
    }

    @Override // androidx.camera.core.impl.z2.f
    public int c() {
        return this.f4578e;
    }

    @Override // androidx.camera.core.impl.z2.f
    @androidx.annotation.q0
    public String d() {
        return this.f4577d;
    }

    @Override // androidx.camera.core.impl.z2.f
    @androidx.annotation.o0
    public List<DeferrableSurface> e() {
        return this.f4576c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z2.f)) {
            return false;
        }
        z2.f fVar = (z2.f) obj;
        if (!this.f4575b.equals(fVar.f()) || !this.f4576c.equals(fVar.e())) {
            return false;
        }
        String str = this.f4577d;
        if (str == null) {
            if (fVar.d() != null) {
                return false;
            }
        } else if (!str.equals(fVar.d())) {
            return false;
        }
        return this.f4578e == fVar.c() && this.f4579f == fVar.g() && this.f4580g.equals(fVar.b());
    }

    @Override // androidx.camera.core.impl.z2.f
    @androidx.annotation.o0
    public DeferrableSurface f() {
        return this.f4575b;
    }

    @Override // androidx.camera.core.impl.z2.f
    public int g() {
        return this.f4579f;
    }

    public int hashCode() {
        int iHashCode = (((this.f4575b.hashCode() ^ 1000003) * 1000003) ^ this.f4576c.hashCode()) * 1000003;
        String str = this.f4577d;
        return ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f4578e) * 1000003) ^ this.f4579f) * 1000003) ^ this.f4580g.hashCode();
    }

    public String toString() {
        return "OutputConfig{surface=" + this.f4575b + ", sharedSurfaces=" + this.f4576c + ", physicalCameraId=" + this.f4577d + ", mirrorMode=" + this.f4578e + ", surfaceGroupId=" + this.f4579f + ", dynamicRange=" + this.f4580g + "}";
    }

    private m(DeferrableSurface deferrableSurface, List<DeferrableSurface> list, @androidx.annotation.q0 String str, int i10, int i11, androidx.camera.core.m0 m0Var) {
        this.f4575b = deferrableSurface;
        this.f4576c = list;
        this.f4577d = str;
        this.f4578e = i10;
        this.f4579f = i11;
        this.f4580g = m0Var;
    }
}