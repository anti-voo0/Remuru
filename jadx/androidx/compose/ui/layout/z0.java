package androidx.compose.ui.layout;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LookaheadLayoutCoordinates.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\tJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b!\u0010\"J\u0018\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0096\u0002¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u00101\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\b(\u00100R\u0014\u00104\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010-R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020#058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0016\u0010;\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0016\u0010=\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010:R\u0014\u0010@\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010?¨\u0006C"}, d2 = {"Landroidx/compose/ui/layout/z0;", "Landroidx/compose/ui/layout/j0;", "Landroidx/compose/ui/node/v0;", "lookaheadDelegate", "<init>", "(Landroidx/compose/ui/node/v0;)V", "Lo0/g;", "relativeToScreen", "o", "(J)J", "relativeToLocal", "G", "relativeToWindow", "C0", "b0", "j0", "sourceCoordinates", "relativeToSource", "w0", "(Landroidx/compose/ui/layout/j0;J)J", "", "includeMotionFrameOfReference", "S", "(Landroidx/compose/ui/layout/j0;JZ)J", "clipBounds", "Lo0/j;", "c0", "(Landroidx/compose/ui/layout/j0;Z)Lo0/j;", "Landroidx/compose/ui/graphics/v3;", "matrix", "", "E0", "(Landroidx/compose/ui/layout/j0;[F)V", "Q0", "([F)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "L", "(Landroidx/compose/ui/layout/a;)I", "a", "Landroidx/compose/ui/node/v0;", "c", "()Landroidx/compose/ui/node/v0;", "d", "()J", "lookaheadOffset", "Landroidx/compose/ui/node/m1;", "()Landroidx/compose/ui/node/m1;", "coordinator", "Landroidx/compose/ui/unit/v;", "b", "size", "", "a1", "()Ljava/util/Set;", "providedAlignmentLines", "h0", "()Landroidx/compose/ui/layout/j0;", "parentLayoutCoordinates", "x0", "parentCoordinates", "z", "()Z", "isAttached", "P", "introducesMotionFrameOfReference", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nLookaheadLayoutCoordinates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadLayoutCoordinates.kt\nandroidx/compose/ui/layout/LookaheadLayoutCoordinates\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,201:1\n1#2:202\n30#3:203\n80#4:204\n53#4,3:215\n53#4,3:220\n53#4,3:225\n57#5,4:205\n57#5,4:209\n159#6:213\n159#6:218\n159#6:223\n30#7:214\n30#7:219\n30#7:224\n*S KotlinDebug\n*F\n+ 1 LookaheadLayoutCoordinates.kt\nandroidx/compose/ui/layout/LookaheadLayoutCoordinates\n*L\n35#1:203\n35#1:204\n116#1:215,3\n135#1:220,3\n155#1:225,3\n42#1:205,4\n50#1:209,4\n116#1:213\n135#1:218\n155#1:223\n116#1:214\n135#1:219\n155#1:224\n*E\n"})
public final class z0 implements j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f34441b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.v0 f34442a;

    public z0(@qd.l androidx.compose.ui.node.v0 v0Var) {
        this.f34442a = v0Var;
    }

    private final long d() {
        androidx.compose.ui.node.v0 v0VarA = a1.a(this.f34442a);
        j0 j0VarX = v0VarA.X();
        o0.g.f114490b.getClass();
        return o0.g.v(S(j0VarX, o0.g.f114491c, true), this.f34442a.l4().w0(v0VarA.l4(), o0.g.f114491c));
    }

    @Override // androidx.compose.ui.layout.j0
    public long C0(long j10) {
        return o0.g.w(this.f34442a.l4().C0(j10), d());
    }

    @Override // androidx.compose.ui.layout.j0
    public void E0(@qd.l j0 j0Var, @qd.l float[] fArr) {
        this.f34442a.l4().E0(j0Var, fArr);
    }

    @Override // androidx.compose.ui.layout.j0
    public long G(long j10) {
        return this.f34442a.l4().G(o0.g.w(j10, d()));
    }

    @Override // androidx.compose.ui.layout.j0
    public int L(@qd.l a aVar) {
        return this.f34442a.L(aVar);
    }

    @Override // androidx.compose.ui.layout.j0
    public boolean P() {
        return this.f34442a.M0();
    }

    @Override // androidx.compose.ui.layout.j0
    public void Q0(@qd.l float[] fArr) {
        this.f34442a.l4().Q0(fArr);
    }

    @Override // androidx.compose.ui.layout.j0
    public long S(@qd.l j0 j0Var, long j10, boolean z10) {
        if (!(j0Var instanceof z0)) {
            androidx.compose.ui.node.v0 v0VarA = a1.a(this.f34442a);
            long jS = S(v0VarA.n4(), j10, z10);
            long jL2 = v0VarA.L2();
            long jV = o0.g.v(jS, (4294967295L & ((long) Float.floatToRawIntBits((int) (jL2 & 4294967295L)))) | (Float.floatToRawIntBits((int) (jL2 >> 32)) << 32));
            j0 j0VarX0 = v0VarA.l4().x0();
            if (j0VarX0 == null) {
                j0VarX0 = v0VarA.l4().X();
            }
            o0.g.f114490b.getClass();
            return o0.g.w(jV, j0VarX0.S(j0Var, o0.g.f114491c, z10));
        }
        androidx.compose.ui.node.v0 v0Var = ((z0) j0Var).f34442a;
        v0Var.l4().p7();
        androidx.compose.ui.node.v0 v0VarG6 = this.f34442a.l4().g5(v0Var.l4()).g6();
        if (v0VarG6 != null) {
            boolean z11 = !z10;
            long jR = androidx.compose.ui.unit.r.r(androidx.compose.ui.unit.r.s(v0Var.y4(v0VarG6, z11), androidx.compose.ui.unit.s.g(j10)), this.f34442a.y4(v0VarG6, z11));
            return (((long) Float.floatToRawIntBits((int) (jR >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jR & 4294967295L))) & 4294967295L);
        }
        androidx.compose.ui.node.v0 v0VarA2 = a1.a(v0Var);
        boolean z12 = !z10;
        long jS2 = androidx.compose.ui.unit.r.s(androidx.compose.ui.unit.r.s(v0Var.y4(v0VarA2, z12), v0VarA2.L2()), androidx.compose.ui.unit.s.g(j10));
        androidx.compose.ui.node.v0 v0VarA3 = a1.a(this.f34442a);
        long jR2 = androidx.compose.ui.unit.r.r(jS2, androidx.compose.ui.unit.r.s(this.f34442a.y4(v0VarA3, z12), v0VarA3.L2()));
        long jFloatToRawIntBits = Float.floatToRawIntBits((int) (jR2 >> 32));
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits((int) (jR2 & 4294967295L))) & 4294967295L;
        androidx.compose.ui.node.m1 m1VarY6 = v0VarA3.l4().y6();
        Intrinsics.m(m1VarY6);
        androidx.compose.ui.node.m1 m1VarY62 = v0VarA2.l4().y6();
        Intrinsics.m(m1VarY62);
        return m1VarY6.S(m1VarY62, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32), z10);
    }

    @qd.l
    public final androidx.compose.ui.node.m1 a() {
        return this.f34442a.l4();
    }

    @Override // androidx.compose.ui.layout.j0
    @qd.l
    public Set<a> a1() {
        return this.f34442a.l4().a1();
    }

    @Override // androidx.compose.ui.layout.j0
    public long b() {
        androidx.compose.ui.node.v0 v0Var = this.f34442a;
        return (((long) v0Var.w1()) << 32) | (((long) v0Var.t1()) & 4294967295L);
    }

    @Override // androidx.compose.ui.layout.j0
    public long b0(long j10) {
        return this.f34442a.l4().b0(o0.g.w(j10, d()));
    }

    @qd.l
    public final androidx.compose.ui.node.v0 c() {
        return this.f34442a;
    }

    @Override // androidx.compose.ui.layout.j0
    @qd.l
    public o0.j c0(@qd.l j0 j0Var, boolean z10) {
        return this.f34442a.l4().c0(j0Var, z10);
    }

    @Override // androidx.compose.ui.layout.j0
    @qd.m
    public j0 h0() {
        androidx.compose.ui.node.v0 v0VarG6;
        if (!z()) {
            u0.a.i("LayoutCoordinate operations are only valid when isAttached is true");
        }
        androidx.compose.ui.node.m1 m1VarY6 = this.f34442a.l4().C5().H0().y6();
        if (m1VarY6 == null || (v0VarG6 = m1VarY6.g6()) == null) {
            return null;
        }
        return v0VarG6.X();
    }

    @Override // androidx.compose.ui.layout.j0
    public long j0(long j10) {
        return this.f34442a.l4().j0(o0.g.w(j10, d()));
    }

    @Override // androidx.compose.ui.layout.j0
    public long o(long j10) {
        return o0.g.w(this.f34442a.l4().o(j10), d());
    }

    @Override // androidx.compose.ui.layout.j0
    public long w0(@qd.l j0 j0Var, long j10) {
        return S(j0Var, j10, true);
    }

    @Override // androidx.compose.ui.layout.j0
    @qd.m
    public j0 x0() {
        androidx.compose.ui.node.v0 v0VarG6;
        if (!z()) {
            u0.a.i("LayoutCoordinate operations are only valid when isAttached is true");
        }
        androidx.compose.ui.node.m1 m1VarY6 = this.f34442a.l4().y6();
        if (m1VarY6 == null || (v0VarG6 = m1VarY6.g6()) == null) {
            return null;
        }
        return v0VarG6.X();
    }

    @Override // androidx.compose.ui.layout.j0
    public boolean z() {
        return this.f34442a.l4().z();
    }
}