package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.m5;

/* JADX INFO: compiled from: AutoValue_SupportedSurfaceCombination_FeatureSettings.java */
/* JADX INFO: loaded from: classes.dex */
final class g extends m5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f3525d;

    g(int i10, int i11, boolean z10, boolean z11) {
        this.f3522a = i10;
        this.f3523b = i11;
        this.f3524c = z10;
        this.f3525d = z11;
    }

    @Override // androidx.camera.camera2.internal.m5.b
    int a() {
        return this.f3522a;
    }

    @Override // androidx.camera.camera2.internal.m5.b
    int b() {
        return this.f3523b;
    }

    @Override // androidx.camera.camera2.internal.m5.b
    boolean c() {
        return this.f3524c;
    }

    @Override // androidx.camera.camera2.internal.m5.b
    boolean d() {
        return this.f3525d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m5.b)) {
            return false;
        }
        m5.b bVar = (m5.b) obj;
        return this.f3522a == bVar.a() && this.f3523b == bVar.b() && this.f3524c == bVar.c() && this.f3525d == bVar.d();
    }

    public int hashCode() {
        return ((((((this.f3522a ^ 1000003) * 1000003) ^ this.f3523b) * 1000003) ^ (this.f3524c ? 1231 : 1237)) * 1000003) ^ (this.f3525d ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FeatureSettings{cameraMode=");
        sb2.append(this.f3522a);
        sb2.append(", requiredMaxBitDepth=");
        sb2.append(this.f3523b);
        sb2.append(", previewStabilizationOn=");
        sb2.append(this.f3524c);
        sb2.append(", ultraHdrOn=");
        return androidx.appcompat.app.h.a(sb2, this.f3525d, "}");
    }
}