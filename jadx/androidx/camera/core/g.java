package androidx.camera.core;

import androidx.camera.core.y;

/* JADX INFO: compiled from: AutoValue_CameraState_StateError.java */
/* JADX INFO: loaded from: classes.dex */
final class g extends y.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f4196b;

    g(int i10, @androidx.annotation.q0 Throwable th) {
        this.f4195a = i10;
        this.f4196b = th;
    }

    @Override // androidx.camera.core.y.b
    @androidx.annotation.q0
    public Throwable c() {
        return this.f4196b;
    }

    @Override // androidx.camera.core.y.b
    public int d() {
        return this.f4195a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y.b)) {
            return false;
        }
        y.b bVar = (y.b) obj;
        if (this.f4195a != bVar.d()) {
            return false;
        }
        Throwable th = this.f4196b;
        return th == null ? bVar.c() == null : th.equals(bVar.c());
    }

    public int hashCode() {
        int i10 = (this.f4195a ^ 1000003) * 1000003;
        Throwable th = this.f4196b;
        return i10 ^ (th == null ? 0 : th.hashCode());
    }

    public String toString() {
        return "StateError{code=" + this.f4195a + ", cause=" + this.f4196b + "}";
    }
}