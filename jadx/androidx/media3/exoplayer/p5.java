package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.m1;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.e5;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.source.s0;
import java.util.List;

/* JADX INFO: compiled from: SimpleExoPlayer.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
@Deprecated
public class p5 extends androidx.media3.common.n implements ExoPlayer {

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private final v2 f52700g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private final androidx.media3.common.util.p f52701h1;

    @Deprecated
    protected p5(Context context, m5 m5Var, androidx.media3.exoplayer.trackselection.e0 e0Var, s0.a aVar, v3 v3Var, androidx.media3.exoplayer.upstream.d dVar, androidx.media3.exoplayer.analytics.a aVar2, boolean z10, androidx.media3.common.util.k kVar, Looper looper) {
        ExoPlayer.b bVar = new ExoPlayer.b(context, m5Var, aVar, e0Var, v3Var, dVar, aVar2);
        bVar.i0(z10);
        bVar.F(kVar);
        bVar.L(looper);
        this(bVar);
    }

    private void P2() {
        this.f52701h1.c();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void A(c cVar) {
        P2();
        this.f52700g1.A(cVar);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.e0 A0() {
        P2();
        return this.f52700g1.A0();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int A1() {
        P2();
        return this.f52700g1.A1();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void A2(androidx.media3.exoplayer.video.spherical.a aVar) {
        P2();
        this.f52700g1.A2(aVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.common.util.k B() {
        P2();
        return this.f52700g1.B();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void B0(ExoPlayer.a aVar) {
        P2();
        this.f52700g1.B0(aVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @androidx.annotation.q0
    public androidx.media3.common.m0 B1() {
        P2();
        return this.f52700g1.B1();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public void B2(int i10) {
        P2();
        this.f52700g1.B2(i10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.exoplayer.trackselection.e0 C() {
        P2();
        return this.f52700g1.C();
    }

    @Override // androidx.media3.common.m1
    public int C0() {
        P2();
        return this.f52700g1.C0();
    }

    @Override // androidx.media3.common.m1
    public void C1(int i10) {
        P2();
        this.f52700g1.C1(i10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void C2(androidx.media3.exoplayer.source.s0 s0Var) {
        P2();
        this.f52700g1.C2(s0Var);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void D(long j10) {
        P2();
        this.f52700g1.D(j10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void D0(List<androidx.media3.exoplayer.source.s0> list) {
        P2();
        this.f52700g1.D0(list);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void D1(List<androidx.media3.exoplayer.source.s0> list, boolean z10) {
        P2();
        this.f52700g1.D1(list, z10);
    }

    @Override // androidx.media3.common.m1
    public void E(List<androidx.media3.common.z0> list, boolean z10) {
        P2();
        this.f52700g1.E(list, z10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public void E0(androidx.media3.exoplayer.source.s0 s0Var) {
        P2();
        this.f52700g1.E0(s0Var);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.f1 E2() {
        P2();
        return this.f52700g1.E2();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void F(@androidx.annotation.q0 o5 o5Var) {
        P2();
        this.f52700g1.F(o5Var);
    }

    @Override // androidx.media3.common.m1
    public void F0(List<androidx.media3.common.z0> list, int i10, long j10) {
        P2();
        this.f52700g1.F0(list, i10, j10);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.text.e F1() {
        P2();
        return this.f52700g1.F1();
    }

    @Override // androidx.media3.common.m1
    public long F2() {
        P2();
        return this.f52700g1.F2();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void G(androidx.media3.exoplayer.source.s0 s0Var, boolean z10) {
        P2();
        this.f52700g1.G(s0Var, z10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void H(ExoPlayer.a aVar) {
        P2();
        this.f52700g1.H(aVar);
    }

    @Override // androidx.media3.common.m1
    public long H0() {
        P2();
        return this.f52700g1.H0();
    }

    @Override // androidx.media3.common.m1
    public void H1(m1.g gVar) {
        P2();
        this.f52700g1.H1(gVar);
    }

    @Override // androidx.media3.common.m1
    public void I(int i10) {
        P2();
        this.f52700g1.I(i10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @androidx.annotation.q0
    public e I0() {
        P2();
        return this.f52700g1.I0();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void I1(boolean z10) {
        P2();
        this.f52700g1.I1(z10);
    }

    @Override // androidx.media3.common.m1
    public void J(@androidx.annotation.q0 SurfaceView surfaceView) {
        P2();
        this.f52700g1.J(surfaceView);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void J1(int i10) {
        P2();
        this.f52700g1.J1(i10);
    }

    @Override // androidx.media3.common.n
    protected void J2(int i10, long j10, int i11, boolean z10) {
        P2();
        this.f52700g1.J2(i10, j10, i11, z10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void K(androidx.media3.exoplayer.source.s0 s0Var, long j10) {
        P2();
        this.f52700g1.K(s0Var, j10);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.f1 K0() {
        P2();
        return this.f52700g1.K0();
    }

    @Override // androidx.media3.common.m1
    public void L(androidx.media3.common.f1 f1Var) {
        P2();
        this.f52700g1.L(f1Var);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public void L0(androidx.media3.exoplayer.source.s0 s0Var, boolean z10, boolean z11) {
        P2();
        this.f52700g1.L0(s0Var, z10, z11);
    }

    @Override // androidx.media3.common.m1
    public void L1(m1.g gVar) {
        P2();
        this.f52700g1.L1(gVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void M0(n5 n5Var) {
        P2();
        this.f52700g1.M0(n5Var);
    }

    @Override // androidx.media3.common.m1
    public int M1() {
        P2();
        return this.f52700g1.M1();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void N(c cVar) {
        P2();
        this.f52700g1.N(cVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void N0(@androidx.annotation.q0 PriorityTaskManager priorityTaskManager) {
        P2();
        this.f52700g1.N0(priorityTaskManager);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.o4 N1() {
        P2();
        return this.f52700g1.N1();
    }

    @Override // androidx.media3.common.m1
    public void O(int i10, int i11) {
        P2();
        this.f52700g1.O(i10, i11);
    }

    @Override // androidx.media3.common.m1
    public void O0(androidx.media3.common.t4 t4Var) {
        P2();
        this.f52700g1.O0(t4Var);
    }

    @Override // androidx.media3.common.m1
    public Looper O1() {
        P2();
        return this.f52700g1.O1();
    }

    @Override // androidx.media3.common.m1
    public void P(@androidx.annotation.q0 SurfaceHolder surfaceHolder) {
        P2();
        this.f52700g1.P(surfaceHolder);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public o5 P0() {
        P2();
        return this.f52700g1.P0();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void P1(androidx.media3.exoplayer.analytics.b bVar) {
        P2();
        this.f52700g1.P1(bVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public n5 Q() {
        P2();
        return this.f52700g1.Q();
    }

    void Q2(boolean z10) {
        P2();
        this.f52700g1.R4(z10);
    }

    @Override // androidx.media3.common.m1
    public void R() {
        P2();
        this.f52700g1.R();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.exoplayer.analytics.a R0() {
        P2();
        return this.f52700g1.R0();
    }

    @Override // androidx.media3.common.m1
    public void R1(@androidx.annotation.q0 TextureView textureView) {
        P2();
        this.f52700g1.R1(textureView);
    }

    @Override // androidx.media3.common.m1
    public boolean S0() {
        P2();
        return this.f52700g1.S0();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public androidx.media3.exoplayer.trackselection.c0 S1() {
        P2();
        return this.f52700g1.S1();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void T(androidx.media3.exoplayer.analytics.b bVar) {
        P2();
        this.f52700g1.T(bVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void T0(androidx.media3.exoplayer.video.spherical.a aVar) {
        P2();
        this.f52700g1.T0(aVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int T1(int i10) {
        P2();
        return this.f52700g1.T1(i10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int U0() {
        P2();
        return this.f52700g1.U0();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean U1() {
        P2();
        return this.f52700g1.U1();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean V0() {
        P2();
        return this.f52700g1.V0();
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.x4 W() {
        P2();
        return this.f52700g1.W();
    }

    @Override // androidx.media3.common.m1
    public long W0() {
        P2();
        return this.f52700g1.W0();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void X(@androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo) {
        P2();
        this.f52700g1.X(audioDeviceInfo);
    }

    @Override // androidx.media3.common.m1
    public m1.c X1() {
        P2();
        return this.f52700g1.X1();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @androidx.annotation.q0
    public e Y0() {
        P2();
        return this.f52700g1.Y0();
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.b5 Y1() {
        P2();
        return this.f52700g1.Y1();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void Z(long j10) {
        P2();
        this.f52700g1.Z(j10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void Z0(int i10) {
        P2();
        this.f52700g1.Z0(i10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void Z1(long j10) {
        P2();
        this.f52700g1.Z1(j10);
    }

    @Override // androidx.media3.common.m1
    public boolean a() {
        P2();
        return this.f52700g1.a();
    }

    @Override // androidx.media3.common.m1
    public int a0() {
        P2();
        return this.f52700g1.a0();
    }

    @Override // androidx.media3.common.m1
    public float a2() {
        P2();
        return this.f52700g1.a2();
    }

    @Override // androidx.media3.common.m1
    public long b() {
        P2();
        return this.f52700g1.b();
    }

    @Override // androidx.media3.common.m1
    public long b1() {
        P2();
        return this.f52700g1.b1();
    }

    @Override // androidx.media3.common.m1
    public void b2(int i10, int i11) {
        P2();
        this.f52700g1.b2(i10, i11);
    }

    @Override // androidx.media3.common.m1
    public void c(androidx.media3.common.l1 l1Var) {
        P2();
        this.f52700g1.c(l1Var);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void c0(boolean z10) {
        P2();
        this.f52700g1.c0(z10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void c2(d dVar, List<String> list) {
        P2();
        this.f52700g1.c2(dVar, list);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.l1 d() {
        P2();
        return this.f52700g1.d();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public void d0(boolean z10) {
        P2();
        this.f52700g1.d0(z10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void d1(d dVar) {
        P2();
        this.f52700g1.d1(dVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void e0(List<androidx.media3.exoplayer.source.s0> list, int i10, long j10) {
        P2();
        this.f52700g1.e0(list, i10, j10);
    }

    @Override // androidx.media3.common.m1
    public void e1(boolean z10, int i10) {
        P2();
        this.f52700g1.e1(z10, i10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public h5 e2(int i10) {
        P2();
        return this.f52700g1.e2(i10);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.h f() {
        P2();
        return this.f52700g1.f();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public androidx.media3.exoplayer.source.f2 f0() {
        P2();
        return this.f52700g1.f0();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public ExoPlayer.c f2() {
        P2();
        return this.f52700g1.f2();
    }

    @Override // androidx.media3.common.m1
    public void g(float f10) {
        P2();
        this.f52700g1.g(f10);
    }

    @Override // androidx.media3.common.m1
    public void g0() {
        P2();
        this.f52700g1.g0();
    }

    @Override // androidx.media3.common.m1
    public void g1(@androidx.annotation.q0 Surface surface) {
        P2();
        this.f52700g1.g1(surface);
    }

    @Override // androidx.media3.common.m1
    public void g2() {
        P2();
        this.f52700g1.g2();
    }

    @Override // androidx.media3.common.m1
    public int getPlaybackState() {
        P2();
        return this.f52700g1.getPlaybackState();
    }

    @Override // androidx.media3.common.m1
    public int getRepeatMode() {
        P2();
        return this.f52700g1.getRepeatMode();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void h(androidx.media3.exoplayer.video.u uVar) {
        P2();
        this.f52700g1.h(uVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean h0() {
        return this.f52700g1.h0();
    }

    @Override // androidx.media3.common.m1
    public long h2() {
        P2();
        return this.f52700g1.h2();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void i(int i10) {
        P2();
        this.f52700g1.i(i10);
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public void i0() {
        P2();
        this.f52700g1.i0();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @androidx.annotation.q0
    public androidx.media3.common.m0 i2() {
        P2();
        return this.f52700g1.i2();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isScrubbingModeEnabled() {
        P2();
        return this.f52700g1.isScrubbingModeEnabled();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void j(int i10) {
        P2();
        this.f52700g1.j(i10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void j0(d dVar, List<String> list) {
        P2();
        this.f52700g1.j0(dVar, list);
    }

    @Override // androidx.media3.common.m1
    public void j2(int i10, List<androidx.media3.common.z0> list) {
        P2();
        this.f52700g1.j2(i10, list);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.t4 k0() {
        P2();
        return this.f52700g1.k0();
    }

    @Override // androidx.media3.common.m1
    public void l0(@androidx.annotation.q0 SurfaceHolder surfaceHolder) {
        P2();
        this.f52700g1.l0(surfaceHolder);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void l2(int i10, androidx.media3.exoplayer.source.s0 s0Var) {
        P2();
        this.f52700g1.l2(i10, s0Var);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean m() {
        P2();
        return this.f52700g1.m();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void m0() {
        P2();
        this.f52700g1.m0();
    }

    @Override // androidx.media3.common.m1
    public long m2() {
        P2();
        return this.f52700g1.m2();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void n(androidx.media3.common.m mVar) {
        P2();
        this.f52700g1.n(mVar);
    }

    @Override // androidx.media3.common.m1
    public int n0() {
        P2();
        return this.f52700g1.n0();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public void n1() {
        P2();
        this.f52700g1.n1();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void o(int i10) {
        P2();
        this.f52700g1.o(i10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void o1(boolean z10) {
        P2();
        this.f52700g1.o1(z10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void o2(androidx.media3.exoplayer.source.s0 s0Var) {
        P2();
        this.f52700g1.o2(s0Var);
    }

    @Override // androidx.media3.common.m1
    public void p(int i10, int i11, List<androidx.media3.common.z0> list) {
        P2();
        this.f52700g1.p(i10, i11, list);
    }

    @Override // androidx.media3.common.m1
    public boolean p0() {
        P2();
        return this.f52700g1.p0();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void p2(androidx.media3.exoplayer.video.u uVar) {
        P2();
        this.f52700g1.p2(uVar);
    }

    @Override // androidx.media3.common.m1
    public void prepare() {
        P2();
        this.f52700g1.prepare();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void q(List<androidx.media3.common.f0> list) {
        P2();
        this.f52700g1.q(list);
    }

    @Override // androidx.media3.common.m1
    public void q0(boolean z10) {
        P2();
        this.f52700g1.q0(z10);
    }

    @Override // androidx.media3.common.m1
    public androidx.media3.common.util.v0 q1() {
        P2();
        return this.f52700g1.q1();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int r0() {
        P2();
        return this.f52700g1.r0();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void r1(ExoPlayer.c cVar) {
        P2();
        this.f52700g1.r1(cVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public Looper r2() {
        P2();
        return this.f52700g1.r2();
    }

    @Override // androidx.media3.common.m1
    public void release() {
        P2();
        this.f52700g1.release();
    }

    @Override // androidx.media3.common.m1
    public int s() {
        P2();
        return this.f52700g1.s();
    }

    @Override // androidx.media3.common.m1
    public int s2() {
        P2();
        return this.f52700g1.s2();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setImageOutput(@androidx.annotation.q0 ImageOutput imageOutput) {
        P2();
        this.f52700g1.setImageOutput(imageOutput);
    }

    @Override // androidx.media3.common.m1
    public void setRepeatMode(int i10) {
        P2();
        this.f52700g1.setRepeatMode(i10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setScrubbingModeEnabled(boolean z10) {
        P2();
        this.f52700g1.setScrubbingModeEnabled(z10);
    }

    @Override // androidx.media3.common.m1
    public void stop() {
        P2();
        this.f52700g1.stop();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void t(boolean z10) {
        P2();
        this.f52700g1.t(z10);
    }

    @Override // androidx.media3.common.m1
    public long t0() {
        P2();
        return this.f52700g1.t0();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean u() {
        P2();
        return this.f52700g1.u();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void u0(int i10, List<androidx.media3.exoplayer.source.s0> list) {
        P2();
        this.f52700g1.u0(i10, list);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void u1(d dVar) {
        P2();
        this.f52700g1.u1(dVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void u2(int i10) {
        P2();
        this.f52700g1.u2(i10);
    }

    @Override // androidx.media3.common.m1
    public void v(@androidx.annotation.q0 Surface surface) {
        P2();
        this.f52700g1.v(surface);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public h5 v0(int i10) {
        P2();
        return this.f52700g1.v0(i10);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void v1(List<androidx.media3.exoplayer.source.s0> list) {
        P2();
        this.f52700g1.v1(list);
    }

    @Override // androidx.media3.common.m1
    public void v2(@androidx.annotation.q0 SurfaceView surfaceView) {
        P2();
        this.f52700g1.v2(surfaceView);
    }

    @Override // androidx.media3.common.m1
    public boolean w() {
        P2();
        return this.f52700g1.w();
    }

    @Override // androidx.media3.common.m1
    public long x() {
        P2();
        return this.f52700g1.x();
    }

    @Override // androidx.media3.common.m1
    public int x0() {
        P2();
        return this.f52700g1.x0();
    }

    @Override // androidx.media3.common.m1
    public void x2(int i10, int i11, int i12) {
        P2();
        this.f52700g1.x2(i10, i11, i12);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.exoplayer.source.s1 y() {
        P2();
        return this.f52700g1.y();
    }

    @Override // androidx.media3.common.m1
    public void y0(@androidx.annotation.q0 TextureView textureView) {
        P2();
        this.f52700g1.y0(textureView);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public e5 y1(e5.b bVar) {
        P2();
        return this.f52700g1.y1(bVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void z(androidx.media3.exoplayer.source.s1 s1Var) {
        P2();
        this.f52700g1.z(s1Var);
    }

    @Override // androidx.media3.common.m1
    public void z0(androidx.media3.common.h hVar, boolean z10) {
        P2();
        this.f52700g1.z0(hVar, z10);
    }

    @Override // androidx.media3.common.m1
    public void z1(boolean z10) {
        P2();
        this.f52700g1.z1(z10);
    }

    @Override // androidx.media3.common.m1
    public boolean z2() {
        P2();
        return this.f52700g1.z2();
    }

    /* JADX INFO: compiled from: SimpleExoPlayer.java */
    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ExoPlayer.b f52702a;

        @Deprecated
        public a(Context context) {
            this.f52702a = new ExoPlayer.b(context);
        }

        @Deprecated
        public p5 b() {
            return this.f52702a.x();
        }

        @Deprecated
        @y5.a
        public a c(long j10) {
            this.f52702a.A(j10);
            return this;
        }

        @Deprecated
        @y5.a
        public a d(androidx.media3.exoplayer.analytics.a aVar) {
            this.f52702a.B(aVar);
            return this;
        }

        @Deprecated
        @y5.a
        public a e(androidx.media3.common.h hVar, boolean z10) {
            this.f52702a.C(hVar, z10);
            return this;
        }

        @Deprecated
        @y5.a
        public a f(androidx.media3.exoplayer.upstream.d dVar) {
            this.f52702a.E(dVar);
            return this;
        }

        @androidx.annotation.m1
        @Deprecated
        @y5.a
        public a g(androidx.media3.common.util.k kVar) {
            this.f52702a.F(kVar);
            return this;
        }

        @Deprecated
        @y5.a
        public a h(long j10) {
            this.f52702a.G(j10);
            return this;
        }

        @Deprecated
        @y5.a
        public a i(boolean z10) {
            this.f52702a.I(z10);
            return this;
        }

        @Deprecated
        @y5.a
        public a j(u3 u3Var) {
            this.f52702a.J(u3Var);
            return this;
        }

        @Deprecated
        @y5.a
        public a k(v3 v3Var) {
            this.f52702a.K(v3Var);
            return this;
        }

        @Deprecated
        @y5.a
        public a l(Looper looper) {
            this.f52702a.L(looper);
            return this;
        }

        @Deprecated
        @y5.a
        public a m(s0.a aVar) {
            this.f52702a.N(aVar);
            return this;
        }

        @Deprecated
        @y5.a
        public a n(boolean z10) {
            this.f52702a.P(z10);
            return this;
        }

        @Deprecated
        @y5.a
        public a o(@androidx.annotation.q0 PriorityTaskManager priorityTaskManager) {
            this.f52702a.T(priorityTaskManager);
            return this;
        }

        @Deprecated
        @y5.a
        public a p(long j10) {
            this.f52702a.U(j10);
            return this;
        }

        @Deprecated
        @y5.a
        public a q(@androidx.annotation.g0(from = 1) long j10) {
            this.f52702a.X(j10);
            return this;
        }

        @Deprecated
        @y5.a
        public a r(@androidx.annotation.g0(from = 1) long j10) {
            this.f52702a.Y(j10);
            return this;
        }

        @Deprecated
        @y5.a
        public a s(o5 o5Var) {
            this.f52702a.Z(o5Var);
            return this;
        }

        @Deprecated
        @y5.a
        public a t(boolean z10) {
            this.f52702a.a0(z10);
            return this;
        }

        @Deprecated
        @y5.a
        public a u(androidx.media3.exoplayer.trackselection.e0 e0Var) {
            this.f52702a.h0(e0Var);
            return this;
        }

        @Deprecated
        @y5.a
        public a v(boolean z10) {
            this.f52702a.i0(z10);
            return this;
        }

        @Deprecated
        @y5.a
        public a w(int i10) {
            this.f52702a.k0(i10);
            return this;
        }

        @Deprecated
        @y5.a
        public a x(int i10) {
            this.f52702a.l0(i10);
            return this;
        }

        @Deprecated
        @y5.a
        public a y(int i10) {
            this.f52702a.m0(i10);
            return this;
        }

        @Deprecated
        public a(Context context, m5 m5Var) {
            this.f52702a = new ExoPlayer.b(context, m5Var);
        }

        @Deprecated
        public a(Context context, androidx.media3.extractor.x xVar) {
            this.f52702a = new ExoPlayer.b(context, new androidx.media3.exoplayer.source.o(context, xVar));
        }

        @Deprecated
        public a(Context context, m5 m5Var, androidx.media3.extractor.x xVar) {
            this.f52702a = new ExoPlayer.b(context, m5Var, new androidx.media3.exoplayer.source.o(context, xVar));
        }

        @Deprecated
        public a(Context context, m5 m5Var, androidx.media3.exoplayer.trackselection.e0 e0Var, s0.a aVar, v3 v3Var, androidx.media3.exoplayer.upstream.d dVar, androidx.media3.exoplayer.analytics.a aVar2) {
            this.f52702a = new ExoPlayer.b(context, m5Var, aVar, e0Var, v3Var, dVar, aVar2);
        }
    }

    @Override // androidx.media3.common.m1
    @androidx.annotation.q0
    public ExoPlaybackException e() {
        P2();
        return this.f52700g1.e();
    }

    protected p5(a aVar) {
        this(aVar.f52702a);
    }

    p5(ExoPlayer.b bVar) {
        androidx.media3.common.util.p pVar = new androidx.media3.common.util.p();
        this.f52701h1 = pVar;
        try {
            this.f52700g1 = new v2(bVar, this);
            pVar.g();
        } catch (Throwable th) {
            this.f52701h1.g();
            throw th;
        }
    }
}