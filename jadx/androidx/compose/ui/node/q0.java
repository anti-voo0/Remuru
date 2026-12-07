package androidx.compose.ui.node;

import androidx.compose.ui.node.l0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutNodeLayoutDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\bJ\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\bJ\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bJ\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010 \u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010$\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\"\u0010,\u001a\u00020%8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00100\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0012\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\u001fR\"\u00104\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0012\u001a\u0004\b2\u0010\u001d\"\u0004\b3\u0010\u001fR\"\u00107\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b5\u0010\u001d\"\u0004\b6\u0010\u001fR\"\u0010=\u001a\u0002088\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0016\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010A\u001a\u0002088\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0016\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<R*\u0010E\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0012\u001a\u0004\b1\u0010\u001d\"\u0004\bD\u0010\u001fR*\u0010H\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0012\u001a\u0004\b-\u0010\u001d\"\u0004\bG\u0010\u001fR*\u0010J\u001a\u0002082\u0006\u0010B\u001a\u0002088\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b!\u0010:\"\u0004\bI\u0010<R*\u0010N\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010\u0012\u001a\u0004\bL\u0010\u001d\"\u0004\bM\u0010\u001fR*\u0010Q\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0012\u001a\u0004\bO\u0010\u001d\"\u0004\bP\u0010\u001fR*\u0010T\u001a\u0002082\u0006\u0010B\u001a\u0002088\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010\u0016\u001a\u0004\b&\u0010:\"\u0004\bS\u0010<R\u001a\u0010Y\u001a\u00020U8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010V\u001a\u0004\bW\u0010XR(\u0010^\u001a\u0004\u0018\u00010Z2\b\u0010B\u001a\u0004\u0018\u00010Z8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bL\u0010[\u001a\u0004\b\\\u0010]R\u0011\u0010b\u001a\u00020_8F¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0013\u0010d\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\bC\u0010cR\u0013\u0010e\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\bF\u0010cR\u0014\u0010f\u001a\u0002088@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010:R\u0014\u0010h\u001a\u0002088@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bg\u0010:R\u0014\u0010j\u001a\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bi\u0010\u001dR\u0014\u0010k\u001a\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u001dR\u0014\u0010n\u001a\u00020l8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010mR\u0016\u0010o\u001a\u0004\u0018\u00010l8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010m¨\u0006p"}, d2 = {"Landroidx/compose/ui/node/q0;", "", "Landroidx/compose/ui/node/l0;", "layoutNode", "<init>", "(Landroidx/compose/ui/node/l0;)V", "", "D", "()V", "G", "E", "F", "H", "Landroidx/compose/ui/unit/c;", "constraints", "J", "(J)V", "a", "Z", "B", "K", "C", "I", "Landroidx/compose/ui/node/l0;", "l", "()Landroidx/compose/ui/node/l0;", "", "b", "g", "()Z", "P", "(Z)V", "detachedFromParentLookaheadPass", "c", "h", "Q", "detachedFromParentLookaheadPlacement", "Landroidx/compose/ui/node/l0$e;", "d", "Landroidx/compose/ui/node/l0$e;", "n", "()Landroidx/compose/ui/node/l0$e;", "R", "(Landroidx/compose/ui/node/l0$e;)V", "layoutState", "e", "t", "W", "lookaheadMeasurePending", "f", "r", "U", "lookaheadLayoutPending", "s", "V", "lookaheadLayoutPendingForAlignment", "", "x", "()I", "X", "(I)V", "nextChildLookaheadPlaceOrder", "i", "y", "Y", "nextChildPlaceOrder", "value", "j", "O", "coordinatesAccessedDuringPlacement", "k", "N", "coordinatesAccessedDuringModifierPlacement", "L", "childrenAccessingCoordinatesDuringPlacement", "m", "q", "T", "lookaheadCoordinatesAccessedDuringPlacement", "p", "S", "lookaheadCoordinatesAccessedDuringModifierPlacement", "o", "M", "childrenAccessingLookaheadCoordinatesDuringPlacement", "Landroidx/compose/ui/node/b1;", "Landroidx/compose/ui/node/b1;", "v", "()Landroidx/compose/ui/node/b1;", "measurePassDelegate", "Landroidx/compose/ui/node/x0;", "Landroidx/compose/ui/node/x0;", "u", "()Landroidx/compose/ui/node/x0;", "lookaheadPassDelegate", "Landroidx/compose/ui/node/m1;", "z", "()Landroidx/compose/ui/node/m1;", "outerCoordinator", "()Landroidx/compose/ui/unit/c;", "lastConstraints", "lastLookaheadConstraints", "height", "A", "width", "w", "measurePending", "layoutPending", "Landroidx/compose/ui/node/b;", "()Landroidx/compose/ui/node/b;", "alignmentLinesOwner", "lookaheadAlignmentLinesOwner", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLayoutNodeLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,498:1\n1#2:499\n*E\n"})
public final class q0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f34760r = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l0 f34761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f34762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34763c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f34765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f34766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f34767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f34768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f34769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f34770j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f34771k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f34772l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f34773m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f34774n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f34775o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private x0 f34777q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private l0.e f34764d = l0.e.Idle;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final b1 f34776p = new b1(this);

    public q0(@qd.l l0 l0Var) {
        this.f34761a = l0Var;
    }

    public final int A() {
        return this.f34776p.w1();
    }

    public final void B() {
        this.f34776p.W3();
        x0 x0Var = this.f34777q;
        if (x0Var != null) {
            x0Var.C3();
        }
    }

    public final void C() {
        this.f34776p.J4(true);
        x0 x0Var = this.f34777q;
        if (x0Var != null) {
            x0Var.C4(true);
        }
    }

    public final void D() {
        this.f34776p.b4();
    }

    public final void E() {
        this.f34766f = true;
        this.f34767g = true;
    }

    public final void F() {
        this.f34765e = true;
    }

    public final void G() {
        this.f34776p.e4();
    }

    public final void H() {
        l0.e eVarP0 = this.f34761a.p0();
        if (eVarP0 == l0.e.LayingOut || eVarP0 == l0.e.LookaheadLayingOut) {
            if (this.f34776p.b3()) {
                O(true);
            } else {
                N(true);
            }
        }
        if (eVarP0 == l0.e.LookaheadLayingOut) {
            x0 x0Var = this.f34777q;
            if (x0Var == null || !x0Var.A2()) {
                S(true);
            } else {
                T(true);
            }
        }
    }

    public final void I() {
        this.f34777q = null;
        this.f34766f = false;
        this.f34765e = false;
    }

    public final void J(long j10) {
        x0 x0Var = this.f34777q;
        if (x0Var != null) {
            x0Var.r4(j10);
        }
    }

    public final void K() {
        a aVarW;
        this.f34776p.w().t();
        x0 x0Var = this.f34777q;
        if (x0Var == null || (aVarW = x0Var.w()) == null) {
            return;
        }
        aVarW.t();
    }

    public final void L(int i10) {
        int i11 = this.f34772l;
        this.f34772l = i10;
        if ((i11 == 0) != (i10 == 0)) {
            l0 l0VarL0 = this.f34761a.L0();
            q0 q0VarN0 = l0VarL0 != null ? l0VarL0.n0() : null;
            if (q0VarN0 != null) {
                if (i10 == 0) {
                    q0VarN0.L(q0VarN0.f34772l - 1);
                } else {
                    q0VarN0.L(q0VarN0.f34772l + 1);
                }
            }
        }
    }

    public final void M(int i10) {
        int i11 = this.f34775o;
        this.f34775o = i10;
        if ((i11 == 0) != (i10 == 0)) {
            l0 l0VarL0 = this.f34761a.L0();
            q0 q0VarN0 = l0VarL0 != null ? l0VarL0.n0() : null;
            if (q0VarN0 != null) {
                if (i10 == 0) {
                    q0VarN0.M(q0VarN0.f34775o - 1);
                } else {
                    q0VarN0.M(q0VarN0.f34775o + 1);
                }
            }
        }
    }

    public final void N(boolean z10) {
        if (this.f34771k != z10) {
            this.f34771k = z10;
            if (z10 && !this.f34770j) {
                L(this.f34772l + 1);
            } else {
                if (z10 || this.f34770j) {
                    return;
                }
                L(this.f34772l - 1);
            }
        }
    }

    public final void O(boolean z10) {
        if (this.f34770j != z10) {
            this.f34770j = z10;
            if (z10 && !this.f34771k) {
                L(this.f34772l + 1);
            } else {
                if (z10 || this.f34771k) {
                    return;
                }
                L(this.f34772l - 1);
            }
        }
    }

    public final void P(boolean z10) {
        this.f34762b = z10;
    }

    public final void Q(boolean z10) {
        this.f34763c = z10;
    }

    public final void R(@qd.l l0.e eVar) {
        this.f34764d = eVar;
    }

    public final void S(boolean z10) {
        if (this.f34774n != z10) {
            this.f34774n = z10;
            if (z10 && !this.f34773m) {
                M(this.f34775o + 1);
            } else {
                if (z10 || this.f34773m) {
                    return;
                }
                M(this.f34775o - 1);
            }
        }
    }

    public final void T(boolean z10) {
        if (this.f34773m != z10) {
            this.f34773m = z10;
            if (z10 && !this.f34774n) {
                M(this.f34775o + 1);
            } else {
                if (z10 || this.f34774n) {
                    return;
                }
                M(this.f34775o - 1);
            }
        }
    }

    public final void U(boolean z10) {
        this.f34766f = z10;
    }

    public final void V(boolean z10) {
        this.f34767g = z10;
    }

    public final void W(boolean z10) {
        this.f34765e = z10;
    }

    public final void X(int i10) {
        this.f34768h = i10;
    }

    public final void Y(int i10) {
        this.f34769i = i10;
    }

    public final void Z() {
        l0 l0VarL0;
        if (this.f34776p.k5() && (l0VarL0 = this.f34761a.L0()) != null) {
            l0.Z1(l0VarL0, false, false, false, 7, null);
        }
        x0 x0Var = this.f34777q;
        if (x0Var == null || !x0Var.g5()) {
            return;
        }
        if (r0.a(this.f34761a)) {
            l0 l0VarL02 = this.f34761a.L0();
            if (l0VarL02 != null) {
                l0.Z1(l0VarL02, false, false, false, 7, null);
                return;
            }
            return;
        }
        l0 l0VarL03 = this.f34761a.L0();
        if (l0VarL03 != null) {
            l0.V1(l0VarL03, false, false, false, 7, null);
        }
    }

    public final void a() {
        if (this.f34777q == null) {
            this.f34777q = new x0(this);
        }
    }

    @qd.l
    public final b b() {
        return this.f34776p;
    }

    public final int c() {
        return this.f34772l;
    }

    public final int d() {
        return this.f34775o;
    }

    public final boolean e() {
        return this.f34771k;
    }

    public final boolean f() {
        return this.f34770j;
    }

    public final boolean g() {
        return this.f34762b;
    }

    public final boolean h() {
        return this.f34763c;
    }

    public final int i() {
        return this.f34776p.t1();
    }

    @qd.m
    public final androidx.compose.ui.unit.c j() {
        return this.f34776p.F2();
    }

    @qd.m
    public final androidx.compose.ui.unit.c k() {
        x0 x0Var = this.f34777q;
        if (x0Var != null) {
            return x0Var.z2();
        }
        return null;
    }

    @qd.l
    public final l0 l() {
        return this.f34761a;
    }

    public final boolean m() {
        return this.f34776p.g3();
    }

    @qd.l
    public final l0.e n() {
        return this.f34764d;
    }

    @qd.m
    public final b o() {
        return this.f34777q;
    }

    public final boolean p() {
        return this.f34774n;
    }

    public final boolean q() {
        return this.f34773m;
    }

    public final boolean r() {
        return this.f34766f;
    }

    public final boolean s() {
        return this.f34767g;
    }

    public final boolean t() {
        return this.f34765e;
    }

    @qd.m
    public final x0 u() {
        return this.f34777q;
    }

    @qd.l
    public final b1 v() {
        return this.f34776p;
    }

    public final boolean w() {
        return this.f34776p.n3();
    }

    public final int x() {
        return this.f34768h;
    }

    public final int y() {
        return this.f34769i;
    }

    @qd.l
    public final m1 z() {
        return this.f34761a.D0().p();
    }
}