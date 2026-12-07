package androidx.camera.core.imagecapture;

import androidx.camera.core.c2;
import androidx.camera.core.imagecapture.p0;

/* JADX INFO: compiled from: AutoValue_ProcessingNode_InputPacket.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends p0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0 f4285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c2 f4286b;

    f(q0 q0Var, c2 c2Var) {
        if (q0Var == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.f4285a = q0Var;
        if (c2Var == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f4286b = c2Var;
    }

    @Override // androidx.camera.core.imagecapture.p0.b
    @androidx.annotation.o0
    c2 a() {
        return this.f4286b;
    }

    @Override // androidx.camera.core.imagecapture.p0.b
    @androidx.annotation.o0
    q0 b() {
        return this.f4285a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p0.b)) {
            return false;
        }
        p0.b bVar = (p0.b) obj;
        return this.f4285a.equals(bVar.b()) && this.f4286b.equals(bVar.a());
    }

    public int hashCode() {
        return ((this.f4285a.hashCode() ^ 1000003) * 1000003) ^ this.f4286b.hashCode();
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.f4285a + ", imageProxy=" + this.f4286b + "}";
    }
}