package androidx.compose.ui.graphics;

import androidx.compose.runtime.a9;
import kotlin.Metadata;

/* JADX INFO: compiled from: GraphicsLayerScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.ui.layout.v2
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0004\"\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0004\"\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0004\"\u0004\b\u0015\u0010\u0006R$\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001c\u0010\"\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0004\"\u0004\b!\u0010\u0006R\u001c\u0010%\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0004\"\u0004\b$\u0010\u0006R\u001c\u0010(\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0004\"\u0004\b'\u0010\u0006R\u001c\u0010+\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0004\"\u0004\b*\u0010\u0006R\u001c\u0010/\u001a\u00020,8&@&X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\u001c\u00105\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068&@&X¦\u000e¢\u0006\u0012\u0012\u0004\b;\u0010<\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010D\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010J\u001a\u00020E2\u0006\u0010?\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR(\u0010P\u001a\u0004\u0018\u00010K2\b\u0010?\u001a\u0004\u0018\u00010K8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010R\u001a\u00020Q2\u0006\u0010R\u001a\u00020Q8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bS\u0010G\"\u0004\bT\u0010IR\u0014\u0010W\u001a\u00020U8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010\u001aø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006XÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/j3;", "Landroidx/compose/ui/unit/e;", "", "C", "()F", "A", "(F)V", "scaleX", "I", "D", "scaleY", "getAlpha", "setAlpha", "alpha", "v", "F", "translationX", "u", "n", "translationY", "f0", "U", "shadowElevation", "Landroidx/compose/ui/graphics/h2;", "ambientShadowColor", "k0", "()J", "m0", "(J)V", "spotShadowColor", "N", "o0", "E", "r", "rotationX", "x", "s", "rotationY", "y", "t", "rotationZ", "p", "q", "cameraDistance", "Landroidx/compose/ui/graphics/s5;", "b8", "D2", "transformOrigin", "Landroidx/compose/ui/graphics/j5;", "w4", "()Landroidx/compose/ui/graphics/j5;", "Y4", "(Landroidx/compose/ui/graphics/j5;)V", "shape", "", "d", "()Z", "Q", "(Z)V", "getClip$annotations", "()V", "clip", "Landroidx/compose/ui/graphics/x4;", "_", "m", "()Landroidx/compose/ui/graphics/x4;", "B", "(Landroidx/compose/ui/graphics/x4;)V", "renderEffect", "Landroidx/compose/ui/graphics/n1;", "h", "()I", "f", "(I)V", "blendMode", "Landroidx/compose/ui/graphics/i2;", "g", "()Landroidx/compose/ui/graphics/i2;", "k", "(Landroidx/compose/ui/graphics/i2;)V", "colorFilter", "Landroidx/compose/ui/graphics/y2;", "compositingStrategy", "V", "K", "Lo0/n;", "e", "size", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface j3 extends androidx.compose.ui.unit.e {

    /* JADX INFO: compiled from: GraphicsLayerScope.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @a9
        @Deprecated
        public static long A(@qd.l j3 j3Var, int i10) {
            return j3.super.F1(i10);
        }

        @Deprecated
        public static long a(@qd.l j3 j3Var) {
            return j3.W7(j3Var);
        }

        @Deprecated
        public static int b(@qd.l j3 j3Var) {
            return j3.super.h();
        }

        public static /* synthetic */ void c() {
        }

        @qd.m
        @Deprecated
        public static i2 d(@qd.l j3 j3Var) {
            j3Var.getClass();
            return null;
        }

        @Deprecated
        public static int e(@qd.l j3 j3Var) {
            return j3.super.V();
        }

        @qd.m
        @Deprecated
        public static x4 f(@qd.l j3 j3Var) {
            j3Var.getClass();
            return null;
        }

        @Deprecated
        public static long g(@qd.l j3 j3Var) {
            return j3.super.e();
        }

        @Deprecated
        public static long h(@qd.l j3 j3Var) {
            return j3.Va(j3Var);
        }

        @a9
        @Deprecated
        public static int i(@qd.l j3 j3Var, long j10) {
            return j3.super.Ha(j10);
        }

        @a9
        @Deprecated
        public static int j(@qd.l j3 j3Var, float f10) {
            return j3.super.f8(f10);
        }

        @Deprecated
        public static void k(@qd.l j3 j3Var, long j10) {
            j3Var.getClass();
        }

        @Deprecated
        public static void l(@qd.l j3 j3Var, int i10) {
            j3Var.getClass();
        }

        @Deprecated
        public static void m(@qd.l j3 j3Var, @qd.m i2 i2Var) {
            j3Var.getClass();
        }

        @Deprecated
        public static void n(@qd.l j3 j3Var, int i10) {
            j3Var.getClass();
        }

        @Deprecated
        public static void o(@qd.l j3 j3Var, @qd.m x4 x4Var) {
            j3Var.getClass();
        }

        @Deprecated
        public static void p(@qd.l j3 j3Var, long j10) {
            j3Var.getClass();
        }

        @a9
        @Deprecated
        public static float q(@qd.l j3 j3Var, long j10) {
            return j3.super.H(j10);
        }

        @a9
        @Deprecated
        public static float r(@qd.l j3 j3Var, float f10) {
            return f10 / j3Var.a();
        }

        @a9
        @Deprecated
        public static float s(@qd.l j3 j3Var, int i10) {
            return j3.super.I4(i10);
        }

        @a9
        @Deprecated
        public static long t(@qd.l j3 j3Var, long j10) {
            return j3.super.O0(j10);
        }

        @a9
        @Deprecated
        public static float u(@qd.l j3 j3Var, long j10) {
            return j3.super.s8(j10);
        }

        @a9
        @Deprecated
        public static float v(@qd.l j3 j3Var, float f10) {
            return j3Var.a() * f10;
        }

        @a9
        @qd.l
        @Deprecated
        public static o0.j w(@qd.l j3 j3Var, @qd.l androidx.compose.ui.unit.l lVar) {
            return j3.super.U4(lVar);
        }

        @a9
        @Deprecated
        public static long x(@qd.l j3 j3Var, long j10) {
            return j3.super.E5(j10);
        }

        @a9
        @Deprecated
        public static long y(@qd.l j3 j3Var, float f10) {
            return j3.super.i0(f10);
        }

        @a9
        @Deprecated
        public static long z(@qd.l j3 j3Var, float f10) {
            return j3.super.I1(f10);
        }
    }

    static /* synthetic */ i2 M5(j3 j3Var) {
        j3Var.getClass();
        return null;
    }

    static long Va(j3 j3Var) {
        j3Var.getClass();
        return k3.b();
    }

    static long W7(j3 j3Var) {
        j3Var.getClass();
        return k3.b();
    }

    static float a6(j3 j3Var, float f10) {
        return j3Var.a() * f10;
    }

    static /* synthetic */ x4 r5(j3 j3Var) {
        j3Var.getClass();
        return null;
    }

    static float y3(j3 j3Var, float f10) {
        return f10 / j3Var.a();
    }

    void A(float f10);

    default void B(@qd.m x4 x4Var) {
    }

    float C();

    void D(float f10);

    void D2(long j10);

    float E();

    void F(float f10);

    float I();

    default void K(int i10) {
    }

    default long N() {
        return k3.b();
    }

    void Q(boolean z10);

    void U(float f10);

    default int V() {
        y2.f33479b.getClass();
        return y2.f33480c;
    }

    void Y4(@qd.l j5 j5Var);

    long b8();

    boolean d();

    default long e() {
        o0.n.f114514b.getClass();
        return o0.n.f114516d;
    }

    default void f(int i10) {
    }

    float f0();

    @qd.m
    default i2 g() {
        return null;
    }

    float getAlpha();

    default int h() {
        n1.f32781b.getClass();
        return n1.f32785f;
    }

    default void k(@qd.m i2 i2Var) {
    }

    default long k0() {
        return k3.b();
    }

    @qd.m
    default x4 m() {
        return null;
    }

    default void m0(long j10) {
    }

    void n(float f10);

    default void o0(long j10) {
    }

    float p();

    void q(float f10);

    void r(float f10);

    void s(float f10);

    void setAlpha(float f10);

    void t(float f10);

    float u();

    float v();

    @qd.l
    j5 w4();

    float x();

    float y();
}