package androidx.media3.exoplayer.source;

import androidx.media3.common.o4;
import androidx.media3.exoplayer.source.s0;

/* JADX INFO: compiled from: WrappingMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public abstract class g2 extends f<Void> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Void f53214l = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final s0 f53215k;

    protected g2(s0 s0Var) {
        this.f53215k = s0Var;
    }

    @Override // androidx.media3.exoplayer.source.f
    protected int A0(Void r12, int i10) {
        return K0(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.f
    public void B0(Void r12, s0 s0Var, o4 o4Var) {
        M0(o4Var);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        return this.f53215k.D(bVar, bVar2, j10);
    }

    protected final void E0() {
        w0(f53214l);
    }

    protected final void F0() {
        x0(f53214l);
    }

    @androidx.annotation.q0
    protected s0.b G0(s0.b bVar) {
        return bVar;
    }

    @androidx.annotation.q0
    protected final s0.b H0(Void r12, s0.b bVar) {
        return G0(bVar);
    }

    protected long I0(long j10, @androidx.annotation.q0 s0.b bVar) {
        return j10;
    }

    protected final long J0(Void r12, long j10, @androidx.annotation.q0 s0.b bVar) {
        return I0(j10, bVar);
    }

    protected int K0(int i10) {
        return i10;
    }

    protected final int L0(Void r12, int i10) {
        return K0(i10);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void M(androidx.media3.common.z0 z0Var) {
        this.f53215k.M(z0Var);
    }

    protected void M0(o4 o4Var) {
        p0(o4Var);
    }

    protected final void N0(Void r12, s0 s0Var, o4 o4Var) {
        M0(o4Var);
    }

    protected final void O0() {
        C0(f53214l, this.f53215k);
    }

    protected void P0() {
        O0();
    }

    @Override // androidx.media3.exoplayer.source.s0
    public boolean Q() {
        return this.f53215k.Q();
    }

    protected final void Q0() {
        D0(f53214l);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public boolean R(androidx.media3.common.z0 z0Var) {
        return this.f53215k.R(z0Var);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public androidx.media3.common.z0 b() {
        return this.f53215k.b();
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected final void o0(@androidx.annotation.q0 androidx.media3.datasource.m1 m1Var) {
        super.o0(m1Var);
        P0();
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        this.f53215k.r(r0Var);
    }

    @Override // androidx.media3.exoplayer.source.s0
    @androidx.annotation.q0
    public o4 x() {
        return this.f53215k.x();
    }

    @Override // androidx.media3.exoplayer.source.f
    @androidx.annotation.q0
    protected s0.b y0(Void r12, s0.b bVar) {
        return G0(bVar);
    }

    @Override // androidx.media3.exoplayer.source.f
    protected long z0(Void r12, long j10, @androidx.annotation.q0 s0.b bVar) {
        return I0(j10, bVar);
    }
}