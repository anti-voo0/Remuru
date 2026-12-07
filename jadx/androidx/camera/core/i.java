package androidx.camera.core;

import android.graphics.Matrix;

/* JADX INFO: compiled from: AutoValue_ImmutableImageInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class i extends h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.impl.j3 f4219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f4222d;

    i(androidx.camera.core.impl.j3 j3Var, long j10, int i10, Matrix matrix) {
        if (j3Var == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.f4219a = j3Var;
        this.f4220b = j10;
        this.f4221c = i10;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.f4222d = matrix;
    }

    @Override // androidx.camera.core.h2, androidx.camera.core.y1
    @androidx.annotation.o0
    public androidx.camera.core.impl.j3 a() {
        return this.f4219a;
    }

    @Override // androidx.camera.core.h2, androidx.camera.core.y1
    public int c() {
        return this.f4221c;
    }

    @Override // androidx.camera.core.h2, androidx.camera.core.y1
    public long d() {
        return this.f4220b;
    }

    @Override // androidx.camera.core.h2, androidx.camera.core.y1
    @androidx.annotation.o0
    public Matrix e() {
        return this.f4222d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return this.f4219a.equals(h2Var.a()) && this.f4220b == h2Var.d() && this.f4221c == h2Var.c() && this.f4222d.equals(h2Var.e());
    }

    public int hashCode() {
        int iHashCode = (this.f4219a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f4220b;
        return ((((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f4221c) * 1000003) ^ this.f4222d.hashCode();
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f4219a + ", timestamp=" + this.f4220b + ", rotationDegrees=" + this.f4221c + ", sensorToBufferTransformMatrix=" + this.f4222d + "}";
    }
}