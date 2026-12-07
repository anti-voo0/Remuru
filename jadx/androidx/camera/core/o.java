package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.annotation.c1;
import androidx.camera.core.r3;

/* JADX INFO: compiled from: AutoValue_SurfaceRequest_TransformationInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class o extends r3.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f5191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f5194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Matrix f5195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5196f;

    o(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f5191a = rect;
        this.f5192b = i10;
        this.f5193c = i11;
        this.f5194d = z10;
        if (matrix == null) {
            throw new NullPointerException("Null getSensorToBufferTransform");
        }
        this.f5195e = matrix;
        this.f5196f = z11;
    }

    @Override // androidx.camera.core.r3.h
    @androidx.annotation.o0
    public Rect a() {
        return this.f5191a;
    }

    @Override // androidx.camera.core.r3.h
    public int b() {
        return this.f5192b;
    }

    @Override // androidx.camera.core.r3.h
    @androidx.annotation.o0
    public Matrix c() {
        return this.f5195e;
    }

    @Override // androidx.camera.core.r3.h
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public int d() {
        return this.f5193c;
    }

    @Override // androidx.camera.core.r3.h
    public boolean e() {
        return this.f5194d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r3.h)) {
            return false;
        }
        r3.h hVar = (r3.h) obj;
        return this.f5191a.equals(hVar.a()) && this.f5192b == hVar.b() && this.f5193c == hVar.d() && this.f5194d == hVar.e() && this.f5195e.equals(hVar.c()) && this.f5196f == hVar.f();
    }

    @Override // androidx.camera.core.r3.h
    public boolean f() {
        return this.f5196f;
    }

    public int hashCode() {
        return ((((((((((this.f5191a.hashCode() ^ 1000003) * 1000003) ^ this.f5192b) * 1000003) ^ this.f5193c) * 1000003) ^ (this.f5194d ? 1231 : 1237)) * 1000003) ^ this.f5195e.hashCode()) * 1000003) ^ (this.f5196f ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TransformationInfo{getCropRect=");
        sb2.append(this.f5191a);
        sb2.append(", getRotationDegrees=");
        sb2.append(this.f5192b);
        sb2.append(", getTargetRotation=");
        sb2.append(this.f5193c);
        sb2.append(", hasCameraTransform=");
        sb2.append(this.f5194d);
        sb2.append(", getSensorToBufferTransform=");
        sb2.append(this.f5195e);
        sb2.append(", isMirroring=");
        return androidx.appcompat.app.h.a(sb2, this.f5196f, "}");
    }
}