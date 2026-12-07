package androidx.media3.exoplayer;

import androidx.media3.exoplayer.source.s0;
import java.io.IOException;

/* JADX INFO: compiled from: NoSampleRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public abstract class b5 implements h5, i5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k5 f51265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f51266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f51267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.exoplayer.source.q1 f51268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f51269e;

    @Override // androidx.media3.exoplayer.h5
    public final void E(int i10, androidx.media3.exoplayer.analytics.j4 j4Var, androidx.media3.common.util.k kVar) {
        this.f51266b = i10;
    }

    @Override // androidx.media3.exoplayer.h5
    public final void G() {
        this.f51269e = true;
    }

    @Override // androidx.media3.exoplayer.h5
    public final void K() throws IOException {
    }

    protected void M() {
    }

    @Override // androidx.media3.exoplayer.h5
    public void O(androidx.media3.common.o4 o4Var) {
    }

    @Override // androidx.media3.exoplayer.h5
    public final i5 P() {
        return this;
    }

    @Override // androidx.media3.exoplayer.i5
    public int S() throws ExoPlaybackException {
        return 0;
    }

    protected void T() throws ExoPlaybackException {
    }

    protected void U() {
    }

    @Override // androidx.media3.exoplayer.i5
    public int a(androidx.media3.common.m0 m0Var) throws ExoPlaybackException {
        return i5.l(0, 0, 0, 0);
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean b() {
        return true;
    }

    @androidx.annotation.q0
    protected final k5 c() {
        return this.f51265a;
    }

    protected final int d() {
        return this.f51266b;
    }

    @Override // androidx.media3.exoplayer.h5
    public final void e() {
        com.google.common.base.j0.g0(this.f51267c == 1);
        this.f51267c = 0;
        this.f51268d = null;
        this.f51269e = false;
    }

    @Override // androidx.media3.exoplayer.h5
    @androidx.annotation.q0
    public final androidx.media3.exoplayer.source.q1 g() {
        return this.f51268d;
    }

    @Override // androidx.media3.exoplayer.h5
    public final int getState() {
        return this.f51267c;
    }

    @Override // androidx.media3.exoplayer.h5, androidx.media3.exoplayer.i5
    public final int h() {
        return -2;
    }

    @Override // androidx.media3.exoplayer.h5
    public final boolean i() {
        return true;
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean isReady() {
        return true;
    }

    protected void j() {
    }

    @Override // androidx.media3.exoplayer.h5
    public final void k(k5 k5Var, androidx.media3.common.m0[] m0VarArr, androidx.media3.exoplayer.source.q1 q1Var, long j10, boolean z10, boolean z11, long j11, long j12, s0.b bVar) throws ExoPlaybackException {
        com.google.common.base.j0.g0(this.f51267c == 0);
        this.f51265a = k5Var;
        this.f51267c = 1;
        p(m0VarArr, q1Var, j11, j12, bVar);
    }

    protected void n(boolean z10) throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.e5.b
    public void o(int i10, @androidx.annotation.q0 Object obj) throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.h5
    public final void p(androidx.media3.common.m0[] m0VarArr, androidx.media3.exoplayer.source.q1 q1Var, long j10, long j11, s0.b bVar) throws ExoPlaybackException {
        com.google.common.base.j0.g0(!this.f51269e);
        this.f51268d = q1Var;
    }

    protected void r(long j10, boolean z10, boolean z11) throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.h5
    public final void reset() {
        com.google.common.base.j0.g0(this.f51267c == 0);
    }

    @Override // androidx.media3.exoplayer.h5
    public final boolean s() {
        return this.f51269e;
    }

    @Override // androidx.media3.exoplayer.h5
    public final void start() throws ExoPlaybackException {
        com.google.common.base.j0.g0(this.f51267c == 1);
        this.f51267c = 2;
    }

    @Override // androidx.media3.exoplayer.h5
    public final void stop() {
        com.google.common.base.j0.g0(this.f51267c == 2);
        this.f51267c = 1;
    }

    @Override // androidx.media3.exoplayer.h5
    public final void v(long j10, boolean z10) throws ExoPlaybackException {
        this.f51269e = false;
    }

    protected void x(long j10) throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.h5
    public long y() {
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.h5
    @androidx.annotation.q0
    public x3 z() {
        return null;
    }
}