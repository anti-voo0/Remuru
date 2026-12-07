package androidx.camera.core.impl;

import androidx.camera.core.impl.h3;

/* JADX INFO: compiled from: AutoValue_SurfaceConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class p extends h3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h3.b f4609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h3.a f4610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f4611d;

    p(h3.b bVar, h3.a aVar, long j10) {
        if (bVar == null) {
            throw new NullPointerException("Null configType");
        }
        this.f4609b = bVar;
        if (aVar == null) {
            throw new NullPointerException("Null configSize");
        }
        this.f4610c = aVar;
        this.f4611d = j10;
    }

    @Override // androidx.camera.core.impl.h3
    @androidx.annotation.o0
    public h3.a c() {
        return this.f4610c;
    }

    @Override // androidx.camera.core.impl.h3
    @androidx.annotation.o0
    public h3.b d() {
        return this.f4609b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h3)) {
            return false;
        }
        h3 h3Var = (h3) obj;
        return this.f4609b.equals(h3Var.d()) && this.f4610c.equals(h3Var.c()) && this.f4611d == h3Var.f();
    }

    @Override // androidx.camera.core.impl.h3
    public long f() {
        return this.f4611d;
    }

    public int hashCode() {
        int iHashCode = (((this.f4609b.hashCode() ^ 1000003) * 1000003) ^ this.f4610c.hashCode()) * 1000003;
        long j10 = this.f4611d;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SurfaceConfig{configType=");
        sb2.append(this.f4609b);
        sb2.append(", configSize=");
        sb2.append(this.f4610c);
        sb2.append(", streamUseCase=");
        return android.support.v4.media.session.b.a(sb2, this.f4611d, "}");
    }
}