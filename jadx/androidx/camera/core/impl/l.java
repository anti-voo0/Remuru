package androidx.camera.core.impl;

/* JADX INFO: compiled from: AutoValue_OutputSurfaceConfiguration.java */
/* JADX INFO: loaded from: classes.dex */
final class l extends o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n2 f4563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n2 f4564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n2 f4565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n2 f4566d;

    l(n2 n2Var, n2 n2Var2, @androidx.annotation.q0 n2 n2Var3, @androidx.annotation.q0 n2 n2Var4) {
        if (n2Var == null) {
            throw new NullPointerException("Null previewOutputSurface");
        }
        this.f4563a = n2Var;
        if (n2Var2 == null) {
            throw new NullPointerException("Null imageCaptureOutputSurface");
        }
        this.f4564b = n2Var2;
        this.f4565c = n2Var3;
        this.f4566d = n2Var4;
    }

    @Override // androidx.camera.core.impl.o2
    @androidx.annotation.q0
    public n2 b() {
        return this.f4565c;
    }

    @Override // androidx.camera.core.impl.o2
    @androidx.annotation.o0
    public n2 c() {
        return this.f4564b;
    }

    @Override // androidx.camera.core.impl.o2
    @androidx.annotation.q0
    public n2 d() {
        return this.f4566d;
    }

    @Override // androidx.camera.core.impl.o2
    @androidx.annotation.o0
    public n2 e() {
        return this.f4563a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o2)) {
            return false;
        }
        o2 o2Var = (o2) obj;
        if (!this.f4563a.equals(o2Var.e()) || !this.f4564b.equals(o2Var.c())) {
            return false;
        }
        n2 n2Var = this.f4565c;
        if (n2Var == null) {
            if (o2Var.b() != null) {
                return false;
            }
        } else if (!n2Var.equals(o2Var.b())) {
            return false;
        }
        n2 n2Var2 = this.f4566d;
        return n2Var2 == null ? o2Var.d() == null : n2Var2.equals(o2Var.d());
    }

    public int hashCode() {
        int iHashCode = (((this.f4563a.hashCode() ^ 1000003) * 1000003) ^ this.f4564b.hashCode()) * 1000003;
        n2 n2Var = this.f4565c;
        int iHashCode2 = (iHashCode ^ (n2Var == null ? 0 : n2Var.hashCode())) * 1000003;
        n2 n2Var2 = this.f4566d;
        return iHashCode2 ^ (n2Var2 != null ? n2Var2.hashCode() : 0);
    }

    public String toString() {
        return "OutputSurfaceConfiguration{previewOutputSurface=" + this.f4563a + ", imageCaptureOutputSurface=" + this.f4564b + ", imageAnalysisOutputSurface=" + this.f4565c + ", postviewOutputSurface=" + this.f4566d + "}";
    }
}