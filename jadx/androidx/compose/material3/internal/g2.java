package androidx.compose.material3.internal;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003Bg\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012H\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001b\u001a\u00020\u001a*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"Rd\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Landroidx/compose/material3/internal/g2;", "T", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/material3/internal/a0;", "state", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/v;", "Lkotlin/ParameterName;", "name", "size", "Landroidx/compose/ui/unit/c;", "constraints", "Lkotlin/Pair;", "Landroidx/compose/material3/internal/z1;", "anchors", "Landroidx/compose/foundation/gestures/u3;", "orientation", "<init>", "(Landroidx/compose/material3/internal/a0;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/gestures/u3;)V", "", "Qb", "()V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "p", "Landroidx/compose/material3/internal/a0;", "kc", "()Landroidx/compose/material3/internal/a0;", "pc", "(Landroidx/compose/material3/internal/a0;)V", "q", "Lkotlin/jvm/functions/Function2;", "ic", "()Lkotlin/jvm/functions/Function2;", "nc", "(Lkotlin/jvm/functions/Function2;)V", "r", "Landroidx/compose/foundation/gestures/u3;", "jc", "()Landroidx/compose/foundation/gestures/u3;", "oc", "(Landroidx/compose/foundation/gestures/u3;)V", "", "s", "Z", "didLookahead", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/DraggableAnchorsNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,868:1\n30#2:869\n80#3:870\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/DraggableAnchorsNode\n*L\n842#1:869\n842#1:870\n*E\n"})
final class g2<T> extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private a0<T> f23262p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.c, ? extends Pair<? extends z1<T>, ? extends T>> f23263q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.gestures.u3 f23264r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f23265s;

    public g2(@qd.l a0<T> a0Var, @qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.c, ? extends Pair<? extends z1<T>, ? extends T>> function2, @qd.l androidx.compose.foundation.gestures.u3 u3Var) {
        this.f23262p = a0Var;
        this.f23263q = function2;
        this.f23264r = u3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit lc(androidx.compose.ui.layout.h1 h1Var, g2 g2Var, final androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        final float fC = h1Var.M7() ? g2Var.f23262p.u().c(g2Var.f23262p.F()) : g2Var.f23262p.K();
        androidx.compose.foundation.gestures.u3 u3Var = g2Var.f23264r;
        final float f10 = u3Var == androidx.compose.foundation.gestures.u3.Horizontal ? fC : 0.0f;
        if (u3Var != androidx.compose.foundation.gestures.u3.Vertical) {
            fC = 0.0f;
        }
        aVar.Q0(new Function1() { // from class: androidx.compose.material3.internal.f2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g2.mc(t2Var, f10, fC, (t2.a) obj);
            }
        });
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mc(androidx.compose.ui.layout.t2 t2Var, float f10, float f11, t2.a aVar) {
        t2.a.P(aVar, t2Var, MathKt.L0(f10), MathKt.L0(f11), 0.0f, 4, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        this.f23265s = false;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l final androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        if (!h1Var.M7() || !this.f23265s) {
            Pair<? extends z1<T>, ? extends T> pairInvoke = this.f23263q.invoke(androidx.compose.ui.unit.v.b((((long) t2VarZ0.t1()) & 4294967295L) | (((long) t2VarZ0.w1()) << 32)), androidx.compose.ui.unit.c.a(j10));
            this.f23262p.U(pairInvoke.e(), pairInvoke.f());
        }
        this.f23265s = h1Var.M7() || this.f23265s;
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.material3.internal.e2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g2.lc(h1Var, this, t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    @qd.l
    public final Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.c, Pair<z1<T>, T>> ic() {
        return this.f23263q;
    }

    @qd.l
    public final androidx.compose.foundation.gestures.u3 jc() {
        return this.f23264r;
    }

    @qd.l
    public final a0<T> kc() {
        return this.f23262p;
    }

    public final void nc(@qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.c, ? extends Pair<? extends z1<T>, ? extends T>> function2) {
        this.f23263q = function2;
    }

    public final void oc(@qd.l androidx.compose.foundation.gestures.u3 u3Var) {
        this.f23264r = u3Var;
    }

    public final void pc(@qd.l a0<T> a0Var) {
        this.f23262p = a0Var;
    }
}