package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.g3;

/* JADX INFO: compiled from: AutoValue_SurfaceOutput_CameraInputInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class l extends g3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f5121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f5122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.camera.core.impl.i0 f5123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5125e;

    l(Size size, Rect rect, @androidx.annotation.q0 androidx.camera.core.impl.i0 i0Var, int i10, boolean z10) {
        if (size == null) {
            throw new NullPointerException("Null inputSize");
        }
        this.f5121a = size;
        if (rect == null) {
            throw new NullPointerException("Null inputCropRect");
        }
        this.f5122b = rect;
        this.f5123c = i0Var;
        this.f5124d = i10;
        this.f5125e = z10;
    }

    @Override // androidx.camera.core.g3.a
    @androidx.annotation.q0
    public androidx.camera.core.impl.i0 a() {
        return this.f5123c;
    }

    @Override // androidx.camera.core.g3.a
    @androidx.annotation.o0
    public Rect b() {
        return this.f5122b;
    }

    @Override // androidx.camera.core.g3.a
    @androidx.annotation.o0
    public Size c() {
        return this.f5121a;
    }

    @Override // androidx.camera.core.g3.a
    public boolean d() {
        return this.f5125e;
    }

    @Override // androidx.camera.core.g3.a
    public int e() {
        return this.f5124d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g3.a)) {
            return false;
        }
        g3.a aVar = (g3.a) obj;
        if (!this.f5121a.equals(aVar.c()) || !this.f5122b.equals(aVar.b())) {
            return false;
        }
        androidx.camera.core.impl.i0 i0Var = this.f5123c;
        if (i0Var == null) {
            if (aVar.a() != null) {
                return false;
            }
        } else if (!i0Var.equals(aVar.a())) {
            return false;
        }
        return this.f5124d == aVar.e() && this.f5125e == aVar.d();
    }

    public int hashCode() {
        int iHashCode = (((this.f5121a.hashCode() ^ 1000003) * 1000003) ^ this.f5122b.hashCode()) * 1000003;
        androidx.camera.core.impl.i0 i0Var = this.f5123c;
        return ((((iHashCode ^ (i0Var == null ? 0 : i0Var.hashCode())) * 1000003) ^ this.f5124d) * 1000003) ^ (this.f5125e ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CameraInputInfo{inputSize=");
        sb2.append(this.f5121a);
        sb2.append(", inputCropRect=");
        sb2.append(this.f5122b);
        sb2.append(", cameraInternal=");
        sb2.append(this.f5123c);
        sb2.append(", rotationDegrees=");
        sb2.append(this.f5124d);
        sb2.append(", mirroring=");
        return androidx.appcompat.app.h.a(sb2, this.f5125e, "}");
    }
}