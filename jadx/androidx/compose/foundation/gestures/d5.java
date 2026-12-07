package androidx.compose.foundation.gestures;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ScrollableState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0006\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/Function1;", "", "consumeScrollDelta", "Landroidx/compose/foundation/gestures/b5;", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/b5;", "c", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/b5;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollableState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollableState.kt\nandroidx/compose/foundation/gestures/ScrollableStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,231:1\n1047#2,6:232\n*S KotlinDebug\n*F\n+ 1 ScrollableState.kt\nandroidx/compose/foundation/gestures/ScrollableStateKt\n*L\n172#1:232,6\n*E\n"})
public final class d5 {
    @qd.l
    public static final b5 b(@qd.l Function1<? super Float, Float> function1) {
        return new x0(function1);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 8128, key = -180460798, startOffset = 7906)
    @qd.l
    @androidx.compose.runtime.q
    public static final b5 c(@qd.l Function1<? super Float, Float> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-180460798, i10, -1, "androidx.compose.foundation.gestures.rememberScrollableState (ScrollableState.kt:169)");
        }
        final d9 d9VarW = t8.w(function1, h0Var, i10 & 14);
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            x0 x0Var = new x0(new Function1() { // from class: androidx.compose.foundation.gestures.c5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Float.valueOf(d5.d(d9VarW, ((Float) obj).floatValue()));
                }
            });
            h0Var.h0(x0Var);
            objR0 = x0Var;
        }
        b5 b5Var = (b5) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return b5Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(d9 d9Var, float f10) {
        return ((Number) ((Function1) d9Var.getValue()).invoke(Float.valueOf(f10))).floatValue();
    }
}