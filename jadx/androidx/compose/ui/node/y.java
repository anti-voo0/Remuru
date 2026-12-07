package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.a4;
import androidx.compose.ui.graphics.c4;
import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.node.m1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InnerNodeCoordinator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u0000 I2\u00020\u0001:\u0002JKB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J'\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ:\u0010#\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0019\u0010\"\u001a\u0015\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001f¢\u0006\u0002\b!H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J!\u0010,\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\b\u0010+\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b,\u0010-J7\u00108\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109R\u001a\u0010?\u001a\u00020:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R.\u0010H\u001a\u0004\u0018\u00010@2\b\u0010A\u001a\u0004\u0018\u00010@8\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006L"}, d2 = {"Landroidx/compose/ui/node/y;", "Landroidx/compose/ui/node/m1;", "Landroidx/compose/ui/node/l0;", "layoutNode", "<init>", "(Landroidx/compose/ui/node/l0;)V", "", "la", "()V", "c5", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/t2;", "Z0", "(J)Landroidx/compose/ui/layout/t2;", "", "height", "U0", "(I)I", "width", "K0", "Y0", "r0", "Landroidx/compose/ui/unit/r;", "position", "", "zIndex", "Landroidx/compose/ui/graphics/layer/c;", "layer", "B1", "(JFLandroidx/compose/ui/graphics/layer/c;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/j3;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "C1", "(JFLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "R1", "(Landroidx/compose/ui/layout/a;)I", "Landroidx/compose/ui/graphics/z1;", "canvas", "graphicsLayer", "j8", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V", "Landroidx/compose/ui/node/m1$f;", "hitTestSource", "Lo0/g;", "pointerPosition", "Landroidx/compose/ui/node/w;", "hitTestResult", "Landroidx/compose/ui/input/pointer/t0;", "pointerType", "", "isInLayer", "e7", "(Landroidx/compose/ui/node/m1$f;JLandroidx/compose/ui/node/w;IZ)V", "Landroidx/compose/ui/node/o2;", "H2", "Landroidx/compose/ui/node/o2;", "ja", "()Landroidx/compose/ui/node/o2;", "tail", "Landroidx/compose/ui/node/v0;", "value", "I2", "Landroidx/compose/ui/node/v0;", "g6", "()Landroidx/compose/ui/node/v0;", "T8", "(Landroidx/compose/ui/node/v0;)V", "lookaheadDelegate", "J2", "b", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nInnerNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator\n+ 2 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n+ 3 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 7 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n*L\n1#1,260:1\n345#2,2:261\n213#3:263\n424#4,8:264\n424#4,8:273\n209#4,7:284\n1#5:272\n139#6:281\n238#7,2:282\n240#7,2:291\n*S KotlinDebug\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator\n*L\n122#1:261,2\n125#1:263\n125#1:264,8\n177#1:273,8\n215#1:284,7\n203#1:281\n211#1:282,2\n211#1:291,2\n*E\n"})
public final class y extends m1 {

    @qd.l
    public static final a J2 = new a();
    public static final int K2 = 0;

    @qd.l
    private static final a4 L2;

    @qd.l
    private final o2 H2;

    @qd.m
    private v0 I2;

    /* JADX INFO: compiled from: InnerNodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/node/y$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/a4;", "innerBoundsPaint", "Landroidx/compose/ui/graphics/a4;", "a", "()Landroidx/compose/ui/graphics/a4;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final a4 a() {
            return y.L2;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: InnerNodeCoordinator.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/node/y$b;", "Landroidx/compose/ui/node/v0;", "<init>", "(Landroidx/compose/ui/node/y;)V", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/t2;", "Z0", "(J)Landroidx/compose/ui/layout/t2;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "R1", "(Landroidx/compose/ui/layout/a;)I", "", "r4", "()V", "height", "U0", "(I)I", "width", "K0", "Y0", "r0", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nInnerNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator$LookaheadDelegateImpl\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n+ 3 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,260:1\n512#2,2:261\n514#2:272\n213#3:263\n424#4,8:264\n1#5:273\n*S KotlinDebug\n*F\n+ 1 InnerNodeCoordinator.kt\nandroidx/compose/ui/node/InnerNodeCoordinator$LookaheadDelegateImpl\n*L\n76#1:261,2\n76#1:272\n79#1:263\n79#1:264,8\n*E\n"})
    private final class b extends v0 {
        public b() {
            super(y.this);
        }

        @Override // androidx.compose.ui.node.v0, androidx.compose.ui.layout.a0
        public int K0(int i10) {
            return C5().D1(i10);
        }

        @Override // androidx.compose.ui.node.u0
        public int R1(@qd.l androidx.compose.ui.layout.a aVar) {
            Integer num = ((x0) l2()).O().get(aVar);
            int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
            b4().l0(aVar, iIntValue);
            return iIntValue;
        }

        @Override // androidx.compose.ui.node.v0, androidx.compose.ui.layout.a0
        public int U0(int i10) {
            return C5().E1(i10);
        }

        @Override // androidx.compose.ui.node.v0, androidx.compose.ui.layout.a0
        public int Y0(int i10) {
            return C5().A1(i10);
        }

        @Override // androidx.compose.ui.layout.e1
        @qd.l
        public androidx.compose.ui.layout.t2 Z0(long j10) {
            J1(j10);
            androidx.compose.runtime.collection.d<l0> dVarT0 = C5().T0();
            Object[] objArr = dVarT0.f29587a;
            int iJ = dVarT0.J();
            for (int i10 = 0; i10 < iJ; i10++) {
                x0 x0VarS0 = ((l0) objArr[i10]).s0();
                Intrinsics.m(x0VarS0);
                x0VarS0.L4(l0.g.NotUsed);
            }
            E4(C5().s().a(this, C5().U(), j10));
            return this;
        }

        @Override // androidx.compose.ui.node.v0, androidx.compose.ui.layout.a0
        public int r0(int i10) {
            return C5().z1(i10);
        }

        @Override // androidx.compose.ui.node.v0
        protected void r4() {
            x0 x0VarS0 = C5().s0();
            Intrinsics.m(x0VarS0);
            x0VarS0.q4();
        }
    }

    static {
        androidx.compose.ui.graphics.t0 t0Var = new androidx.compose.ui.graphics.t0();
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        t0Var.R(androidx.compose.ui.graphics.h2.i());
        t0Var.setStrokeWidth(1.0f);
        c4.f32229b.getClass();
        t0Var.q(c4.b());
        L2 = t0Var;
    }

    public y(@qd.l l0 l0Var) {
        super(l0Var);
        o2 o2Var = new o2();
        this.H2 = o2Var;
        o2Var.fc(this);
        this.I2 = l0Var.t0() != null ? new b() : null;
    }

    private final void la() {
        if (p3()) {
            return;
        }
        C5().v0().s4();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.node.m1, androidx.compose.ui.layout.t2
    public void B1(long j10, float f10, @qd.l androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
        super.B1(j10, f10, cVar);
        la();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.node.m1, androidx.compose.ui.layout.t2
    public void C1(long j10, float f10, @qd.m Function1<? super j3, Unit> function1) throws Throwable {
        super.C1(j10, f10, function1);
        la();
    }

    @Override // androidx.compose.ui.layout.a0
    public int K0(int i10) {
        return C5().B1(i10);
    }

    @Override // androidx.compose.ui.node.u0
    public int R1(@qd.l androidx.compose.ui.layout.a aVar) {
        v0 v0Var = this.I2;
        if (v0Var != null) {
            return v0Var.R1(aVar);
        }
        Integer num = (Integer) ((b1) l2()).O().get(aVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.node.m1
    protected void T8(@qd.m v0 v0Var) {
        this.I2 = v0Var;
    }

    @Override // androidx.compose.ui.layout.a0
    public int U0(int i10) {
        return C5().C1(i10);
    }

    @Override // androidx.compose.ui.layout.a0
    public int Y0(int i10) {
        return C5().y1(i10);
    }

    @Override // androidx.compose.ui.layout.e1
    @qd.l
    public androidx.compose.ui.layout.t2 Z0(long j10) throws Throwable {
        if (q5()) {
            v0 v0Var = this.I2;
            Intrinsics.m(v0Var);
            j10 = v0Var.e4();
        }
        J1(j10);
        androidx.compose.runtime.collection.d<l0> dVarT0 = C5().T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((l0) objArr[i10]).v0().Z4(l0.g.NotUsed);
        }
        U8(C5().s().a(this, C5().V(), j10));
        Q7();
        return this;
    }

    @Override // androidx.compose.ui.node.m1
    public void c5() {
        if (this.I2 == null) {
            this.I2 = new b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // androidx.compose.ui.node.m1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e7(@qd.l m1.f fVar, long j10, @qd.l w wVar, int i10, boolean z10) {
        int i11;
        boolean z11;
        boolean z12;
        boolean z13 = false;
        if (fVar.e(C5())) {
            if (!da(j10)) {
                androidx.compose.ui.input.pointer.t0.f33964b.getClass();
                i11 = i10;
                if (i11 != androidx.compose.ui.input.pointer.t0.d() || (Float.floatToRawIntBits(L4(j10, j6())) & Integer.MAX_VALUE) >= 2139095040) {
                }
                if (z11) {
                    int i12 = wVar.f34849c;
                    androidx.compose.runtime.collection.d<l0> dVarR0 = C5().R0();
                    Object[] objArr = dVarR0.f29587a;
                    int iJ = dVarR0.J() - 1;
                    while (iJ >= 0) {
                        l0 l0Var = (l0) objArr[iJ];
                        if (l0Var.b0()) {
                            int i13 = i11;
                            z12 = z13;
                            fVar.d(l0Var, j10, wVar, i13, z12);
                            boolean z14 = wVar.z();
                            if (androidx.compose.ui.l.f34036m) {
                                if (z14 && !fVar.c(wVar, l0Var)) {
                                    break;
                                }
                            } else if (!z14) {
                                continue;
                            } else if (!l0Var.H0().j9()) {
                                break;
                            } else {
                                wVar.b();
                            }
                        } else {
                            z12 = z13;
                        }
                        iJ--;
                        z13 = z12;
                        i11 = i10;
                    }
                    wVar.f34849c = i12;
                    return;
                }
                return;
            }
            i11 = i10;
            z13 = z10;
            z11 = true;
            if (z11) {
            }
        } else {
            i11 = i10;
        }
        z11 = false;
        z13 = z10;
        if (z11) {
        }
    }

    @Override // androidx.compose.ui.node.m1
    @qd.m
    public v0 g6() {
        return this.I2;
    }

    @Override // androidx.compose.ui.node.m1
    public void j8(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.m androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
        z1 z1VarC = p0.c(C5());
        androidx.compose.runtime.collection.d<l0> dVarR0 = C5().R0();
        Object[] objArr = dVarR0.f29587a;
        int iJ = dVarR0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var = (l0) objArr[i10];
            if (l0Var.b0()) {
                l0Var.J(z1Var, cVar);
            }
        }
        if (z1VarC.V()) {
            Z4(z1Var, L2);
        }
    }

    @qd.l
    public o2 ja() {
        return this.H2;
    }

    @Override // androidx.compose.ui.node.m1
    public g0.d q6() {
        return this.H2;
    }

    @Override // androidx.compose.ui.layout.a0
    public int r0(int i10) {
        return C5().x1(i10);
    }
}