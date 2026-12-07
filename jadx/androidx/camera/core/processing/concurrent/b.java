package androidx.camera.core.processing.concurrent;

import androidx.annotation.o0;
import androidx.camera.core.processing.concurrent.q;
import androidx.camera.core.processing.n0;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_DualSurfaceProcessorNode_In.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends q.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n0 f5223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n0 f5224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<d> f5225c;

    b(n0 n0Var, n0 n0Var2, List<d> list) {
        if (n0Var == null) {
            throw new NullPointerException("Null primarySurfaceEdge");
        }
        this.f5223a = n0Var;
        if (n0Var2 == null) {
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        this.f5224b = n0Var2;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f5225c = list;
    }

    @Override // androidx.camera.core.processing.concurrent.q.b
    @o0
    public List<d> a() {
        return this.f5225c;
    }

    @Override // androidx.camera.core.processing.concurrent.q.b
    @o0
    public n0 b() {
        return this.f5223a;
    }

    @Override // androidx.camera.core.processing.concurrent.q.b
    @o0
    public n0 c() {
        return this.f5224b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q.b)) {
            return false;
        }
        q.b bVar = (q.b) obj;
        return this.f5223a.equals(bVar.b()) && this.f5224b.equals(bVar.c()) && this.f5225c.equals(bVar.a());
    }

    public int hashCode() {
        return ((((this.f5223a.hashCode() ^ 1000003) * 1000003) ^ this.f5224b.hashCode()) * 1000003) ^ this.f5225c.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("In{primarySurfaceEdge=");
        sb2.append(this.f5223a);
        sb2.append(", secondarySurfaceEdge=");
        sb2.append(this.f5224b);
        sb2.append(", outConfigs=");
        return androidx.camera.camera2.internal.d.a(sb2, this.f5225c, "}");
    }
}