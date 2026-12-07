package androidx.media3.common;

import androidx.media3.common.o4;
import com.google.common.collect.k6;
import java.util.List;

/* JADX INFO: compiled from: BasePlayer.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public abstract class n implements m1 {

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    protected final o4.d f48445f1 = new o4.d();

    protected n() {
    }

    private int G2() {
        int repeatMode = getRepeatMode();
        if (repeatMode == 1) {
            return 0;
        }
        return repeatMode;
    }

    private void H2(int i10) {
        J2(-1, z.f49203b, i10, false);
    }

    private void I2(int i10) {
        J2(s2(), z.f49203b, i10, true);
    }

    private void K2(long j10, int i10) {
        J2(s2(), j10, i10, false);
    }

    private void L2(int i10, int i11) {
        J2(i10, z.f49203b, i11, false);
    }

    private void M2(int i10) {
        int iG1 = G1();
        if (iG1 == -1) {
            H2(i10);
        } else if (iG1 == s2()) {
            I2(i10);
        } else {
            L2(iG1, i10);
        }
    }

    private void N2(long j10, int i10) {
        long jB1 = b1() + j10;
        long jB = b();
        if (jB != z.f49203b) {
            jB1 = Math.min(jB1, jB);
        }
        K2(Math.max(jB1, 0L), i10);
    }

    private void O2(int i10) {
        int iJ1 = j1();
        if (iJ1 == -1) {
            H2(i10);
        } else if (iJ1 == s2()) {
            I2(i10);
        } else {
            L2(iJ1, i10);
        }
    }

    @Override // androidx.media3.common.m1
    public final void D2() {
        N2(-F2(), 11);
    }

    @Override // androidx.media3.common.m1
    public final void E1(z0 z0Var) {
        y2(k6.J(z0Var));
    }

    @Override // androidx.media3.common.m1
    public final void G0(int i10) {
        L2(i10, 10);
    }

    @Override // androidx.media3.common.m1
    public final int G1() {
        o4 o4VarN1 = N1();
        if (o4VarN1.z()) {
            return -1;
        }
        return o4VarN1.l(s2(), G2(), z2());
    }

    @Override // androidx.media3.common.m1
    public final boolean J0() {
        o4 o4VarN1 = N1();
        return !o4VarN1.z() && o4VarN1.x(s2(), this.f48445f1, 0L).f48527h;
    }

    @y5.g
    protected abstract void J2(int i10, long j10, int i11, boolean z10);

    @Override // androidx.media3.common.m1
    public final boolean K1() {
        o4 o4VarN1 = N1();
        return !o4VarN1.z() && o4VarN1.x(s2(), this.f48445f1, 0L).f48528i;
    }

    @Override // androidx.media3.common.m1
    public final boolean M() {
        return true;
    }

    @Override // androidx.media3.common.m1
    public final void Q0(int i10, int i11) {
        if (i10 != i11) {
            x2(i10, i10 + 1, i11);
        }
    }

    @Override // androidx.media3.common.m1
    public final void Q1() {
        if (N1().z() || w()) {
            H2(9);
            return;
        }
        if (Y()) {
            M2(9);
        } else if (c1() && K1()) {
            L2(s2(), 9);
        } else {
            H2(9);
        }
    }

    @Override // androidx.media3.common.m1
    @androidx.annotation.q0
    public final Object S() {
        o4 o4VarN1 = N1();
        if (o4VarN1.z()) {
            return null;
        }
        return o4VarN1.x(s2(), this.f48445f1, 0L).f48523d;
    }

    @Override // androidx.media3.common.m1
    public final void U(z0 z0Var) {
        E(k6.J(z0Var), true);
    }

    @Override // androidx.media3.common.m1
    public final void V() {
        M2(8);
    }

    @Override // androidx.media3.common.m1
    public final void V1(int i10, z0 z0Var) {
        j2(i10, k6.J(z0Var));
    }

    @Override // androidx.media3.common.m1
    public final void W1(int i10, long j10) {
        J2(i10, j10, 10, false);
    }

    @Override // androidx.media3.common.m1
    public final void X0() {
        N2(H0(), 12);
    }

    @Override // androidx.media3.common.m1
    public final boolean Y() {
        return G1() != -1;
    }

    @Override // androidx.media3.common.m1
    public final void a1(List<z0> list) {
        E(list, true);
    }

    @Override // androidx.media3.common.m1
    public final boolean b0(int i10) {
        return X1().c(i10);
    }

    @Override // androidx.media3.common.m1
    public final boolean c1() {
        o4 o4VarN1 = N1();
        return !o4VarN1.z() && o4VarN1.x(s2(), this.f48445f1, 0L).j();
    }

    @Override // androidx.media3.common.m1
    public final boolean d2() {
        return j1() != -1;
    }

    @Override // androidx.media3.common.m1
    public final void f1() {
        O(0, Integer.MAX_VALUE);
    }

    @Override // androidx.media3.common.m1
    @androidx.annotation.q0
    public final z0 h1() {
        o4 o4VarN1 = N1();
        if (o4VarN1.z()) {
            return null;
        }
        return o4VarN1.x(s2(), this.f48445f1, 0L).f48522c;
    }

    @Override // androidx.media3.common.m1
    public final int i1() {
        if (!b0(16)) {
            return 0;
        }
        long jM2 = m2();
        long jB = b();
        if (jM2 == z.f49203b || jB == z.f49203b) {
            return 0;
        }
        if (jB == 0) {
            return 100;
        }
        return androidx.media3.common.util.r1.x(androidx.media3.common.util.r1.Z1(jM2, jB), 0, 100);
    }

    @Override // androidx.media3.common.m1
    public final int j1() {
        o4 o4VarN1 = N1();
        if (o4VarN1.z()) {
            return -1;
        }
        return o4VarN1.u(s2(), G2(), z2());
    }

    @Override // androidx.media3.common.m1
    public final void k(int i10, z0 z0Var) {
        p(i10, i10 + 1, k6.J(z0Var));
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public final boolean k1() {
        return J0();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public final int k2() {
        return j1();
    }

    @Override // androidx.media3.common.m1
    public final boolean l() {
        return getPlaybackState() == 3 && p0() && M1() == 0;
    }

    @Override // androidx.media3.common.m1
    public final void l1() {
        O2(6);
    }

    @Override // androidx.media3.common.m1
    public final void m1() {
        L2(s2(), 4);
    }

    @Override // androidx.media3.common.m1
    public final void n2(z0 z0Var, boolean z10) {
        E(k6.J(z0Var), z10);
    }

    @Override // androidx.media3.common.m1
    public final long o0() {
        o4 o4VarN1 = N1();
        return (o4VarN1.z() || o4VarN1.x(s2(), this.f48445f1, 0L).f48525f == z.f49203b) ? z.f49203b : (androidx.media3.common.util.r1.G0(this.f48445f1.f48526g) - this.f48445f1.f48525f) - h2();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public final boolean p1() {
        return K1();
    }

    @Override // androidx.media3.common.m1
    public final void pause() {
        z1(false);
    }

    @Override // androidx.media3.common.m1
    public final void play() {
        z1(true);
    }

    @Override // androidx.media3.common.m1
    public final void q2(z0 z0Var, long j10) {
        F0(k6.J(z0Var), 0, j10);
    }

    @Override // androidx.media3.common.m1
    public final void r(float f10) {
        c(d().e(f10));
    }

    @Override // androidx.media3.common.m1
    public final z0 s0(int i10) {
        return N1().x(i10, this.f48445f1, 0L).f48522c;
    }

    @Override // androidx.media3.common.m1
    public final void s1(int i10) {
        O(i10, i10 + 1);
    }

    @Override // androidx.media3.common.m1
    public final void seekTo(long j10) {
        K2(j10, 5);
    }

    @Override // androidx.media3.common.m1
    public final int t1() {
        return N1().y();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public final int t2() {
        return G1();
    }

    @Override // androidx.media3.common.m1
    public final long w0() {
        o4 o4VarN1 = N1();
        return o4VarN1.z() ? z.f49203b : androidx.media3.common.util.r1.Q2(o4VarN1.x(s2(), this.f48445f1, 0L).f48532m);
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public final int w1() {
        return s2();
    }

    @Override // androidx.media3.common.m1
    @Deprecated
    public final boolean w2() {
        return c1();
    }

    @Override // androidx.media3.common.m1
    public final void x1() {
        if (N1().z() || w()) {
            H2(7);
            return;
        }
        boolean zD2 = d2();
        if (c1() && !J0()) {
            if (zD2) {
                O2(7);
                return;
            } else {
                H2(7);
                return;
            }
        }
        if (!zD2 || b1() > t0()) {
            K2(0L, 7);
        } else {
            O2(7);
        }
    }

    @Override // androidx.media3.common.m1
    public final void y2(List<z0> list) {
        j2(Integer.MAX_VALUE, list);
    }
}