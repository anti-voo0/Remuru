package androidx.camera.camera2.internal;

/* JADX INFO: compiled from: AutoValue_CameraDeviceId.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f3510d;

    f(String str, String str2, String str3, String str4) {
        if (str == null) {
            throw new NullPointerException("Null brand");
        }
        this.f3507a = str;
        if (str2 == null) {
            throw new NullPointerException("Null device");
        }
        this.f3508b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null model");
        }
        this.f3509c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null cameraId");
        }
        this.f3510d = str4;
    }

    @Override // androidx.camera.camera2.internal.z2
    @androidx.annotation.o0
    public String b() {
        return this.f3507a;
    }

    @Override // androidx.camera.camera2.internal.z2
    @androidx.annotation.o0
    public String c() {
        return this.f3510d;
    }

    @Override // androidx.camera.camera2.internal.z2
    @androidx.annotation.o0
    public String d() {
        return this.f3508b;
    }

    @Override // androidx.camera.camera2.internal.z2
    @androidx.annotation.o0
    public String e() {
        return this.f3509c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z2)) {
            return false;
        }
        z2 z2Var = (z2) obj;
        return this.f3507a.equals(z2Var.b()) && this.f3508b.equals(z2Var.d()) && this.f3509c.equals(z2Var.e()) && this.f3510d.equals(z2Var.c());
    }

    public int hashCode() {
        return ((((((this.f3507a.hashCode() ^ 1000003) * 1000003) ^ this.f3508b.hashCode()) * 1000003) ^ this.f3509c.hashCode()) * 1000003) ^ this.f3510d.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CameraDeviceId{brand=");
        sb2.append(this.f3507a);
        sb2.append(", device=");
        sb2.append(this.f3508b);
        sb2.append(", model=");
        sb2.append(this.f3509c);
        sb2.append(", cameraId=");
        return android.support.v4.media.c.a(sb2, this.f3510d, "}");
    }
}