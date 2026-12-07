package androidx.compose.ui.node;

import androidx.collection.y2;
import androidx.compose.ui.graphics.j3;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LookaheadDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\b!\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J:\u0010\u0019\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\u0002\b\u0017H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001b\u0010\u000bJ\u000f\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001c\u0010\u0012J&\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0086\b¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010'J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000eH\u0016¢\u0006\u0004\b*\u0010'J\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010'J\u001f\u0010/\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00002\u0006\u0010.\u001a\u00020-H\u0000¢\u0006\u0004\b/\u00100R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010\u000bR$\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0017\u0010C\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR(\u0010I\u001a\u0004\u0018\u00010 2\b\u0010D\u001a\u0004\u0018\u00010 8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bE\u0010F\"\u0004\bG\u0010HR \u0010O\u001a\b\u0012\u0004\u0012\u00020\f0J8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0016\u0010R\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010U\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010X\u001a\u00020 8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0014\u0010Z\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010TR\u0014\u0010^\u001a\u00020[8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0014\u0010a\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0014\u0010c\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010`R\u0016\u0010e\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010QR\u0014\u0010i\u001a\u00020f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0014\u0010p\u001a\u00020n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bo\u00108R\u0014\u0010\u001e\u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bq\u00108R\u0014\u0010u\u001a\u00020r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0016\u0010y\u001a\u0004\u0018\u00010v8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bw\u0010x¨\u0006z"}, d2 = {"Landroidx/compose/ui/node/v0;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/node/u0;", "Landroidx/compose/ui/node/m1;", "coordinator", "<init>", "(Landroidx/compose/ui/node/m1;)V", "Landroidx/compose/ui/unit/r;", "position", "", "s4", "(J)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "a4", "(Landroidx/compose/ui/layout/a;)I", "C3", "()V", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/j3;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "C1", "(JFLkotlin/jvm/functions/Function1;)V", "v4", "r4", "Landroidx/compose/ui/unit/c;", "constraints", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/g1;", "block", "Landroidx/compose/ui/layout/t2;", "q4", "(JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/layout/t2;", "height", "U0", "(I)I", "Y0", "width", "K0", "r0", "ancestor", "", "excludingAgnosticOffset", "y4", "(Landroidx/compose/ui/node/v0;Z)J", "s", "Landroidx/compose/ui/node/m1;", "l4", "()Landroidx/compose/ui/node/m1;", "t", "J", "L2", "()J", "C4", "", "u", "Ljava/util/Map;", "oldAlignmentLines", "Landroidx/compose/ui/layout/z0;", "v", "Landroidx/compose/ui/layout/z0;", "n4", "()Landroidx/compose/ui/layout/z0;", "lookaheadLayoutCoordinates", "result", "w", "Landroidx/compose/ui/layout/g1;", "E4", "(Landroidx/compose/ui/layout/g1;)V", "_measureResult", "Landroidx/collection/m2;", "x", "Landroidx/collection/m2;", "b4", "()Landroidx/collection/m2;", "cachedAlignmentLinesMap", "q2", "()Landroidx/compose/ui/node/u0;", "child", "y2", "()Z", "hasMeasureResult", "z2", "()Landroidx/compose/ui/layout/g1;", "measureResult", "M7", "isLookingAhead", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "layoutDirection", "a", "()F", "density", "s0", "fontScale", "A2", "parent", "Landroidx/compose/ui/node/l0;", "C5", "()Landroidx/compose/ui/node/l0;", "layoutNode", "Landroidx/compose/ui/layout/j0;", "X", "()Landroidx/compose/ui/layout/j0;", "coordinates", "Landroidx/compose/ui/unit/v;", "p4", "size", "e4", "Landroidx/compose/ui/node/b;", "l2", "()Landroidx/compose/ui/node/b;", "alignmentLinesOwner", "", "i", "()Ljava/lang/Object;", "parentData", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nLookaheadDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,686:1\n30#2:687\n30#2:690\n80#3:688\n80#3:691\n1#4:689\n*S KotlinDebug\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n*L\n439#1:687\n450#1:690\n439#1:688\n450#1:691\n*E\n"})
public abstract class v0 extends u0 implements androidx.compose.ui.layout.e1 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f34833y = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final m1 f34834s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f34835t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private Map<androidx.compose.ui.layout.a, Integer> f34836u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.z0 f34837v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.g1 f34838w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final androidx.collection.m2<androidx.compose.ui.layout.a> f34839x;

    public v0(@qd.l m1 m1Var) {
        this.f34834s = m1Var;
        androidx.compose.ui.unit.r.f37255b.getClass();
        this.f34835t = androidx.compose.ui.unit.r.f37256c;
        this.f34837v = new androidx.compose.ui.layout.z0(this);
        this.f34839x = y2.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E4(androidx.compose.ui.layout.g1 g1Var) {
        Map<androidx.compose.ui.layout.a, Integer> map;
        if (g1Var != null) {
            H1((((long) g1Var.getHeight()) & 4294967295L) | (((long) g1Var.getWidth()) << 32));
        } else {
            androidx.compose.ui.unit.v.f37266b.getClass();
            H1(androidx.compose.ui.unit.v.f37267c);
        }
        if (!Intrinsics.g(this.f34838w, g1Var) && g1Var != null && ((((map = this.f34836u) != null && !map.isEmpty()) || !g1Var.w().isEmpty()) && !Intrinsics.g(g1Var.w(), this.f34836u))) {
            ((x0) l2()).w().q();
            Map linkedHashMap = this.f34836u;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.f34836u = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(g1Var.w());
        }
        this.f34838w = g1Var;
    }

    private final void s4(long j10) {
        if (!androidx.compose.ui.unit.r.k(L2(), j10)) {
            C4(j10);
            x0 x0VarU = C5().n0().u();
            if (x0VarU != null) {
                x0VarU.a4();
            }
            g3(this.f34834s);
        }
        if (n3()) {
            return;
        }
        g2(z2());
    }

    @Override // androidx.compose.ui.node.u0
    @qd.m
    public u0 A2() {
        m1 m1VarY6 = this.f34834s.y6();
        if (m1VarY6 != null) {
            return m1VarY6.g6();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.t2
    public final void C1(long j10, float f10, @qd.m Function1<? super j3, Unit> function1) {
        s4(j10);
        if (p3()) {
            return;
        }
        r4();
    }

    @Override // androidx.compose.ui.node.u0
    public void C3() {
        C1(L2(), 0.0f, null);
    }

    public void C4(long j10) {
        this.f34835t = j10;
    }

    @Override // androidx.compose.ui.node.u0, androidx.compose.ui.node.c1
    @qd.l
    public l0 C5() {
        return this.f34834s.C5();
    }

    public int K0(int i10) {
        m1 m1VarV6 = this.f34834s.v6();
        Intrinsics.m(m1VarV6);
        v0 v0VarG6 = m1VarV6.g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.K0(i10);
    }

    @Override // androidx.compose.ui.node.u0
    public long L2() {
        return this.f34835t;
    }

    @Override // androidx.compose.ui.node.u0, androidx.compose.ui.layout.b0
    public boolean M7() {
        return true;
    }

    public int U0(int i10) {
        m1 m1VarV6 = this.f34834s.v6();
        Intrinsics.m(m1VarV6);
        v0 v0VarG6 = m1VarV6.g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.U0(i10);
    }

    @Override // androidx.compose.ui.node.u0
    @qd.l
    public androidx.compose.ui.layout.j0 X() {
        return this.f34837v;
    }

    public int Y0(int i10) {
        m1 m1VarV6 = this.f34834s.v6();
        Intrinsics.m(m1VarV6);
        v0 v0VarG6 = m1VarV6.g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.Y0(i10);
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f34834s.a();
    }

    public final int a4(@qd.l androidx.compose.ui.layout.a aVar) {
        return this.f34839x.r(aVar, Integer.MIN_VALUE);
    }

    @qd.l
    protected final androidx.collection.m2<androidx.compose.ui.layout.a> b4() {
        return this.f34839x;
    }

    public final long e4() {
        return v1();
    }

    @Override // androidx.compose.ui.layout.b0
    @qd.l
    public androidx.compose.ui.unit.x getLayoutDirection() {
        return this.f34834s.getLayoutDirection();
    }

    @Override // androidx.compose.ui.layout.j1, androidx.compose.ui.layout.a0
    @qd.m
    public Object i() {
        return this.f34834s.i();
    }

    @Override // androidx.compose.ui.node.u0
    @qd.l
    public b l2() {
        b bVarO = this.f34834s.C5().n0().o();
        Intrinsics.m(bVarO);
        return bVarO;
    }

    @qd.l
    public final m1 l4() {
        return this.f34834s;
    }

    @qd.l
    public final androidx.compose.ui.layout.z0 n4() {
        return this.f34837v;
    }

    public final long p4() {
        return (((long) t1()) & 4294967295L) | (((long) w1()) << 32);
    }

    @Override // androidx.compose.ui.node.u0
    @qd.m
    public u0 q2() {
        m1 m1VarV6 = this.f34834s.v6();
        if (m1VarV6 != null) {
            return m1VarV6.g6();
        }
        return null;
    }

    @qd.l
    public final androidx.compose.ui.layout.t2 q4(long j10, @qd.l Function0<? extends androidx.compose.ui.layout.g1> function0) {
        J1(j10);
        E4(function0.invoke());
        return this;
    }

    public int r0(int i10) {
        m1 m1VarV6 = this.f34834s.v6();
        Intrinsics.m(m1VarV6);
        v0 v0VarG6 = m1VarV6.g6();
        Intrinsics.m(v0VarG6);
        return v0VarG6.r0(i10);
    }

    protected void r4() {
        z2().y();
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f34834s.s0();
    }

    public final void v4(long j10) {
        s4(androidx.compose.ui.unit.r.s(j10, q1()));
    }

    @Override // androidx.compose.ui.node.u0
    public boolean y2() {
        return this.f34838w != null;
    }

    public final long y4(@qd.l v0 v0Var, boolean z10) {
        androidx.compose.ui.unit.r.f37255b.getClass();
        long jS = androidx.compose.ui.unit.r.f37256c;
        v0 v0VarG6 = this;
        while (!v0VarG6.equals(v0Var)) {
            if (!v0VarG6.M0() || !z10) {
                jS = androidx.compose.ui.unit.r.s(jS, v0VarG6.L2());
            }
            m1 m1VarY6 = v0VarG6.f34834s.y6();
            Intrinsics.m(m1VarY6);
            v0VarG6 = m1VarY6.g6();
            Intrinsics.m(v0VarG6);
        }
        return jS;
    }

    @Override // androidx.compose.ui.node.u0
    @qd.l
    public androidx.compose.ui.layout.g1 z2() {
        androidx.compose.ui.layout.g1 g1Var = this.f34838w;
        if (g1Var != null) {
            return g1Var;
        }
        throw androidx.compose.ui.autofill.a.a("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }
}