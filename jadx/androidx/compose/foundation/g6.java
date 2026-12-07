package androidx.compose.foundation;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Scroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\r\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\r\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J#\u0010\u001b\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\r\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J#\u0010\u001c\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\r\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,¨\u00060"}, d2 = {"Landroidx/compose/foundation/g6;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/foundation/m6;", "state", "", "reverseScrolling", "isVertical", "<init>", "(Landroidx/compose/foundation/m6;ZZ)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "Y", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "width", "q0", "b0", "j0", "Landroidx/compose/ui/semantics/k0;", "", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "p", "Landroidx/compose/foundation/m6;", "nc", "()Landroidx/compose/foundation/m6;", "sc", "(Landroidx/compose/foundation/m6;)V", "q", "Z", "mc", "()Z", "rc", "(Z)V", "r", "oc", "tc", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollNode\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,521:1\n101#2,10:522\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollNode\n*L\n464#1:522,10\n*E\n"})
public final class g6 extends g0.d implements androidx.compose.ui.node.g0, androidx.compose.ui.node.k2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f8243s = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private m6 f8244p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f8245q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f8246r;

    public g6(@qd.l m6 m6Var, boolean z10, boolean z11) {
        this.f8244p = m6Var;
        this.f8245q = z10;
        this.f8246r = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float kc(g6 g6Var) {
        return g6Var.f8244p.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float lc(g6 g6Var) {
        return g6Var.f8244p.D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit pc(g6 g6Var, int i10, final androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        int iE = g6Var.f8244p.E();
        if (iE < 0) {
            iE = 0;
        }
        if (iE > i10) {
            iE = i10;
        }
        int i11 = g6Var.f8245q ? iE - i10 : -iE;
        boolean z10 = g6Var.f8246r;
        final int i12 = z10 ? 0 : i11;
        final int i13 = z10 ? i11 : 0;
        aVar.Q0(new Function1() { // from class: androidx.compose.foundation.d6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g6.qc(t2Var, i12, i13, (t2.a) obj);
            }
        });
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit qc(androidx.compose.ui.layout.t2 t2Var, int i10, int i11, t2.a aVar) {
        t2.a.r0(aVar, t2Var, i10, i11, 0.0f, null, 12, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.node.g0
    public int Y(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        if (this.f8246r) {
            i10 = Integer.MAX_VALUE;
        }
        return a0Var.U0(i10);
    }

    @Override // androidx.compose.ui.node.g0
    public int b0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        if (this.f8246r) {
            i10 = Integer.MAX_VALUE;
        }
        return a0Var.Y0(i10);
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        r1.a(j10, this.f8246r ? androidx.compose.foundation.gestures.u3.Vertical : androidx.compose.foundation.gestures.u3.Horizontal);
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, 0, this.f8246r ? androidx.compose.ui.unit.c.p(j10) : Integer.MAX_VALUE, 0, this.f8246r ? Integer.MAX_VALUE : androidx.compose.ui.unit.c.o(j10), 5, null));
        int iW1 = t2VarZ0.w1();
        int iP = androidx.compose.ui.unit.c.p(j10);
        int i10 = iW1 > iP ? iP : iW1;
        int iT1 = t2VarZ0.t1();
        int iO = androidx.compose.ui.unit.c.o(j10);
        int i11 = iT1 > iO ? iO : iT1;
        final int iT12 = t2VarZ0.t1() - i11;
        int iW12 = t2VarZ0.w1() - i10;
        if (!this.f8246r) {
            iT12 = iW12;
        }
        this.f8244p.J(iT12);
        this.f8244p.L(this.f8246r ? i11 : i10);
        this.f8244p.I(this.f8246r ? t2VarZ0.t1() : t2VarZ0.w1());
        return androidx.compose.ui.layout.h1.h8(h1Var, i10, i11, null, new Function1() { // from class: androidx.compose.foundation.c6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g6.pc(this.f7848a, iT12, t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.node.g0
    public int j0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        if (!this.f8246r) {
            i10 = Integer.MAX_VALUE;
        }
        return a0Var.r0(i10);
    }

    public final boolean mc() {
        return this.f8245q;
    }

    @qd.l
    public final m6 nc() {
        return this.f8244p;
    }

    public final boolean oc() {
        return this.f8246r;
    }

    @Override // androidx.compose.ui.node.g0
    public int q0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        if (!this.f8246r) {
            i10 = Integer.MAX_VALUE;
        }
        return a0Var.K0(i10);
    }

    public final void rc(boolean z10) {
        this.f8245q = z10;
    }

    public final void sc(@qd.l m6 m6Var) {
        this.f8244p = m6Var;
    }

    public final void tc(boolean z10) {
        this.f8246r = z10;
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.m2(k0Var, true);
        androidx.compose.ui.semantics.p pVar = new androidx.compose.ui.semantics.p(new Function0() { // from class: androidx.compose.foundation.e6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(g6.kc(this.f8171a));
            }
        }, new Function0() { // from class: androidx.compose.foundation.f6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(g6.lc(this.f8196a));
            }
        }, this.f8245q);
        if (this.f8246r) {
            androidx.compose.ui.semantics.h0.o2(k0Var, pVar);
        } else {
            androidx.compose.ui.semantics.h0.K1(k0Var, pVar);
        }
    }
}