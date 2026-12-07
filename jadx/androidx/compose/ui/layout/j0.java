package androidx.compose.ui.layout;

import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: LayoutCoordinates.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0005J\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u0010H&¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH¦\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0016\u0010.\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0016\u00100\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010-R\u0014\u00103\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u001a\u00107\u001a\u00020\u00108VX\u0096\u0004¢\u0006\f\u0012\u0004\b5\u00106\u001a\u0004\b4\u00102ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00068À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/j0;", "", "Lo0/g;", "relativeToScreen", "o", "(J)J", "relativeToLocal", "G", "relativeToWindow", "C0", "b0", "j0", "sourceCoordinates", "relativeToSource", "w0", "(Landroidx/compose/ui/layout/j0;J)J", "", "includeMotionFrameOfReference", "S", "(Landroidx/compose/ui/layout/j0;JZ)J", "clipBounds", "Lo0/j;", "c0", "(Landroidx/compose/ui/layout/j0;Z)Lo0/j;", "Landroidx/compose/ui/graphics/v3;", "matrix", "", "E0", "(Landroidx/compose/ui/layout/j0;[F)V", "Q0", "([F)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "L", "(Landroidx/compose/ui/layout/a;)I", "Landroidx/compose/ui/unit/v;", "b", "()J", "size", "", "a1", "()Ljava/util/Set;", "providedAlignmentLines", "h0", "()Landroidx/compose/ui/layout/j0;", "parentLayoutCoordinates", "x0", "parentCoordinates", "z", "()Z", "isAttached", "P", "getIntroducesMotionFrameOfReference$annotations", "()V", "introducesMotionFrameOfReference", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface j0 {

    /* JADX INFO: compiled from: LayoutCoordinates.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l j0 j0Var) {
            j0Var.getClass();
            return false;
        }

        public static /* synthetic */ void b() {
        }

        @Deprecated
        public static long d(@qd.l j0 j0Var, @qd.l j0 j0Var2, long j10, boolean z10) {
            j0.M(j0Var, j0Var2, j10, z10);
            throw null;
        }

        @Deprecated
        public static long f(@qd.l j0 j0Var, long j10) {
            return j0.super.G(j10);
        }

        @Deprecated
        public static long g(@qd.l j0 j0Var, long j10) {
            return j0.super.o(j10);
        }

        @Deprecated
        public static void h(@qd.l j0 j0Var, @qd.l j0 j0Var2, @qd.l float[] fArr) {
            j0.super.E0(j0Var2, fArr);
        }

        @Deprecated
        public static void i(@qd.l j0 j0Var, @qd.l float[] fArr) {
            j0.L0(j0Var, fArr);
            throw null;
        }
    }

    static long F0(j0 j0Var, j0 j0Var2, long j10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: localPositionOf-S_NoaFU");
        }
        if ((i10 & 2) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114491c;
        }
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return j0Var.S(j0Var2, j10, z10);
    }

    static /* synthetic */ void L0(j0 j0Var, float[] fArr) {
        super.Q0(fArr);
        throw null;
    }

    static /* synthetic */ long M(j0 j0Var, j0 j0Var2, long j10, boolean z10) {
        super.S(j0Var2, j10, z10);
        throw null;
    }

    static /* synthetic */ o0.j T(j0 j0Var, j0 j0Var2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: localBoundingBoxOf");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return j0Var.c0(j0Var2, z10);
    }

    static /* synthetic */ boolean f1(j0 j0Var) {
        j0Var.getClass();
        return false;
    }

    long C0(long j10);

    default void E0(@qd.l j0 j0Var, @qd.l float[] fArr) {
        u0.a.l("transformFrom is not implemented on this LayoutCoordinates");
    }

    default long G(long j10) {
        o0.g.f114490b.getClass();
        return o0.g.f114493e;
    }

    int L(@qd.l androidx.compose.ui.layout.a aVar);

    default boolean P() {
        return false;
    }

    default void Q0(@qd.l float[] fArr) {
        throw new UnsupportedOperationException("transformToScreen is not implemented on this LayoutCoordinates");
    }

    default long S(@qd.l j0 j0Var, long j10, boolean z10) {
        throw new UnsupportedOperationException("localPositionOf is not implemented on this LayoutCoordinates");
    }

    @qd.l
    Set<androidx.compose.ui.layout.a> a1();

    long b();

    long b0(long j10);

    @qd.l
    o0.j c0(@qd.l j0 j0Var, boolean z10);

    @qd.m
    j0 h0();

    long j0(long j10);

    default long o(long j10) {
        o0.g.f114490b.getClass();
        return o0.g.f114493e;
    }

    long w0(@qd.l j0 j0Var, long j10);

    @qd.m
    j0 x0();

    boolean z();
}