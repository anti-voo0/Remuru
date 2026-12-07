package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.unit.v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AspectRatio.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ#\u0010\u0018\u001a\u00020\u0017*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001e\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ#\u0010\"\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\"\u0010\u001fJ#\u0010#\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b#\u0010\u001fR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Landroidx/compose/foundation/layout/x;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "", "aspectRatio", "", "matchHeightConstraintsFirst", "<init>", "(FZ)V", "Landroidx/compose/ui/unit/c;", "Landroidx/compose/ui/unit/v;", "hc", "(J)J", "enforceConstraints", "oc", "(JZ)J", "nc", "qc", "pc", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "Y", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "b0", "width", "q0", "j0", "p", "F", "ic", "()F", "lc", "(F)V", "q", "Z", "jc", "()Z", "mc", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAspectRatio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,240:1\n54#2:241\n59#2:243\n85#3:242\n90#3:244\n80#3:252\n80#3:255\n80#3:258\n80#3:261\n27#4:245\n27#4:246\n27#4:247\n27#4:248\n27#4:250\n27#4:253\n27#4:256\n27#4:259\n1#5:249\n30#6:251\n30#6:254\n30#6:257\n30#6:260\n*S KotlinDebug\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioNode\n*L\n115#1:241\n115#1:243\n115#1:242\n115#1:244\n192#1:252\n205#1:255\n217#1:258\n228#1:261\n128#1:245\n138#1:246\n148#1:247\n158#1:248\n189#1:250\n202#1:253\n214#1:256\n225#1:259\n192#1:251\n205#1:254\n217#1:257\n228#1:260\n*E\n"})
final class x extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f10646p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10647q;

    public x(float f10, boolean z10) {
        this.f10646p = f10;
        this.f10647q = z10;
    }

    private final long hc(long j10) {
        if (this.f10647q) {
            long jNc = nc(j10, true);
            v.a aVar = androidx.compose.ui.unit.v.f37266b;
            if (!androidx.compose.foundation.h.a(aVar, jNc)) {
                return jNc;
            }
            long jOc = oc(j10, true);
            if (!androidx.compose.foundation.h.a(aVar, jOc)) {
                return jOc;
            }
            long jPc = pc(j10, true);
            if (!androidx.compose.foundation.h.a(aVar, jPc)) {
                return jPc;
            }
            long jQc = qc(j10, true);
            if (!androidx.compose.foundation.h.a(aVar, jQc)) {
                return jQc;
            }
            long jNc2 = nc(j10, false);
            if (!androidx.compose.foundation.h.a(aVar, jNc2)) {
                return jNc2;
            }
            long jOc2 = oc(j10, false);
            if (!androidx.compose.foundation.h.a(aVar, jOc2)) {
                return jOc2;
            }
            long jPc2 = pc(j10, false);
            if (!androidx.compose.foundation.h.a(aVar, jPc2)) {
                return jPc2;
            }
            long jQc2 = qc(j10, false);
            if (!androidx.compose.foundation.h.a(aVar, jQc2)) {
                return jQc2;
            }
        } else {
            long jOc3 = oc(j10, true);
            v.a aVar2 = androidx.compose.ui.unit.v.f37266b;
            if (!androidx.compose.foundation.h.a(aVar2, jOc3)) {
                return jOc3;
            }
            long jNc3 = nc(j10, true);
            if (!androidx.compose.foundation.h.a(aVar2, jNc3)) {
                return jNc3;
            }
            long jQc3 = qc(j10, true);
            if (!androidx.compose.foundation.h.a(aVar2, jQc3)) {
                return jQc3;
            }
            long jPc3 = pc(j10, true);
            if (!androidx.compose.foundation.h.a(aVar2, jPc3)) {
                return jPc3;
            }
            long jOc4 = oc(j10, false);
            if (!androidx.compose.foundation.h.a(aVar2, jOc4)) {
                return jOc4;
            }
            long jNc4 = nc(j10, false);
            if (!androidx.compose.foundation.h.a(aVar2, jNc4)) {
                return jNc4;
            }
            long jQc4 = qc(j10, false);
            if (!androidx.compose.foundation.h.a(aVar2, jQc4)) {
                return jQc4;
            }
            long jPc4 = pc(j10, false);
            if (!androidx.compose.foundation.h.a(aVar2, jPc4)) {
                return jPc4;
            }
        }
        androidx.compose.ui.unit.v.f37266b.getClass();
        return androidx.compose.ui.unit.v.f37267c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit kc(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.e0(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    private final long nc(long j10, boolean z10) {
        int iRound;
        int iO = androidx.compose.ui.unit.c.o(j10);
        if (iO != Integer.MAX_VALUE && (iRound = Math.round(iO * this.f10646p)) > 0 && (!z10 || v.c(j10, iRound, iO))) {
            return (((long) iRound) << 32) | (((long) iO) & 4294967295L);
        }
        androidx.compose.ui.unit.v.f37266b.getClass();
        return androidx.compose.ui.unit.v.f37267c;
    }

    private final long oc(long j10, boolean z10) {
        int iRound;
        int iP = androidx.compose.ui.unit.c.p(j10);
        if (iP != Integer.MAX_VALUE && (iRound = Math.round(iP / this.f10646p)) > 0 && (!z10 || v.c(j10, iP, iRound))) {
            return (((long) iP) << 32) | (((long) iRound) & 4294967295L);
        }
        androidx.compose.ui.unit.v.f37266b.getClass();
        return androidx.compose.ui.unit.v.f37267c;
    }

    private final long pc(long j10, boolean z10) {
        int iQ = androidx.compose.ui.unit.c.q(j10);
        int iRound = Math.round(iQ * this.f10646p);
        if (iRound > 0 && (!z10 || v.c(j10, iRound, iQ))) {
            return (((long) iRound) << 32) | (((long) iQ) & 4294967295L);
        }
        androidx.compose.ui.unit.v.f37266b.getClass();
        return androidx.compose.ui.unit.v.f37267c;
    }

    private final long qc(long j10, boolean z10) {
        int iR = androidx.compose.ui.unit.c.r(j10);
        int iRound = Math.round(iR / this.f10646p);
        if (iRound > 0 && (!z10 || v.c(j10, iR, iRound))) {
            return (((long) iR) << 32) | (((long) iRound) & 4294967295L);
        }
        androidx.compose.ui.unit.v.f37266b.getClass();
        return androidx.compose.ui.unit.v.f37267c;
    }

    @Override // androidx.compose.ui.node.g0
    public int Y(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 * this.f10646p) : a0Var.U0(i10);
    }

    @Override // androidx.compose.ui.node.g0
    public int b0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 * this.f10646p) : a0Var.Y0(i10);
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        long jHc = hc(j10);
        if (!androidx.compose.foundation.h.a(androidx.compose.ui.unit.v.f37266b, jHc)) {
            j10 = androidx.compose.ui.unit.c.f37204b.c((int) (jHc >> 32), (int) (jHc & 4294967295L));
        }
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.layout.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return x.kc(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    public final float ic() {
        return this.f10646p;
    }

    @Override // androidx.compose.ui.node.g0
    public int j0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 / this.f10646p) : a0Var.r0(i10);
    }

    public final boolean jc() {
        return this.f10647q;
    }

    public final void lc(float f10) {
        this.f10646p = f10;
    }

    public final void mc(boolean z10) {
        this.f10647q = z10;
    }

    @Override // androidx.compose.ui.node.g0
    public int q0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 / this.f10646p) : a0Var.K0(i10);
    }
}