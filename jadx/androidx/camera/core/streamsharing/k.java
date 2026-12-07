package androidx.camera.core.streamsharing;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.j3;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v;

/* JADX INFO: compiled from: VirtualCameraCaptureResult.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f5609d = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final v f5610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final j3 f5611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f5612c;

    public k(@o0 j3 j3Var, @q0 v vVar) {
        this(vVar, j3Var, -1L);
    }

    @Override // androidx.camera.core.impl.v
    @o0
    public j3 a() {
        return this.f5611b;
    }

    @Override // androidx.camera.core.impl.v
    @o0
    public u.d c() {
        v vVar = this.f5610a;
        return vVar != null ? vVar.c() : u.d.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.v
    public long d() {
        v vVar = this.f5610a;
        if (vVar != null) {
            return vVar.d();
        }
        long j10 = this.f5612c;
        if (j10 != -1) {
            return j10;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // androidx.camera.core.impl.v
    @o0
    public u.f e() {
        v vVar = this.f5610a;
        return vVar != null ? vVar.e() : u.f.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.v
    @o0
    public u.c f() {
        v vVar = this.f5610a;
        return vVar != null ? vVar.f() : u.c.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.v
    @o0
    public u.b g() {
        v vVar = this.f5610a;
        return vVar != null ? vVar.g() : u.b.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.v
    @o0
    public u.g h() {
        v vVar = this.f5610a;
        return vVar != null ? vVar.h() : u.g.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.v
    @o0
    public u.e i() {
        v vVar = this.f5610a;
        return vVar != null ? vVar.i() : u.e.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.v
    @o0
    public u.a k() {
        v vVar = this.f5610a;
        return vVar != null ? vVar.k() : u.a.UNKNOWN;
    }

    public k(@o0 j3 j3Var, long j10) {
        this(null, j3Var, j10);
    }

    private k(@q0 v vVar, @o0 j3 j3Var, long j10) {
        this.f5610a = vVar;
        this.f5611b = j3Var;
        this.f5612c = j10;
    }
}