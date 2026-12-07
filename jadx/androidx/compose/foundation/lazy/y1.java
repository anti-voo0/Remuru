package androidx.compose.foundation.lazy;

import androidx.compose.runtime.d9;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyItemScopeImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001e¨\u0006\""}, d2 = {"Landroidx/compose/foundation/lazy/y1;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "", "fraction", "Landroidx/compose/runtime/d9;", "", "widthState", "heightState", "<init>", "(FLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "p", "F", "hc", "()F", "lc", "(F)V", "q", "Landroidx/compose/runtime/d9;", "jc", "()Landroidx/compose/runtime/d9;", "nc", "(Landroidx/compose/runtime/d9;)V", "r", "ic", "mc", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyItemScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyItemScopeImpl.kt\nandroidx/compose/foundation/lazy/ParentSizeNode\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,163:1\n27#2:164\n27#2:165\n*S KotlinDebug\n*F\n+ 1 LazyItemScopeImpl.kt\nandroidx/compose/foundation/lazy/ParentSizeNode\n*L\n138#1:164\n147#1:165\n*E\n"})
final class y1 extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f12208p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private d9<Integer> f12209q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private d9<Integer> f12210r;

    public y1(float f10, @qd.m d9<Integer> d9Var, @qd.m d9<Integer> d9Var2) {
        this.f12208p = f10;
        this.f12209q = d9Var;
        this.f12210r = d9Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit kc(t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    public final float hc() {
        return this.f12208p;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        d9<Integer> d9Var = this.f12209q;
        int iRound = (d9Var == null || d9Var.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(d9Var.getValue().floatValue() * this.f12208p);
        d9<Integer> d9Var2 = this.f12210r;
        int iRound2 = (d9Var2 == null || d9Var2.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(d9Var2.getValue().floatValue() * this.f12208p);
        int iR = iRound != Integer.MAX_VALUE ? iRound : androidx.compose.ui.unit.c.r(j10);
        int iQ = iRound2 != Integer.MAX_VALUE ? iRound2 : androidx.compose.ui.unit.c.q(j10);
        if (iRound == Integer.MAX_VALUE) {
            iRound = androidx.compose.ui.unit.c.p(j10);
        }
        if (iRound2 == Integer.MAX_VALUE) {
            iRound2 = androidx.compose.ui.unit.c.o(j10);
        }
        final t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.a(iR, iRound, iQ, iRound2));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.lazy.x1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y1.kc(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    @qd.m
    public final d9<Integer> ic() {
        return this.f12210r;
    }

    @qd.m
    public final d9<Integer> jc() {
        return this.f12209q;
    }

    public final void lc(float f10) {
        this.f12208p = f10;
    }

    public final void mc(@qd.m d9<Integer> d9Var) {
        this.f12210r = d9Var;
    }

    public final void nc(@qd.m d9<Integer> d9Var) {
        this.f12209q = d9Var;
    }

    public /* synthetic */ y1(float f10, d9 d9Var, d9 d9Var2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, (i10 & 2) != 0 ? null : d9Var, (i10 & 4) != 0 ? null : d9Var2);
    }
}