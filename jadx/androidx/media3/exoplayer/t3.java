package androidx.media3.exoplayer;

import androidx.media3.exoplayer.source.s0;
import java.io.IOException;

/* JADX INFO: compiled from: ForwardingRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class t3 implements h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h5 f53863a;

    public t3(h5 h5Var) {
        this.f53863a = h5Var;
    }

    @Override // androidx.media3.exoplayer.h5
    public void E(int i10, androidx.media3.exoplayer.analytics.j4 j4Var, androidx.media3.common.util.k kVar) {
        this.f53863a.E(i10, j4Var, kVar);
    }

    @Override // androidx.media3.exoplayer.h5
    public void F() {
        this.f53863a.F();
    }

    @Override // androidx.media3.exoplayer.h5
    public void G() {
        this.f53863a.G();
    }

    @Override // androidx.media3.exoplayer.h5
    public void K() throws IOException {
        this.f53863a.K();
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean L(long j10) {
        return this.f53863a.L(j10);
    }

    @Override // androidx.media3.exoplayer.h5
    public long N(long j10, long j11) {
        return this.f53863a.N(j10, j11);
    }

    @Override // androidx.media3.exoplayer.h5
    public void O(androidx.media3.common.o4 o4Var) {
        this.f53863a.O(o4Var);
    }

    @Override // androidx.media3.exoplayer.h5
    public i5 P() {
        return this.f53863a.P();
    }

    @Override // androidx.media3.exoplayer.h5
    public void R(float f10, float f11) throws ExoPlaybackException {
        this.f53863a.R(f10, f11);
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean b() {
        return this.f53863a.b();
    }

    @Override // androidx.media3.exoplayer.h5
    public void e() {
        this.f53863a.e();
    }

    @Override // androidx.media3.exoplayer.h5
    public void f(long j10, long j11) throws ExoPlaybackException {
        this.f53863a.f(j10, j11);
    }

    @Override // androidx.media3.exoplayer.h5
    @androidx.annotation.q0
    public androidx.media3.exoplayer.source.q1 g() {
        return this.f53863a.g();
    }

    @Override // androidx.media3.exoplayer.h5, androidx.media3.exoplayer.i5
    public String getName() {
        return this.f53863a.getName();
    }

    @Override // androidx.media3.exoplayer.h5
    public int getState() {
        return this.f53863a.getState();
    }

    @Override // androidx.media3.exoplayer.h5, androidx.media3.exoplayer.i5
    public int h() {
        return this.f53863a.h();
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean i() {
        return this.f53863a.i();
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean isReady() {
        return this.f53863a.isReady();
    }

    @Override // androidx.media3.exoplayer.h5
    public void k(k5 k5Var, androidx.media3.common.m0[] m0VarArr, androidx.media3.exoplayer.source.q1 q1Var, long j10, boolean z10, boolean z11, long j11, long j12, s0.b bVar) throws ExoPlaybackException {
        this.f53863a.k(k5Var, m0VarArr, q1Var, j10, z10, z11, j11, j12, bVar);
    }

    @Override // androidx.media3.exoplayer.e5.b
    public void o(int i10, @androidx.annotation.q0 Object obj) throws ExoPlaybackException {
        this.f53863a.o(i10, obj);
    }

    @Override // androidx.media3.exoplayer.h5
    public void p(androidx.media3.common.m0[] m0VarArr, androidx.media3.exoplayer.source.q1 q1Var, long j10, long j11, s0.b bVar) throws ExoPlaybackException {
        this.f53863a.p(m0VarArr, q1Var, j10, j11, bVar);
    }

    @Override // androidx.media3.exoplayer.h5
    public void release() {
        this.f53863a.release();
    }

    @Override // androidx.media3.exoplayer.h5
    public void reset() {
        this.f53863a.reset();
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean s() {
        return this.f53863a.s();
    }

    @Override // androidx.media3.exoplayer.h5
    public void start() throws ExoPlaybackException {
        this.f53863a.start();
    }

    @Override // androidx.media3.exoplayer.h5
    public void stop() {
        this.f53863a.stop();
    }

    @Override // androidx.media3.exoplayer.h5
    public void v(long j10, boolean z10) throws ExoPlaybackException {
        this.f53863a.v(j10, z10);
    }

    @Override // androidx.media3.exoplayer.h5
    public long y() {
        return this.f53863a.y();
    }

    @Override // androidx.media3.exoplayer.h5
    @androidx.annotation.q0
    public x3 z() {
        return this.f53863a.z();
    }
}