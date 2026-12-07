package androidx.camera.core.streamsharing;

import androidx.annotation.l0;
import androidx.annotation.o0;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.k2;
import androidx.camera.core.impl.utils.x;
import androidx.camera.core.streamsharing.f;
import androidx.camera.core.t3;
import com.google.common.util.concurrent.t1;
import java.util.Collection;

/* JADX INFO: compiled from: VirtualCamera.java */
/* JADX INFO: loaded from: classes.dex */
class i implements i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5591e = "Operation not supported by VirtualCamera.";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final i0 f5592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final o f5593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final p f5594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t3.b f5595d;

    i(@o0 i0 i0Var, @o0 t3.b bVar, @o0 f.a aVar) {
        this.f5592a = i0Var;
        this.f5595d = bVar;
        this.f5593b = new o(i0Var.m(), aVar);
        this.f5594c = new p(i0Var.f());
    }

    @Override // androidx.camera.core.impl.i0
    @o0
    public k2<i0.a> c() {
        return this.f5592a.c();
    }

    @Override // androidx.camera.core.impl.i0
    public void close() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.t3.b
    @l0
    public void e(@o0 t3 t3Var) {
        x.c();
        this.f5595d.e(t3Var);
    }

    @Override // androidx.camera.core.impl.i0
    @o0
    public h0 f() {
        return this.f5594c;
    }

    @Override // androidx.camera.core.t3.b
    @l0
    public void k(@o0 t3 t3Var) {
        x.c();
        this.f5595d.k(t3Var);
    }

    @Override // androidx.camera.core.impl.i0
    @o0
    public CameraControlInternal m() {
        return this.f5593b;
    }

    @Override // androidx.camera.core.impl.i0
    public void o(@o0 Collection<t3> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.i0
    public void open() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.i0
    public void p(@o0 Collection<t3> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.t3.b
    @l0
    public void q(@o0 t3 t3Var) {
        x.c();
        this.f5595d.q(t3Var);
    }

    @Override // androidx.camera.core.impl.i0
    @o0
    public t1<Void> release() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.i0
    public boolean s() {
        return false;
    }

    @Override // androidx.camera.core.t3.b
    @l0
    public void t(@o0 t3 t3Var) {
        x.c();
        this.f5595d.t(t3Var);
    }

    void u(int i10) {
        this.f5594c.L(i10);
    }
}