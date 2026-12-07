package androidx.camera.core;

import androidx.camera.core.y;

/* JADX INFO: compiled from: AutoValue_CameraState.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final y.c f4189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final y.b f4190i;

    f(y.c cVar, @androidx.annotation.q0 y.b bVar) {
        if (cVar == null) {
            throw new NullPointerException("Null type");
        }
        this.f4189h = cVar;
        this.f4190i = bVar;
    }

    @Override // androidx.camera.core.y
    @androidx.annotation.q0
    public y.b c() {
        return this.f4190i;
    }

    @Override // androidx.camera.core.y
    @androidx.annotation.o0
    public y.c d() {
        return this.f4189h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (!this.f4189h.equals(yVar.d())) {
            return false;
        }
        y.b bVar = this.f4190i;
        return bVar == null ? yVar.c() == null : bVar.equals(yVar.c());
    }

    public int hashCode() {
        int iHashCode = (this.f4189h.hashCode() ^ 1000003) * 1000003;
        y.b bVar = this.f4190i;
        return iHashCode ^ (bVar == null ? 0 : bVar.hashCode());
    }

    public String toString() {
        return "CameraState{type=" + this.f4189h + ", error=" + this.f4190i + "}";
    }
}