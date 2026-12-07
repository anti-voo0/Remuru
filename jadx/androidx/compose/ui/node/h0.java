package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.a4;
import androidx.compose.ui.graphics.c4;
import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.layout.f3;
import androidx.compose.ui.layout.t2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutModifierNodeCoordinator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 R2\u00020\u0001:\u0002STB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J'\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J:\u0010%\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0019\u0010$\u001a\u0015\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\b\u0018\u00010!¢\u0006\u0002\b#H\u0014¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J!\u0010.\u001a\u00020\b2\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b.\u0010/R*\u00107\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00048\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010>\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R.\u0010F\u001a\u0004\u0018\u00010?2\b\u00100\u001a\u0004\u0018\u00010?8\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0011\u0010Q\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006U"}, d2 = {"Landroidx/compose/ui/node/h0;", "Landroidx/compose/ui/node/m1;", "Landroidx/compose/ui/node/l0;", "layoutNode", "Landroidx/compose/ui/node/g0;", "measureNode", "<init>", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/g0;)V", "", "wa", "()V", "c5", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/t2;", "Z0", "(J)Landroidx/compose/ui/layout/t2;", "", "height", "U0", "(I)I", "Y0", "width", "K0", "r0", "Landroidx/compose/ui/unit/r;", "position", "", "zIndex", "Landroidx/compose/ui/graphics/layer/c;", "layer", "B1", "(JFLandroidx/compose/ui/graphics/layer/c;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/j3;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "C1", "(JFLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "R1", "(Landroidx/compose/ui/layout/a;)I", "Landroidx/compose/ui/graphics/z1;", "canvas", "graphicsLayer", "j8", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V", "value", "H2", "Landroidx/compose/ui/node/g0;", "la", "()Landroidx/compose/ui/node/g0;", "za", "(Landroidx/compose/ui/node/g0;)V", "layoutModifierNode", "I2", "Landroidx/compose/ui/unit/c;", "na", "()Landroidx/compose/ui/unit/c;", "Aa", "(Landroidx/compose/ui/unit/c;)V", "lookaheadConstraints", "Landroidx/compose/ui/node/v0;", "J2", "Landroidx/compose/ui/node/v0;", "g6", "()Landroidx/compose/ui/node/v0;", "T8", "(Landroidx/compose/ui/node/v0;)V", "lookaheadDelegate", "Landroidx/compose/ui/layout/i;", "K2", "Landroidx/compose/ui/layout/i;", "approachMeasureScope", "Landroidx/compose/ui/g0$d;", "q6", "()Landroidx/compose/ui/g0$d;", "tail", "sa", "()Landroidx/compose/ui/node/m1;", "wrappedNonNull", "L2", "b", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nLayoutModifierNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n*L\n1#1,319:1\n115#2:320\n115#2:322\n247#3:321\n247#3:323\n1#4:324\n345#5,2:325\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator\n*L\n77#1:320\n47#1:322\n77#1:321\n47#1:323\n157#1:325,2\n*E\n"})
public final class h0 extends m1 {

    @qd.l
    public static final a L2 = new a();
    public static final int M2 = 0;

    @qd.l
    private static final a4 N2;

    @qd.l
    private g0 H2;

    @qd.m
    private androidx.compose.ui.unit.c I2;

    @qd.m
    private v0 J2;

    @qd.m
    private androidx.compose.ui.layout.i K2;

    /* JADX INFO: compiled from: LayoutModifierNodeCoordinator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/node/h0$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/a4;", "modifierBoundsPaint", "Landroidx/compose/ui/graphics/a4;", "a", "()Landroidx/compose/ui/graphics/a4;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final a4 a() {
            return h0.N2;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LayoutModifierNodeCoordinator.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/node/h0$b;", "Landroidx/compose/ui/node/v0;", "<init>", "(Landroidx/compose/ui/node/h0;)V", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/t2;", "Z0", "(J)Landroidx/compose/ui/layout/t2;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "R1", "(Landroidx/compose/ui/layout/a;)I", "height", "U0", "(I)I", "Y0", "width", "K0", "r0", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLayoutModifierNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegate\n*L\n1#1,319:1\n512#2,3:320\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinator$LookaheadDelegateForLayoutModifierNode\n*L\n90#1:320,3\n*E\n"})
    private final class b extends v0 {
        public b() {
            super(h0.this);
        }

        @Override // androidx.compose.ui.node.v0, androidx.compose.ui.layout.a0
        public int K0(int i10) {
            g0 g0VarLa = h0.this.la();
            v0 v0VarG6 = h0.this.sa().g6();
            Intrinsics.m(v0VarG6);
            return g0VarLa.q0(this, v0VarG6, i10);
        }

        @Override // androidx.compose.ui.node.u0
        public int R1(@qd.l androidx.compose.ui.layout.a aVar) {
            int iB = i0.b(this, aVar);
            b4().l0(aVar, iB);
            return iB;
        }

        @Override // androidx.compose.ui.node.v0, androidx.compose.ui.layout.a0
        public int U0(int i10) {
            g0 g0VarLa = h0.this.la();
            v0 v0VarG6 = h0.this.sa().g6();
            Intrinsics.m(v0VarG6);
            return g0VarLa.Y(this, v0VarG6, i10);
        }

        @Override // androidx.compose.ui.node.v0, androidx.compose.ui.layout.a0
        public int Y0(int i10) {
            g0 g0VarLa = h0.this.la();
            v0 v0VarG6 = h0.this.sa().g6();
            Intrinsics.m(v0VarG6);
            return g0VarLa.b0(this, v0VarG6, i10);
        }

        @Override // androidx.compose.ui.layout.e1
        @qd.l
        public androidx.compose.ui.layout.t2 Z0(long j10) {
            h0 h0Var = h0.this;
            J1(j10);
            h0Var.Aa(androidx.compose.ui.unit.c.a(j10));
            g0 g0VarLa = h0Var.la();
            v0 v0VarG6 = h0Var.sa().g6();
            Intrinsics.m(v0VarG6);
            E4(g0VarLa.i(this, v0VarG6, j10));
            return this;
        }

        @Override // androidx.compose.ui.node.v0, androidx.compose.ui.layout.a0
        public int r0(int i10) {
            g0 g0VarLa = h0.this.la();
            v0 v0VarG6 = h0.this.sa().g6();
            Intrinsics.m(v0VarG6);
            return g0VarLa.j0(this, v0VarG6, i10);
        }
    }

    /* JADX INFO: compiled from: LayoutModifierNodeCoordinator.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R'\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0013¢\u0006\u0002\b\u00158VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"androidx/compose/ui/node/h0$c", "Landroidx/compose/ui/layout/g1;", "", "y", "()V", "", "b", "I", "getWidth", "()I", "width", "c", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "w", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "x", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements androidx.compose.ui.layout.g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ androidx.compose.ui.layout.g1 f34606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f34607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f34608c;

        c(androidx.compose.ui.layout.g1 g1Var, h0 h0Var) {
            this.f34606a = g1Var;
            v0 v0VarG6 = h0Var.g6();
            Intrinsics.m(v0VarG6);
            this.f34607b = v0VarG6.w1();
            v0 v0VarG62 = h0Var.g6();
            Intrinsics.m(v0VarG62);
            this.f34608c = v0VarG62.t1();
        }

        @Override // androidx.compose.ui.layout.g1
        public int getHeight() {
            return this.f34608c;
        }

        @Override // androidx.compose.ui.layout.g1
        public int getWidth() {
            return this.f34607b;
        }

        @Override // androidx.compose.ui.layout.g1
        public Map<androidx.compose.ui.layout.a, Integer> w() {
            return this.f34606a.w();
        }

        @Override // androidx.compose.ui.layout.g1
        public Function1<f3, Unit> x() {
            return this.f34606a.x();
        }

        @Override // androidx.compose.ui.layout.g1
        public void y() {
            this.f34606a.y();
        }
    }

    static {
        androidx.compose.ui.graphics.t0 t0Var = new androidx.compose.ui.graphics.t0();
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        t0Var.R(androidx.compose.ui.graphics.h2.b());
        t0Var.setStrokeWidth(1.0f);
        c4.f32229b.getClass();
        t0Var.q(c4.b());
        N2 = t0Var;
    }

    public h0(@qd.l l0 l0Var, @qd.l g0 g0Var) {
        super(l0Var);
        this.H2 = g0Var;
        this.J2 = l0Var.t0() != null ? new b() : null;
        this.K2 = (g0Var.z().Eb() & 512) != 0 ? new androidx.compose.ui.layout.i(this, (androidx.compose.ui.layout.f) g0Var) : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void wa() {
        boolean z10;
        if (p3()) {
            return;
        }
        U7();
        m1 m1VarSa = sa();
        androidx.compose.ui.layout.i iVar = this.K2;
        if (iVar != null) {
            androidx.compose.ui.layout.f fVarT0 = iVar.t0();
            t2.a aVarF2 = F2();
            v0 v0Var = this.J2;
            Intrinsics.m(v0Var);
            if (fVarT0.ub(aVarF2, v0Var.n4()) || iVar.r0()) {
                z10 = false;
                m1VarSa.G8(z10);
            } else {
                long jU1 = u1();
                v0 v0Var2 = this.J2;
                if (androidx.compose.ui.unit.v.g(jU1, v0Var2 != null ? androidx.compose.ui.unit.v.b(v0Var2.p4()) : null)) {
                    long jU12 = m1VarSa.u1();
                    v0 v0VarG6 = m1VarSa.g6();
                    if (androidx.compose.ui.unit.v.g(jU12, v0VarG6 != null ? androidx.compose.ui.unit.v.b(v0VarG6.p4()) : null)) {
                        z10 = true;
                    }
                    m1VarSa.G8(z10);
                }
            }
        }
        m1VarSa.L3(n3());
        z2().y();
        m1VarSa.L3(false);
        m1VarSa.G8(false);
    }

    public final void Aa(@qd.m androidx.compose.ui.unit.c cVar) {
        this.I2 = cVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.node.m1, androidx.compose.ui.layout.t2
    public void B1(long j10, float f10, @qd.l androidx.compose.ui.graphics.layer.c cVar) throws Throwable {
        super.B1(j10, f10, cVar);
        wa();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.node.m1, androidx.compose.ui.layout.t2
    public void C1(long j10, float f10, @qd.m Function1<? super j3, Unit> function1) throws Throwable {
        super.C1(j10, f10, function1);
        wa();
    }

    @Override // androidx.compose.ui.layout.a0
    public int K0(int i10) {
        androidx.compose.ui.layout.i iVar = this.K2;
        return iVar != null ? iVar.t0().F4(iVar, sa(), i10) : this.H2.q0(this, sa(), i10);
    }

    @Override // androidx.compose.ui.node.u0
    public int R1(@qd.l androidx.compose.ui.layout.a aVar) {
        v0 v0Var = this.J2;
        return v0Var != null ? v0Var.a4(aVar) : i0.b(this, aVar);
    }

    @Override // androidx.compose.ui.node.m1
    protected void T8(@qd.m v0 v0Var) {
        this.J2 = v0Var;
    }

    @Override // androidx.compose.ui.layout.a0
    public int U0(int i10) {
        androidx.compose.ui.layout.i iVar = this.K2;
        return iVar != null ? iVar.t0().q8(iVar, sa(), i10) : this.H2.Y(this, sa(), i10);
    }

    @Override // androidx.compose.ui.layout.a0
    public int Y0(int i10) {
        androidx.compose.ui.layout.i iVar = this.K2;
        return iVar != null ? iVar.t0().a4(iVar, sa(), i10) : this.H2.b0(this, sa(), i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    @Override // androidx.compose.ui.layout.e1
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public androidx.compose.ui.layout.t2 Z0(long j10) throws Throwable {
        androidx.compose.ui.layout.g1 g1VarI;
        if (q5()) {
            androidx.compose.ui.unit.c cVar = this.I2;
            if (cVar == null) {
                throw new IllegalArgumentException("Lookahead constraints cannot be null in approach pass.");
            }
            j10 = cVar.x();
        }
        J1(j10);
        androidx.compose.ui.layout.i iVar = this.K2;
        if (iVar != null) {
            androidx.compose.ui.layout.f fVarT0 = iVar.t0();
            iVar.x0(fVarT0.T8(iVar.i3()) || !androidx.compose.ui.unit.c.f(j10, this.I2));
            if (!iVar.r0()) {
                sa().B8(true);
            }
            g1VarI = fVarT0.b3(iVar, sa(), j10);
            sa().B8(false);
            int width = g1VarI.getWidth();
            v0 v0Var = this.J2;
            Intrinsics.m(v0Var);
            if (width == v0Var.w1()) {
                int height = g1VarI.getHeight();
                v0 v0Var2 = this.J2;
                Intrinsics.m(v0Var2);
                boolean z10 = height == v0Var2.t1();
                if (!iVar.r0()) {
                    long jU1 = sa().u1();
                    v0 v0VarG6 = sa().g6();
                    if (androidx.compose.ui.unit.v.g(jU1, v0VarG6 != null ? androidx.compose.ui.unit.v.b(v0VarG6.p4()) : null) && !z10) {
                        g1VarI = new c(g1VarI, this);
                    }
                }
            }
        } else {
            g1VarI = this.H2.i(this, sa(), j10);
        }
        U8(g1VarI);
        Q7();
        return this;
    }

    @Override // androidx.compose.ui.node.m1
    public void c5() {
        if (this.J2 == null) {
            this.J2 = new b();
        }
    }

    @Override // androidx.compose.ui.node.m1
    @qd.m
    public v0 g6() {
        return this.J2;
    }

    @Override // androidx.compose.ui.node.m1
    public void j8(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.m androidx.compose.ui.graphics.layer.c cVar) {
        m1 m1VarV6;
        sa().N4(z1Var, cVar);
        if (!p0.c(C5()).V() || (m1VarV6 = v6()) == null) {
            return;
        }
        if (androidx.compose.ui.unit.v.h(u1(), m1VarV6.u1())) {
            long jL2 = m1VarV6.L2();
            androidx.compose.ui.unit.r.f37255b.getClass();
            if (androidx.compose.ui.unit.r.k(jL2, androidx.compose.ui.unit.r.f37256c)) {
                return;
            }
        }
        Z4(z1Var, N2);
    }

    @qd.l
    public final g0 la() {
        return this.H2;
    }

    @qd.m
    public final androidx.compose.ui.unit.c na() {
        return this.I2;
    }

    @Override // androidx.compose.ui.node.m1
    @qd.l
    public g0.d q6() {
        return this.H2.z();
    }

    @Override // androidx.compose.ui.layout.a0
    public int r0(int i10) {
        androidx.compose.ui.layout.i iVar = this.K2;
        return iVar != null ? iVar.t0().e4(iVar, sa(), i10) : this.H2.j0(this, sa(), i10);
    }

    @qd.l
    public final m1 sa() {
        m1 m1VarV6 = v6();
        Intrinsics.m(m1VarV6);
        return m1VarV6;
    }

    public final void za(@qd.l g0 g0Var) {
        if (!Intrinsics.g(g0Var, this.H2)) {
            if ((g0Var.z().Eb() & 512) != 0) {
                androidx.compose.ui.layout.f fVar = (androidx.compose.ui.layout.f) g0Var;
                androidx.compose.ui.layout.i iVar = this.K2;
                if (iVar != null) {
                    iVar.y0(fVar);
                } else {
                    iVar = new androidx.compose.ui.layout.i(this, fVar);
                }
                this.K2 = iVar;
            } else {
                this.K2 = null;
            }
        }
        this.H2 = g0Var;
    }
}