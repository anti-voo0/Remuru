package androidx.compose.foundation.lazy;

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

/* JADX INFO: compiled from: LazyListItemProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/o1;", "state", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/b1;", "", "Lkotlin/ExtensionFunctionType;", "content", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/y;", "c", "(Landroidx/compose/foundation/lazy/o1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,108:1\n1047#2,6:109\n*S KotlinDebug\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderKt\n*L\n44#1:109,6\n*E\n"})
public final class e0 {
    @androidx.compose.runtime.internal.k0(endOffset = 2483, key = -343736148, startOffset = 1531)
    @qd.l
    @androidx.compose.runtime.q
    public static final Function0<y> c(@qd.l final o1 o1Var, @qd.l Function1<? super b1, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-343736148, i10, -1, "androidx.compose.foundation.lazy.rememberLazyListItemProviderLambda (LazyListItemProvider.kt:41)");
        }
        final d9 d9VarW = t8.w(function1, h0Var, (i10 >> 3) & 14);
        boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(o1Var)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            final j jVar = new j();
            final d9 d9VarD = t8.d(t8.v(), new Function0() { // from class: androidx.compose.foundation.lazy.c0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return e0.d(d9VarW);
                }
            });
            objR0 = new PropertyReference0Impl(t8.d(t8.v(), new Function0() { // from class: androidx.compose.foundation.lazy.d0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return e0.e(d9VarD, o1Var, jVar);
                }
            })) { // from class: androidx.compose.foundation.lazy.e0.a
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
    public static final w d(d9 d9Var) {
        return new w((Function1) d9Var.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b0 e(d9 d9Var, o1 o1Var, j jVar) {
        w wVar = (w) d9Var.getValue();
        return new b0(o1Var, wVar, jVar, new y2(o1Var.Q(), wVar));
    }
}