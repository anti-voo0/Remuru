package androidx.camera.core.processing.concurrent;

import androidx.annotation.o0;

/* JADX INFO: compiled from: AutoValue_DualOutConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.processing.util.h f5221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.core.processing.util.h f5222b;

    a(androidx.camera.core.processing.util.h hVar, androidx.camera.core.processing.util.h hVar2) {
        if (hVar == null) {
            throw new NullPointerException("Null primaryOutConfig");
        }
        this.f5221a = hVar;
        if (hVar2 == null) {
            throw new NullPointerException("Null secondaryOutConfig");
        }
        this.f5222b = hVar2;
    }

    @Override // androidx.camera.core.processing.concurrent.d
    @o0
    public androidx.camera.core.processing.util.h a() {
        return this.f5221a;
    }

    @Override // androidx.camera.core.processing.concurrent.d
    @o0
    public androidx.camera.core.processing.util.h b() {
        return this.f5222b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f5221a.equals(dVar.a()) && this.f5222b.equals(dVar.b());
    }

    public int hashCode() {
        return ((this.f5221a.hashCode() ^ 1000003) * 1000003) ^ this.f5222b.hashCode();
    }

    public String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f5221a + ", secondaryOutConfig=" + this.f5222b + "}";
    }
}