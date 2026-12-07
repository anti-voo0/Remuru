package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FlexBox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b;\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u00020\f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u001cJ\u0019\u0010\"\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\"\u0010\u001cJ\u001d\u0010'\u001a\u00020\u00152\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u001d\u0010-\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00152\u0006\u00100\u001a\u00020/H\u0000¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00152\u0006\u00100\u001a\u00020/H\u0000¢\u0006\u0004\b3\u00102R(\u00108\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R(\u0010>\u001a\u0004\u0018\u0001092\b\u0010\u000b\u001a\u0004\u0018\u0001098\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0016\u0010A\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R$\u0010F\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00158\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER$\u0010I\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00158\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\bH\u0010ER$\u0010L\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00158\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bJ\u0010C\u001a\u0004\bK\u0010ER$\u0010O\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00158\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bM\u0010C\u001a\u0004\bN\u0010ER\"\u0010S\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bP\u0010C\u001a\u0004\bQ\u0010E\"\u0004\bR\u0010\u000eR\"\u0010W\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bT\u0010C\u001a\u0004\bU\u0010E\"\u0004\bV\u0010\u000eR\"\u0010]\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010\u001cR\"\u0010a\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b^\u0010Y\u001a\u0004\b_\u0010[\"\u0004\b`\u0010\u001cR\"\u0010g\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010 R$\u0010o\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010CR\u0016\u0010s\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010CR\"\u0010w\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010C\u001a\u0004\bu\u0010E\"\u0004\bv\u0010\u000eR\"\u0010{\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010C\u001a\u0004\by\u0010E\"\u0004\bz\u0010\u000eR\"\u0010\u007f\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010C\u001a\u0004\b}\u0010E\"\u0004\b~\u0010\u000eR(\u0010\u0085\u0001\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0080\u0001\u0010y\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R&\u0010\u0089\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010C\u001a\u0005\b\u0087\u0001\u0010E\"\u0005\b\u0088\u0001\u0010\u000eR&\u0010\u008d\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008a\u0001\u0010C\u001a\u0005\b\u008b\u0001\u0010E\"\u0005\b\u008c\u0001\u0010\u000eR*\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R%\u0010\u0096\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bQ\u0010C\u001a\u0005\b\u0094\u0001\u0010E\"\u0005\b\u0095\u0001\u0010\u000eR&\u0010\u009a\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010C\u001a\u0005\b\u0098\u0001\u0010E\"\u0005\b\u0099\u0001\u0010\u000eR&\u0010\u009e\u0001\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009b\u0001\u0010C\u001a\u0005\b\u009c\u0001\u0010E\"\u0005\b\u009d\u0001\u0010\u000eR\u0014\u0010*\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010[R\u0016\u0010 \u0001\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010[R\u0014\u0010¢\u0001\u001a\u00020/8F¢\u0006\b\u001a\u0006\b¡\u0001\u0010\u0082\u0001¨\u0006£\u0001"}, d2 = {"Landroidx/compose/foundation/layout/w8;", "Landroidx/compose/foundation/layout/l3;", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "Landroidx/compose/ui/unit/a0;", "i0", "(F)J", "H", "(J)F", "Landroidx/compose/foundation/layout/y2;", "value", "", "O2", "(I)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "T0", "(Landroidx/compose/ui/layout/a;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j1;", "", "alignmentLineBlock", "z8", "(Lkotlin/jvm/functions/Function1;)V", "n5", "", "Ea", "(F)V", "U9", "Landroidx/compose/foundation/layout/z2;", "o3", "(J)V", "V8", "D4", "Landroidx/compose/ui/layout/t2;", "placeable", "Landroidx/compose/foundation/layout/u8;", "fallback", "G", "(Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/u8;)I", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/foundation/layout/w7;", "constraints", "x0", "(Landroidx/compose/ui/unit/e;J)V", "", "isHorizontal", "j0", "(Z)I", "e0", "a", "Landroidx/compose/ui/layout/a;", "M", "()Landroidx/compose/ui/layout/a;", "baselineAlignmentLine", "Landroidx/compose/foundation/layout/i;", "b", "Landroidx/compose/foundation/layout/i;", "L", "()Landroidx/compose/foundation/layout/i;", "baselineAlignmentBlock", "c", "Landroidx/compose/ui/unit/e;", "_density", "d", "I", "Q6", "()I", "flexBoxMainAxisMax", "e", "W6", "flexBoxMainAxisMin", "f", "x2", "flexBoxCrossAxisMax", "g", "b2", "flexBoxCrossAxisMin", "h", "w", "y0", "alignSelf", "i", "l0", "Y0", "order", "j", "F", "W", "()F", "L0", "grow", "k", "r0", "a1", "shrink", "l", "J", "O", "()J", "C0", "basis", "Landroidx/compose/ui/layout/e1;", "m", "Landroidx/compose/ui/layout/e1;", "h0", "()Landroidx/compose/ui/layout/e1;", "U0", "(Landroidx/compose/ui/layout/e1;)V", "measurable", "n", "_minMainAxisSize", "o", "_maxContentSize", "p", "T", "H0", "flexBaseSize", "q", "Z", "M0", "hypotheticalMainSize", "r", "t0", "b1", "targetMainSize", "s", "w0", "()Z", "K0", "(Z)V", "isFrozen", "t", "c0", "Q0", "mainPosition", "u", "S", "F0", "crossPosition", "v", "Landroidx/compose/ui/layout/t2;", "q0", "()Landroidx/compose/ui/layout/t2;", "Z0", "(Landroidx/compose/ui/layout/t2;)V", "z", "z0", "baseline", "x", "b0", "P0", "mainAxisSize", "y", "P", "E0", "crossAxisSize", "s0", "fontScale", "Y", "hasBaseline", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nFlexBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexItemInfo\n+ 2 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignSelf$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n+ 5 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexBoxConfig\n+ 6 FlexBox.kt\nandroidx/compose/foundation/layout/FlexAlignItems$Companion\n+ 7 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n1#1,2499:1\n1458#2:2500\n1481#2:2502\n1481#2:2503\n1481#2:2512\n1458#2:2515\n1481#2:2516\n1#3:2501\n93#4,4:2504\n93#4,4:2508\n2059#5:2513\n1423#6:2514\n169#7:2517\n166#7:2518\n175#7:2519\n172#7:2520\n*S KotlinDebug\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexItemInfo\n*L\n2344#1:2500\n2315#1:2502\n2321#1:2503\n2378#1:2512\n2379#1:2515\n2386#1:2516\n2331#1:2504,4\n2336#1:2508,4\n2379#1:2513\n2379#1:2514\n2390#1:2517\n2391#1:2518\n2392#1:2519\n2393#1:2520\n*E\n"})
public final class w8 implements l3 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f10613z = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.a f10614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private i f10615b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10620g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f10622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f10623j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f10625l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.e1 f10626m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f10627n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f10628o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f10629p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f10630q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f10631r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f10632s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f10633t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f10634u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.t2 f10635v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f10636w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f10637x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f10638y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.e f10616c = e3.e();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f10621h = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f10624k = 1.0f;

    public w8() {
        z2.f10733b.getClass();
        this.f10625l = z2.f10738g;
        this.f10627n = -1;
        this.f10628o = -1;
        this.f10636w = Integer.MIN_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(Function1 function1, androidx.compose.ui.layout.j1 j1Var) {
        return ((Number) function1.invoke(j1Var)).intValue();
    }

    public final void C0(long j10) {
        this.f10625l = j10;
    }

    @Override // androidx.compose.foundation.layout.l3
    public void D4(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        this.f10625l = z2.f10733b.b(f10);
    }

    public final void E0(int i10) {
        this.f10638y = i10;
    }

    @Override // androidx.compose.foundation.layout.l3
    public void Ea(float f10) {
        if (!(f10 >= 0.0f)) {
            w.a.f("Flex grow cannot be negative: " + f10);
        }
        this.f10623j = f10;
    }

    public final void F0(int i10) {
        this.f10634u = i10;
    }

    public final int G(@qd.l androidx.compose.ui.layout.t2 t2Var, @qd.l u8 u8Var) {
        i iVar = this.f10615b;
        if (iVar != null) {
            Intrinsics.m(iVar);
            return iVar.a(t2Var);
        }
        androidx.compose.ui.layout.a aVar = this.f10614a;
        if (aVar == null) {
            if (this.f10621h == 5) {
                return u8Var.L(t2Var);
            }
            if (u8Var.G() == 4 && this.f10621h == 0) {
                return u8Var.L(t2Var);
            }
            return Integer.MIN_VALUE;
        }
        Intrinsics.m(aVar);
        int iL = t2Var.L(aVar);
        if (iL != Integer.MIN_VALUE) {
            return iL;
        }
        androidx.compose.ui.layout.a aVar2 = this.f10614a;
        Intrinsics.m(aVar2);
        return aVar2 instanceof androidx.compose.ui.layout.t3 ? t2Var.w1() : t2Var.t1();
    }

    @Override // androidx.compose.ui.unit.o
    public float H(long j10) {
        return this.f10616c.H(j10);
    }

    public final void H0(int i10) {
        this.f10629p = i10;
    }

    public final void K0(boolean z10) {
        this.f10632s = z10;
    }

    @qd.m
    public final i L() {
        return this.f10615b;
    }

    public final void L0(float f10) {
        this.f10623j = f10;
    }

    @qd.m
    public final androidx.compose.ui.layout.a M() {
        return this.f10614a;
    }

    public final void M0(int i10) {
        this.f10630q = i10;
    }

    public final long O() {
        return this.f10625l;
    }

    @Override // androidx.compose.foundation.layout.l3
    public void O2(int i10) {
        this.f10621h = i10;
    }

    public final int P() {
        return this.f10638y;
    }

    public final void P0(int i10) {
        this.f10637x = i10;
    }

    public final void Q0(int i10) {
        this.f10633t = i10;
    }

    @Override // androidx.compose.foundation.layout.l3
    public int Q6() {
        return this.f10617d;
    }

    public final int S() {
        return this.f10634u;
    }

    public final int T() {
        return this.f10629p;
    }

    @Override // androidx.compose.foundation.layout.l3
    public void T0(@qd.l androidx.compose.ui.layout.a aVar) {
        this.f10621h = 5;
        this.f10614a = aVar;
        this.f10615b = null;
    }

    public final void U0(@qd.m androidx.compose.ui.layout.e1 e1Var) {
        this.f10626m = e1Var;
    }

    @Override // androidx.compose.foundation.layout.l3
    public void U9(float f10) {
        if (!(f10 >= 0.0f)) {
            w.a.f("Flex shrink cannot be negative: " + f10);
        }
        this.f10624k = f10;
    }

    @Override // androidx.compose.foundation.layout.l3
    public void V8(float f10) {
        this.f10625l = z2.f10733b.a(f10);
    }

    public final float W() {
        return this.f10623j;
    }

    @Override // androidx.compose.foundation.layout.l3
    public int W6() {
        return this.f10618e;
    }

    public final boolean Y() {
        return this.f10621h == 5;
    }

    public final void Y0(int i10) {
        this.f10622i = i10;
    }

    public final int Z() {
        return this.f10630q;
    }

    public final void Z0(@qd.m androidx.compose.ui.layout.t2 t2Var) {
        this.f10635v = t2Var;
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f10616c.a();
    }

    public final void a1(float f10) {
        this.f10624k = f10;
    }

    public final int b0() {
        return this.f10637x;
    }

    public final void b1(int i10) {
        this.f10631r = i10;
    }

    @Override // androidx.compose.foundation.layout.l3
    public int b2() {
        return this.f10620g;
    }

    public final int c0() {
        return this.f10633t;
    }

    public final int e0(boolean z10) {
        if (this.f10628o == -1) {
            int iR0 = 0;
            if (z10) {
                androidx.compose.ui.layout.e1 e1Var = this.f10626m;
                if (e1Var != null) {
                    iR0 = e1Var.Y0(Integer.MAX_VALUE);
                }
            } else {
                androidx.compose.ui.layout.e1 e1Var2 = this.f10626m;
                if (e1Var2 != null) {
                    iR0 = e1Var2.r0(Integer.MAX_VALUE);
                }
            }
            this.f10628o = iR0;
        }
        return this.f10628o;
    }

    @qd.m
    public final androidx.compose.ui.layout.e1 h0() {
        return this.f10626m;
    }

    @Override // androidx.compose.ui.unit.o
    public long i0(float f10) {
        return this.f10616c.i0(f10);
    }

    public final int j0(boolean z10) {
        if (this.f10627n == -1) {
            int iK0 = 0;
            if (z10) {
                androidx.compose.ui.layout.e1 e1Var = this.f10626m;
                if (e1Var != null) {
                    iK0 = e1Var.U0(Integer.MAX_VALUE);
                }
            } else {
                androidx.compose.ui.layout.e1 e1Var2 = this.f10626m;
                if (e1Var2 != null) {
                    iK0 = e1Var2.K0(Integer.MAX_VALUE);
                }
            }
            this.f10627n = iK0;
        }
        return this.f10627n;
    }

    public final int l0() {
        return this.f10622i;
    }

    @Override // androidx.compose.foundation.layout.l3
    public void n5(int i10) {
        this.f10622i = i10;
    }

    @Override // androidx.compose.foundation.layout.l3
    public void o3(long j10) {
        this.f10625l = j10;
    }

    @qd.m
    public final androidx.compose.ui.layout.t2 q0() {
        return this.f10635v;
    }

    public final float r0() {
        return this.f10624k;
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f10616c.s0();
    }

    public final int t0() {
        return this.f10631r;
    }

    public final int w() {
        return this.f10621h;
    }

    public final boolean w0() {
        return this.f10632s;
    }

    public final void x0(@qd.l androidx.compose.ui.unit.e eVar, long j10) {
        this.f10616c = eVar;
        this.f10617d = androidx.compose.ui.unit.c.p(j10);
        this.f10618e = androidx.compose.ui.unit.c.r(j10);
        this.f10619f = androidx.compose.ui.unit.c.o(j10);
        this.f10620g = androidx.compose.ui.unit.c.q(j10);
    }

    @Override // androidx.compose.foundation.layout.l3
    public int x2() {
        return this.f10619f;
    }

    public final void y0(int i10) {
        this.f10621h = i10;
    }

    public final int z() {
        return this.f10636w;
    }

    public final void z0(int i10) {
        this.f10636w = i10;
    }

    @Override // androidx.compose.foundation.layout.l3
    public void z8(@qd.l final Function1<? super androidx.compose.ui.layout.j1, Integer> function1) {
        this.f10621h = 5;
        this.f10614a = null;
        this.f10615b = new i() { // from class: androidx.compose.foundation.layout.v8
            @Override // androidx.compose.foundation.layout.i
            public final int a(androidx.compose.ui.layout.j1 j1Var) {
                return w8.o(function1, j1Var);
            }
        };
    }
}