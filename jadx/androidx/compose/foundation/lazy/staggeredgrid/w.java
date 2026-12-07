package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.y2;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty0;

/* JADX INFO: compiled from: LazyStaggeredGridItemProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "state", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/o0;", "", "Lkotlin/ExtensionFunctionType;", "content", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/staggeredgrid/q;", "c", "(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridItemProvider.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,100:1\n1047#2,6:101\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridItemProvider.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProviderKt\n*L\n40#1:101,6\n*E\n"})
public final class w {
    @androidx.compose.runtime.internal.k0(endOffset = 2314, key = 690901732, startOffset = 1391)
    @qd.l
    @androidx.compose.runtime.q
    public static final Function0<q> c(@qd.l final a1 a1Var, @qd.l Function1<? super o0, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(690901732, i10, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberStaggeredGridItemProviderLambda (LazyStaggeredGridItemProvider.kt:37)");
        }
        final d9 d9VarW = t8.w(function1, h0Var, (i10 >> 3) & 14);
        boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(a1Var)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            final d9 d9VarD = t8.d(t8.v(), new Function0() { // from class: androidx.compose.foundation.lazy.staggeredgrid.u
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return w.d(d9VarW);
                }
            });
            objR0 = new PropertyReference0Impl(t8.d(t8.v(), new Function0() { // from class: androidx.compose.foundation.lazy.staggeredgrid.v
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return w.e(d9VarD, a1Var);
                }
            })) { // from class: androidx.compose.foundation.lazy.staggeredgrid.w.a
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((d9) this.receiver).getValue();
                }
            };
            h0Var.h0(objR0);
        }
        KProperty0 kProperty0 = (KProperty0) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kProperty0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o d(d9 d9Var) {
        return new o((Function1) d9Var.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t e(d9 d9Var, a1 a1Var) {
        o oVar = (o) d9Var.getValue();
        return new t(a1Var, oVar, new y2(a1Var.T(), oVar));
    }
}