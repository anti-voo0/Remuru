package androidx.camera.core.processing;

import androidx.camera.core.processing.v0;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_SurfaceProcessorNode_In.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends v0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n0 f5219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<androidx.camera.core.processing.util.h> f5220b;

    c(n0 n0Var, List<androidx.camera.core.processing.util.h> list) {
        if (n0Var == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.f5219a = n0Var;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f5220b = list;
    }

    @Override // androidx.camera.core.processing.v0.b
    @androidx.annotation.o0
    public List<androidx.camera.core.processing.util.h> a() {
        return this.f5220b;
    }

    @Override // androidx.camera.core.processing.v0.b
    @androidx.annotation.o0
    public n0 b() {
        return this.f5219a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v0.b)) {
            return false;
        }
        v0.b bVar = (v0.b) obj;
        return this.f5219a.equals(bVar.b()) && this.f5220b.equals(bVar.a());
    }

    public int hashCode() {
        return ((this.f5219a.hashCode() ^ 1000003) * 1000003) ^ this.f5220b.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("In{surfaceEdge=");
        sb2.append(this.f5219a);
        sb2.append(", outConfigs=");
        return androidx.camera.camera2.internal.d.a(sb2, this.f5220b, "}");
    }
}