package androidx.camera.core.imagecapture;

import androidx.camera.core.imagecapture.b0;
import androidx.camera.core.u1;

/* JADX INFO: compiled from: AutoValue_JpegBytes2Disk_In.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends b0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.processing.b0<byte[]> f4273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u1.l f4274b;

    d(androidx.camera.core.processing.b0<byte[]> b0Var, u1.l lVar) {
        if (b0Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.f4273a = b0Var;
        if (lVar == null) {
            throw new NullPointerException("Null outputFileOptions");
        }
        this.f4274b = lVar;
    }

    @Override // androidx.camera.core.imagecapture.b0.a
    @androidx.annotation.o0
    u1.l a() {
        return this.f4274b;
    }

    @Override // androidx.camera.core.imagecapture.b0.a
    @androidx.annotation.o0
    androidx.camera.core.processing.b0<byte[]> b() {
        return this.f4273a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.a)) {
            return false;
        }
        b0.a aVar = (b0.a) obj;
        return this.f4273a.equals(aVar.b()) && this.f4274b.equals(aVar.a());
    }

    public int hashCode() {
        return ((this.f4273a.hashCode() ^ 1000003) * 1000003) ^ this.f4274b.hashCode();
    }

    public String toString() {
        return "In{packet=" + this.f4273a + ", outputFileOptions=" + this.f4274b + "}";
    }
}