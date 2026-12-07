package androidx.compose.ui.graphics;

import androidx.compose.runtime.snapshots.m;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GraphicsLayerModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B \u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0013\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0006*\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR3\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\nR\u001a\u0010%\u001a\u00020 8\u0016X\u0096D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$¨\u0006("}, d2 = {"Landroidx/compose/ui/graphics/v1;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/g0$d;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/j3;", "", "Lkotlin/ExtensionFunctionType;", "layerBlock", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "hc", "()V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "p", "Lkotlin/jvm/functions/Function1;", "gc", "()Lkotlin/jvm/functions/Function1;", "ic", "", "q", "Z", "q6", "()Z", "isImportantForBounds", "Ib", "shouldAutoInvalidate", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nGraphicsLayerModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerModifier.kt\nandroidx/compose/ui/graphics/BlockGraphicsLayerModifier\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,885:1\n83#2:886\n614#3,7:887\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerModifier.kt\nandroidx/compose/ui/graphics/BlockGraphicsLayerModifier\n*L\n737#1:886\n756#1:887,7\n*E\n"})
public final class v1 extends g0.d implements androidx.compose.ui.node.g0, androidx.compose.ui.node.k2 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f33000r = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super j3, Unit> f33001p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f33002q;

    /* JADX INFO: compiled from: GraphicsLayerModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2 f33003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v1 f33004c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.ui.layout.t2 t2Var, v1 v1Var) {
            super(1);
            this.f33003b = t2Var;
            this.f33004c = v1Var;
        }

        public final void d(t2.a aVar) {
            t2.a.F0(aVar, this.f33003b, 0, 0, 0.0f, this.f33004c.gc(), 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    public v1(@qd.l Function1<? super j3, Unit> function1) {
        this.f33001p = function1;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return false;
    }

    @qd.l
    public final Function1<j3, Unit> gc() {
        return this.f33001p;
    }

    public final void hc() throws Throwable {
        androidx.compose.ui.node.j0.f(this, this.f33001p);
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new a(t2VarZ0, this), 4, null);
    }

    public final void ic(@qd.l Function1<? super j3, Unit> function1) {
        this.f33001p = function1;
    }

    @Override // androidx.compose.ui.node.k2
    public boolean q6() {
        return this.f33002q;
    }

    @qd.l
    public String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f33001p + ')';
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        boolean zV5;
        j5 j5VarW4;
        if (androidx.compose.ui.l.f34031h) {
            androidx.compose.ui.node.m1 m1VarU = androidx.compose.ui.node.k.u(this, 2);
            if (m1VarU.u6()) {
                j5 j5VarQ5 = m1VarU.Q5();
                zV5 = m1VarU.v5();
                j5VarW4 = j5VarQ5;
            } else {
                if (i3.f32545a == null) {
                    i3.f32545a = new e5();
                } else {
                    e5 e5Var = i3.f32545a;
                    Intrinsics.m(e5Var);
                    e5Var.G();
                }
                e5 e5Var2 = i3.f32545a;
                Intrinsics.m(e5Var2);
                e5Var2.L(m1VarU.C5().a());
                e5Var2.S(androidx.compose.ui.unit.w.h(m1VarU.b()));
                m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
                androidx.compose.runtime.snapshots.m mVarG = aVar.g();
                Function1 function1L = mVarG != null ? mVarG.l() : null;
                androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
                try {
                    this.f33001p.invoke(e5Var2);
                    Unit unit = Unit.f107790a;
                    aVar.z(mVarG, mVarM, function1L);
                    j5VarW4 = e5Var2.w4();
                    zV5 = e5Var2.d();
                } catch (Throwable th) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th;
                }
            }
            if (zV5) {
                androidx.compose.ui.semantics.h0.Z1(k0Var, j5VarW4);
            }
        }
    }
}