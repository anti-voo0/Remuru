package androidx.compose.foundation.gestures;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Scrollable2DState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0006\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/Function1;", "Lo0/g;", "consumeScrollDelta", "Landroidx/compose/foundation/gestures/l4;", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/l4;", "c", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/l4;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollable2DState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable2DState.kt\nandroidx/compose/foundation/gestures/Scrollable2DStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,165:1\n1047#2,6:166\n*S KotlinDebug\n*F\n+ 1 Scrollable2DState.kt\nandroidx/compose/foundation/gestures/Scrollable2DStateKt\n*L\n125#1:166,6\n*E\n"})
public final class n4 {
    @qd.l
    public static final l4 b(@qd.l Function1<? super o0.g, o0.g> function1) {
        return new w0(function1);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5997, key = 1315827064, startOffset = 5767)
    @qd.l
    @androidx.compose.runtime.q
    public static final l4 c(@qd.l Function1<? super o0.g, o0.g> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1315827064, i10, -1, "androidx.compose.foundation.gestures.rememberScrollable2DState (Scrollable2DState.kt:122)");
        }
        final d9 d9VarW = t8.w(function1, h0Var, i10 & 14);
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            w0 w0Var = new w0(new Function1() { // from class: androidx.compose.foundation.gestures.m4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return n4.d(d9VarW, (o0.g) obj);
                }
            });
            h0Var.h0(w0Var);
            objR0 = w0Var;
        }
        l4 l4Var = (l4) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g d(d9 d9Var, o0.g gVar) {
        return (o0.g) ((Function1) d9Var.getValue()).invoke(gVar);
    }
}