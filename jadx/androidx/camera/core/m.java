package androidx.camera.core;

import androidx.camera.core.g3;

/* JADX INFO: compiled from: AutoValue_SurfaceOutput_Event.java */
/* JADX INFO: loaded from: classes.dex */
final class m extends g3.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g3 f5137c;

    m(int i10, g3 g3Var) {
        this.f5136b = i10;
        if (g3Var == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.f5137c = g3Var;
    }

    @Override // androidx.camera.core.g3.b
    public int a() {
        return this.f5136b;
    }

    @Override // androidx.camera.core.g3.b
    @androidx.annotation.o0
    public g3 b() {
        return this.f5137c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g3.b)) {
            return false;
        }
        g3.b bVar = (g3.b) obj;
        return this.f5136b == bVar.a() && this.f5137c.equals(bVar.b());
    }

    public int hashCode() {
        return ((this.f5136b ^ 1000003) * 1000003) ^ this.f5137c.hashCode();
    }

    public String toString() {
        return "Event{eventCode=" + this.f5136b + ", surfaceOutput=" + this.f5137c + "}";
    }
}