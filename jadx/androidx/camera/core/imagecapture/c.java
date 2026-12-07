package androidx.camera.core.imagecapture;

import androidx.camera.core.c2;
import androidx.camera.core.imagecapture.x;

/* JADX INFO: compiled from: AutoValue_Image2JpegBytes_In.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.processing.b0<c2> f4268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4269b;

    c(androidx.camera.core.processing.b0<c2> b0Var, int i10) {
        if (b0Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.f4268a = b0Var;
        this.f4269b = i10;
    }

    @Override // androidx.camera.core.imagecapture.x.a
    int a() {
        return this.f4269b;
    }

    @Override // androidx.camera.core.imagecapture.x.a
    androidx.camera.core.processing.b0<c2> b() {
        return this.f4268a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x.a)) {
            return false;
        }
        x.a aVar = (x.a) obj;
        return this.f4268a.equals(aVar.b()) && this.f4269b == aVar.a();
    }

    public int hashCode() {
        return ((this.f4268a.hashCode() ^ 1000003) * 1000003) ^ this.f4269b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("In{packet=");
        sb2.append(this.f4268a);
        sb2.append(", jpegQuality=");
        return android.support.v4.media.b.a(sb2, this.f4269b, "}");
    }
}