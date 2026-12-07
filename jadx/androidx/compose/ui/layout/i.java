package androidx.compose.ui.layout;

import androidx.compose.runtime.a9;
import androidx.compose.ui.layout.t2;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ApproachMeasureScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJg\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u00102\u0019\u0010\u0017\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013¢\u0006\u0002\b\u00162\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0014\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0097\u0001¢\u0006\u0004\b\u001f\u0010 J\u0014\u0010\"\u001a\u00020\u001e*\u00020!H\u0097\u0001¢\u0006\u0004\b\"\u0010#J\u0014\u0010$\u001a\u00020\r*\u00020\u001dH\u0097\u0001¢\u0006\u0004\b$\u0010%J\u0014\u0010&\u001a\u00020\r*\u00020!H\u0097\u0001¢\u0006\u0004\b&\u0010'J\u0014\u0010(\u001a\u00020\u001d*\u00020\rH\u0097\u0001¢\u0006\u0004\b(\u0010)J\u0014\u0010*\u001a\u00020\u001d*\u00020\u001eH\u0097\u0001¢\u0006\u0004\b*\u0010 J\u0014\u0010+\u001a\u00020\u001d*\u00020!H\u0097\u0001¢\u0006\u0004\b+\u0010#J\u0014\u0010,\u001a\u00020!*\u00020\rH\u0097\u0001¢\u0006\u0004\b,\u0010-J\u0014\u0010.\u001a\u00020!*\u00020\u001eH\u0097\u0001¢\u0006\u0004\b.\u0010/J\u0014\u00100\u001a\u00020!*\u00020\u001dH\u0097\u0001¢\u0006\u0004\b0\u0010/J\u0014\u00103\u001a\u000202*\u000201H\u0097\u0001¢\u0006\u0004\b3\u00104J\u0014\u00107\u001a\u000206*\u000205H\u0097\u0001¢\u0006\u0004\b7\u00108J\u0014\u00109\u001a\u000205*\u000206H\u0097\u0001¢\u0006\u0004\b9\u00108JM\u0010:\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u00102\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0096\u0001¢\u0006\u0004\b:\u0010;R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010M\u001a\u00020F8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010PR\u0018\u0010W\u001a\u00020\n*\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020F8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010JR\u0014\u0010]\u001a\u00020Z8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0014\u0010_\u001a\u00020\u001e8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b<\u0010^R\u0014\u0010a\u001a\u00020\u001e8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b`\u0010^¨\u0006b"}, d2 = {"Landroidx/compose/ui/layout/i;", "Landroidx/compose/ui/layout/h;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/b1;", "Landroidx/compose/ui/node/h0;", "coordinator", "Landroidx/compose/ui/layout/f;", "approachNode", "<init>", "(Landroidx/compose/ui/node/h0;Landroidx/compose/ui/layout/f;)V", "Landroidx/compose/ui/layout/j0;", "O", "(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;", "", "width", "height", "", "Landroidx/compose/ui/layout/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/t2$a;", "placementBlock", "Landroidx/compose/ui/layout/g1;", "Ma", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/unit/i;", "", "va", "(F)F", "Landroidx/compose/ui/unit/a0;", "s8", "(J)F", "f8", "(F)I", "Ha", "(J)I", "I4", "(I)F", "K4", "H", "F1", "(I)J", "I1", "(F)J", "i0", "Landroidx/compose/ui/unit/l;", "Lo0/j;", "U4", "(Landroidx/compose/ui/unit/l;)Lo0/j;", "Landroidx/compose/ui/unit/m;", "Lo0/n;", "E5", "(J)J", "O0", "k9", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;", "a", "Landroidx/compose/ui/node/h0;", "w0", "()Landroidx/compose/ui/node/h0;", "b", "Landroidx/compose/ui/layout/f;", "t0", "()Landroidx/compose/ui/layout/f;", "y0", "(Landroidx/compose/ui/layout/f;)V", "", "c", "Z", "r0", "()Z", "x0", "(Z)V", "approachMeasureRequired", "Landroidx/compose/ui/unit/c;", "Z5", "()J", "lookaheadConstraints", "Landroidx/compose/ui/unit/v;", "i3", "lookaheadSize", "T", "(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/j0;", "lookaheadScopeCoordinates", "M7", "isLookingAhead", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "layoutDirection", "()F", "density", "s0", "fontScale", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nApproachMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApproachMeasureScope.kt\nandroidx/compose/ui/layout/ApproachMeasureScopeImpl\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n*L\n1#1,117:1\n115#2,5:118\n115#2,5:126\n57#2,2:132\n60#2:136\n1#3:123\n30#4:124\n80#5:125\n394#6:131\n395#6,2:134\n398#6:137\n*S KotlinDebug\n*F\n+ 1 ApproachMeasureScope.kt\nandroidx/compose/ui/layout/ApproachMeasureScopeImpl\n*L\n59#1:118,5\n79#1:126,5\n99#1:132,2\n99#1:136\n64#1:124\n64#1:125\n99#1:131\n99#1:134,2\n99#1:137\n*E\n"})
public final class i implements h, h1, b1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f34145d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.h0 f34146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private f f34147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34148c;

    /* JADX INFO: compiled from: ApproachMeasureScope.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR,\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0006\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013R-\u0010\u001c\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015¢\u0006\u0002\b\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"androidx/compose/ui/layout/i$a", "Landroidx/compose/ui/layout/g1;", "", "y", "()V", "", "a", "I", "getWidth", "()I", "width", "b", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "c", "Ljava/util/Map;", "w", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "d", "Lkotlin/jvm/functions/Function1;", "x", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f34149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f34150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<androidx.compose.ui.layout.a, Integer> f34151c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Function1<f3, Unit> f34152d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<t2.a, Unit> f34153e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ i f34154f;

        /* JADX WARN: Multi-variable type inference failed */
        a(int i10, int i11, Map<androidx.compose.ui.layout.a, Integer> map, Function1<? super f3, Unit> function1, Function1<? super t2.a, Unit> function12, i iVar) {
            this.f34153e = function12;
            this.f34154f = iVar;
            this.f34149a = i10;
            this.f34150b = i11;
            this.f34151c = map;
            this.f34152d = function1;
        }

        public static /* synthetic */ void a() {
        }

        @Override // androidx.compose.ui.layout.g1
        public int getHeight() {
            return this.f34150b;
        }

        @Override // androidx.compose.ui.layout.g1
        public int getWidth() {
            return this.f34149a;
        }

        @Override // androidx.compose.ui.layout.g1
        public Map<androidx.compose.ui.layout.a, Integer> w() {
            return this.f34151c;
        }

        @Override // androidx.compose.ui.layout.g1
        public Function1<f3, Unit> x() {
            return this.f34152d;
        }

        @Override // androidx.compose.ui.layout.g1
        public void y() {
            this.f34153e.invoke(this.f34154f.w0().F2());
        }
    }

    public i(@qd.l androidx.compose.ui.node.h0 h0Var, @qd.l f fVar) {
        this.f34146a = h0Var;
        this.f34147b = fVar;
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long E5(long j10) {
        return this.f34146a.E5(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long F1(int i10) {
        return this.f34146a.F1(i10);
    }

    @Override // androidx.compose.ui.unit.o
    @a9
    public float H(long j10) {
        return this.f34146a.H(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public int Ha(long j10) {
        return this.f34146a.Ha(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long I1(float f10) {
        return this.f34146a.I1(f10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float I4(int i10) {
        return this.f34146a.I4(i10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float K4(float f10) {
        return f10 / this.f34146a.a();
    }

    @Override // androidx.compose.ui.layout.b0
    public boolean M7() {
        return false;
    }

    @Override // androidx.compose.ui.layout.h1
    @qd.l
    public g1 Ma(int i10, int i11, @qd.l Map<androidx.compose.ui.layout.a, Integer> map, @qd.m Function1<? super f3, Unit> function1, @qd.l Function1<? super t2.a, Unit> function12) {
        if (!((i10 & (-16777216)) == 0 && ((-16777216) & i11) == 0)) {
            u0.a.i("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(i10, i11, map, function1, function12, this);
    }

    @Override // androidx.compose.ui.layout.b1
    @qd.l
    public j0 O(@qd.l j0 j0Var) {
        z0 z0VarN4;
        if (j0Var instanceof z0) {
            return j0Var;
        }
        if (j0Var instanceof androidx.compose.ui.node.m1) {
            androidx.compose.ui.node.v0 v0VarG6 = ((androidx.compose.ui.node.m1) j0Var).g6();
            return (v0VarG6 == null || (z0VarN4 = v0VarG6.n4()) == null) ? j0Var : z0VarN4;
        }
        u0.a.h("Unsupported LayoutCoordinates");
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long O0(long j10) {
        return this.f34146a.O0(j10);
    }

    @Override // androidx.compose.ui.layout.b1
    @qd.l
    public j0 T(@qd.l t2.a aVar) {
        androidx.compose.ui.node.m1 m1VarI0;
        androidx.compose.ui.node.l0 l0VarT0 = this.f34146a.C5().t0();
        if (l0VarT0 == null) {
            u0.a.h("Error: Requesting LookaheadScopeCoordinates is not permitted from outside of a LookaheadScope.");
            throw new KotlinNothingValueException();
        }
        if (!l0VarT0.p1()) {
            return l0VarT0.H0();
        }
        androidx.compose.ui.node.l0 l0VarL0 = l0VarT0.L0();
        return (l0VarL0 == null || (m1VarI0 = l0VarL0.i0()) == null) ? l0VarT0.W().get(0).H0() : m1VarI0;
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    @qd.l
    public o0.j U4(@qd.l androidx.compose.ui.unit.l lVar) {
        return this.f34146a.U4(lVar);
    }

    @Override // androidx.compose.ui.layout.c
    public long Z5() {
        androidx.compose.ui.unit.c cVarNa = this.f34146a.na();
        if (cVarNa != null) {
            return cVarNa.x();
        }
        u0.a.h("Error: Lookahead constraints requested before lookahead measure.");
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f34146a.a();
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public int f8(float f10) {
        return this.f34146a.f8(f10);
    }

    @Override // androidx.compose.ui.layout.b0
    @qd.l
    public androidx.compose.ui.unit.x getLayoutDirection() {
        return this.f34146a.getLayoutDirection();
    }

    @Override // androidx.compose.ui.unit.o
    @a9
    public long i0(float f10) {
        return this.f34146a.i0(f10);
    }

    @Override // androidx.compose.ui.layout.c
    public long i3() {
        androidx.compose.ui.node.v0 v0VarG6 = this.f34146a.g6();
        Intrinsics.m(v0VarG6);
        g1 g1VarZ2 = v0VarG6.z2();
        return (((long) g1VarZ2.getWidth()) << 32) | (((long) g1VarZ2.getHeight()) & 4294967295L);
    }

    @Override // androidx.compose.ui.layout.h1
    @qd.l
    public g1 k9(int i10, int i11, @qd.l Map<androidx.compose.ui.layout.a, Integer> map, @qd.l Function1<? super t2.a, Unit> function1) {
        return this.f34146a.Ma(i10, i11, map, null, function1);
    }

    public final boolean r0() {
        return this.f34148c;
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f34146a.s0();
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float s8(long j10) {
        return this.f34146a.s8(j10);
    }

    @qd.l
    public final f t0() {
        return this.f34147b;
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float va(float f10) {
        return this.f34146a.a() * f10;
    }

    @qd.l
    public final androidx.compose.ui.node.h0 w0() {
        return this.f34146a;
    }

    public final void x0(boolean z10) {
        this.f34148c = z10;
    }

    public final void y0(@qd.l f fVar) {
        this.f34147b = fVar;
    }
}