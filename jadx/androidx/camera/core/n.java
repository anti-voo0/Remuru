package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.r3;

/* JADX INFO: compiled from: AutoValue_SurfaceRequest_Result.java */
/* JADX INFO: loaded from: classes.dex */
final class n extends r3.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Surface f5183g;

    n(int i10, Surface surface) {
        this.f5182f = i10;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f5183g = surface;
    }

    @Override // androidx.camera.core.r3.g
    public int a() {
        return this.f5182f;
    }

    @Override // androidx.camera.core.r3.g
    @androidx.annotation.o0
    public Surface b() {
        return this.f5183g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r3.g)) {
            return false;
        }
        r3.g gVar = (r3.g) obj;
        return this.f5182f == gVar.a() && this.f5183g.equals(gVar.b());
    }

    public int hashCode() {
        return ((this.f5182f ^ 1000003) * 1000003) ^ this.f5183g.hashCode();
    }

    public String toString() {
        return "Result{resultCode=" + this.f5182f + ", surface=" + this.f5183g + "}";
    }
}