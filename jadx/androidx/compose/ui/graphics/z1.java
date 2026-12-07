package androidx.compose.ui.graphics;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Canvas.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\fH&¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0017\u0010\u0010J\u001f\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0010J\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J9\u0010(\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\f2\b\b\u0002\u0010!\u001a\u00020 H&¢\u0006\u0004\b(\u0010)J!\u0010,\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2\b\b\u0002\u0010!\u001a\u00020 H&¢\u0006\u0004\b,\u0010-J'\u00101\u001a\u00020\u00022\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010\u000bJ7\u00104\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b4\u00105JG\u00108\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\f2\u0006\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b:\u0010\u000bJ7\u0010;\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b;\u00105J'\u0010>\u001a\u00020\u00022\u0006\u0010<\u001a\u00020.2\u0006\u0010=\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b>\u0010?J7\u0010D\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010@\u001a\u00020\f2\u0006\u0010A\u001a\u00020\f2\u0006\u0010C\u001a\u00020B2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\bD\u0010EJO\u0010F\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\f2\u0006\u0010@\u001a\u00020\f2\u0006\u0010A\u001a\u00020\f2\u0006\u0010C\u001a\u00020B2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\bF\u0010GJ7\u0010J\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\f2\u0006\u0010I\u001a\u00020\f2\u0006\u0010C\u001a\u00020B2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\bJ\u0010EJ\u001f\u0010K\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\bK\u0010LJ'\u0010P\u001a\u00020\u00022\u0006\u0010N\u001a\u00020M2\u0006\u0010O\u001a\u00020.2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\bP\u0010QJG\u0010X\u001a\u00020\u00022\u0006\u0010N\u001a\u00020M2\b\b\u0002\u0010S\u001a\u00020R2\b\b\u0002\u0010U\u001a\u00020T2\b\b\u0002\u0010V\u001a\u00020R2\b\b\u0002\u0010W\u001a\u00020T2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\bX\u0010YJ-\u0010^\u001a\u00020\u00022\u0006\u0010[\u001a\u00020Z2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020.0\\2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b^\u0010_J'\u0010a\u001a\u00020\u00022\u0006\u0010[\u001a\u00020Z2\u0006\u0010]\u001a\u00020`2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\ba\u0010bJ'\u0010g\u001a\u00020\u00022\u0006\u0010d\u001a\u00020c2\u0006\u0010f\u001a\u00020e2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020\u0002H&¢\u0006\u0004\bi\u0010\u0004J\u000f\u0010j\u001a\u00020\u0002H&¢\u0006\u0004\bj\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006kÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/z1;", "", "", "I", "()V", "x", "Lo0/j;", "bounds", "Landroidx/compose/ui/graphics/a4;", "paint", "L", "(Lo0/j;Landroidx/compose/ui/graphics/a4;)V", "", "dx", "dy", "c", "(FF)V", "sx", "sy", "s", "degrees", "F", "(F)V", "H", "sxRad", "syRad", "E", "Landroidx/compose/ui/graphics/v3;", "matrix", "J", "([F)V", "rect", "Landroidx/compose/ui/graphics/g2;", "clipOp", "v", "(Lo0/j;I)V", "left", "top", "right", "bottom", "b", "(FFFFI)V", "Landroidx/compose/ui/graphics/d4;", "path", "d", "(Landroidx/compose/ui/graphics/d4;I)V", "Lo0/g;", "p1", "p2", "D", "(JJLandroidx/compose/ui/graphics/a4;)V", "B", "t", "(FFFFLandroidx/compose/ui/graphics/a4;)V", "radiusX", "radiusY", "P", "(FFFFFFLandroidx/compose/ui/graphics/a4;)V", "O", "u", "center", "radius", "M", "(JFLandroidx/compose/ui/graphics/a4;)V", "startAngle", "sweepAngle", "", "useCenter", "o", "(Lo0/j;FFZLandroidx/compose/ui/graphics/a4;)V", "n", "(FFFFFFZLandroidx/compose/ui/graphics/a4;)V", "startAngleRad", "sweepAngleRad", "m", "K", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/a4;)V", "Landroidx/compose/ui/graphics/l3;", "image", "topLeftOffset", "w", "(Landroidx/compose/ui/graphics/l3;JLandroidx/compose/ui/graphics/a4;)V", "Landroidx/compose/ui/unit/r;", "srcOffset", "Landroidx/compose/ui/unit/v;", "srcSize", "dstOffset", "dstSize", "h", "(Landroidx/compose/ui/graphics/l3;JJJJLandroidx/compose/ui/graphics/a4;)V", "Landroidx/compose/ui/graphics/s4;", "pointMode", "", "points", "g", "(ILjava/util/List;Landroidx/compose/ui/graphics/a4;)V", "", "i", "(I[FLandroidx/compose/ui/graphics/a4;)V", "Landroidx/compose/ui/graphics/w5;", "vertices", "Landroidx/compose/ui/graphics/n1;", "blendMode", "k", "(Landroidx/compose/ui/graphics/w5;ILandroidx/compose/ui/graphics/a4;)V", "A", "p", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCanvas.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Canvas.kt\nandroidx/compose/ui/graphics/Canvas\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,537:1\n30#2:538\n80#3:539\n*S KotlinDebug\n*F\n+ 1 Canvas.kt\nandroidx/compose/ui/graphics/Canvas\n*L\n491#1:538\n491#1:539\n*E\n"})
public interface z1 {

    /* JADX INFO: compiled from: Canvas.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static void c(@qd.l z1 z1Var, @qd.l o0.j jVar, int i10) {
            z1.super.v(jVar, i10);
        }

        @Deprecated
        public static void e(@qd.l z1 z1Var, @qd.l o0.j jVar, float f10, float f11, boolean z10, @qd.l a4 a4Var) {
            z1.super.o(jVar, f10, f11, z10, a4Var);
        }

        @Deprecated
        public static void f(@qd.l z1 z1Var, @qd.l o0.j jVar, float f10, float f11, boolean z10, @qd.l a4 a4Var) {
            z1.super.m(jVar, f10, f11, z10, a4Var);
        }

        @Deprecated
        public static void h(@qd.l z1 z1Var, @qd.l o0.j jVar, @qd.l a4 a4Var) {
            z1.super.O(jVar, a4Var);
        }

        @Deprecated
        public static void i(@qd.l z1 z1Var, @qd.l o0.j jVar, @qd.l a4 a4Var) {
            z1.super.B(jVar, a4Var);
        }

        @Deprecated
        public static void k(@qd.l z1 z1Var, float f10, float f11) {
            z1.super.E(f10, f11);
        }
    }

    static void C(z1 z1Var, float f10, float f11, float f12, float f13, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i11 & 16) != 0) {
            g2.f32486b.getClass();
            i10 = g2.f32488d;
        }
        z1Var.b(f10, f11, f12, f13, i10);
    }

    static /* synthetic */ void G(z1 z1Var, float f10, float f11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scale");
        }
        if ((i10 & 2) != 0) {
            f11 = f10;
        }
        z1Var.s(f10, f11);
    }

    static void f(z1 z1Var, o0.j jVar, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            g2.f32486b.getClass();
            i10 = g2.f32488d;
        }
        z1Var.v(jVar, i10);
    }

    static void q(z1 z1Var, l3 l3Var, long j10, long j11, long j12, long j13, a4 a4Var, int i10, Object obj) {
        long j14;
        long j15;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImageRect-HPBpro0");
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            j14 = androidx.compose.ui.unit.r.f37256c;
        } else {
            j14 = j10;
        }
        long height = (i10 & 4) != 0 ? (((long) l3Var.getHeight()) & 4294967295L) | (((long) l3Var.getWidth()) << 32) : j11;
        if ((i10 & 8) != 0) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            j15 = androidx.compose.ui.unit.r.f37256c;
        } else {
            j15 = j12;
        }
        z1Var.h(l3Var, j14, height, j15, (i10 & 16) != 0 ? height : j13, a4Var);
    }

    static void z(z1 z1Var, d4 d4Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            g2.f32486b.getClass();
            i10 = g2.f32488d;
        }
        z1Var.d(d4Var, i10);
    }

    void A();

    default void B(@qd.l o0.j jVar, @qd.l a4 a4Var) {
        t(jVar.t(), jVar.B(), jVar.x(), jVar.j(), a4Var);
    }

    void D(long j10, long j11, @qd.l a4 a4Var);

    default void E(float f10, float f11) {
        H(f10 * 57.29578f, f11 * 57.29578f);
    }

    void F(float f10);

    void H(float f10, float f11);

    void I();

    void J(@qd.l float[] fArr);

    void K(@qd.l d4 d4Var, @qd.l a4 a4Var);

    void L(@qd.l o0.j jVar, @qd.l a4 a4Var);

    void M(long j10, float f10, @qd.l a4 a4Var);

    default void O(@qd.l o0.j jVar, @qd.l a4 a4Var) {
        u(jVar.t(), jVar.B(), jVar.x(), jVar.j(), a4Var);
    }

    void P(float f10, float f11, float f12, float f13, float f14, float f15, @qd.l a4 a4Var);

    void b(float f10, float f11, float f12, float f13, int i10);

    void c(float f10, float f11);

    void d(@qd.l d4 d4Var, int i10);

    void g(int i10, @qd.l List<o0.g> list, @qd.l a4 a4Var);

    void h(@qd.l l3 l3Var, long j10, long j11, long j12, long j13, @qd.l a4 a4Var);

    void i(int i10, @qd.l float[] fArr, @qd.l a4 a4Var);

    void k(@qd.l w5 w5Var, int i10, @qd.l a4 a4Var);

    default void m(@qd.l o0.j jVar, float f10, float f11, boolean z10, @qd.l a4 a4Var) {
        o(jVar, f10 * 57.29578f, f11 * 57.29578f, z10, a4Var);
    }

    void n(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, @qd.l a4 a4Var);

    default void o(@qd.l o0.j jVar, float f10, float f11, boolean z10, @qd.l a4 a4Var) {
        n(jVar.t(), jVar.B(), jVar.x(), jVar.j(), f10, f11, z10, a4Var);
    }

    void p();

    void s(float f10, float f11);

    void t(float f10, float f11, float f12, float f13, @qd.l a4 a4Var);

    void u(float f10, float f11, float f12, float f13, @qd.l a4 a4Var);

    default void v(@qd.l o0.j jVar, int i10) {
        b(jVar.t(), jVar.B(), jVar.x(), jVar.j(), i10);
    }

    void w(@qd.l l3 l3Var, long j10, @qd.l a4 a4Var);

    void x();
}