package androidx.camera.core.impl;

/* JADX INFO: compiled from: AutoValue_DeviceProperties.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4506c;

    f(String str, String str2, int i10) {
        if (str == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f4504a = str;
        if (str2 == null) {
            throw new NullPointerException("Null model");
        }
        this.f4505b = str2;
        this.f4506c = i10;
    }

    @Override // androidx.camera.core.impl.h1
    @androidx.annotation.o0
    public String c() {
        return this.f4504a;
    }

    @Override // androidx.camera.core.impl.h1
    @androidx.annotation.o0
    public String d() {
        return this.f4505b;
    }

    @Override // androidx.camera.core.impl.h1
    public int e() {
        return this.f4506c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.f4504a.equals(h1Var.c()) && this.f4505b.equals(h1Var.d()) && this.f4506c == h1Var.e();
    }

    public int hashCode() {
        return ((((this.f4504a.hashCode() ^ 1000003) * 1000003) ^ this.f4505b.hashCode()) * 1000003) ^ this.f4506c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceProperties{manufacturer=");
        sb2.append(this.f4504a);
        sb2.append(", model=");
        sb2.append(this.f4505b);
        sb2.append(", sdkVersion=");
        return android.support.v4.media.b.a(sb2, this.f4506c, "}");
    }
}