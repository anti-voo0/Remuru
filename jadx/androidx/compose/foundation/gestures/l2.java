package androidx.compose.foundation.gestures;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Draggable2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a!\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u008f\u0001\u0010\u0018\u001a\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2#\b\u0002\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00020\u00002#\b\u0002\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\"/\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"/\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"Lkotlin/Function1;", "Lo0/g;", "", "onDelta", "Landroidx/compose/foundation/gestures/o2;", "d", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/o2;", "i", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/o2;", "Landroidx/compose/ui/g0;", "state", "", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "startDragImmediately", "Lkotlin/ParameterName;", "name", "startedPosition", "onDragStarted", "Landroidx/compose/ui/unit/d0;", "velocity", "onDragStopped", "reverseDirection", "g", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/o2;ZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)Landroidx/compose/ui/g0;", "a", "Lkotlin/jvm/functions/Function1;", "NoOpOnDragStart", "b", "NoOpOnDragStop", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDraggable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Draggable2D.kt\nandroidx/compose/foundation/gestures/Draggable2DKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,329:1\n1047#2,6:330\n*S KotlinDebug\n*F\n+ 1 Draggable2D.kt\nandroidx/compose/foundation/gestures/Draggable2DKt\n*L\n109#1:330,6\n*E\n"})
public final class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function1<o0.g, Unit> f8841a = new j2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final Function1<androidx.compose.ui.unit.d0, Unit> f8842b = new k2();

    public static Unit a(o0.g gVar) {
        return Unit.f107790a;
    }

    public static Unit c(androidx.compose.ui.unit.d0 d0Var) {
        return Unit.f107790a;
    }

    @qd.l
    public static final o2 d(@qd.l Function1<? super o0.g, Unit> function1) {
        return new r0(function1);
    }

    private static final Unit e(o0.g gVar) {
        return Unit.f107790a;
    }

    private static final Unit f(androidx.compose.ui.unit.d0 d0Var) {
        return Unit.f107790a;
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, @qd.l o2 o2Var, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, boolean z11, @qd.l Function1<? super o0.g, Unit> function1, @qd.l Function1<? super androidx.compose.ui.unit.d0, Unit> function12, boolean z12) {
        return g0Var.w3(new h2(o2Var, z10, jVar, z11, function1, function12, z12));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4741, key = -1150277615, startOffset = 4536)
    @qd.l
    @androidx.compose.runtime.q
    public static final o2 i(@qd.l Function1<? super o0.g, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1150277615, i10, -1, "androidx.compose.foundation.gestures.rememberDraggable2DState (Draggable2D.kt:106)");
        }
        final d9 d9VarW = t8.w(function1, h0Var, i10 & 14);
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            r0 r0Var = new r0(new Function1() { // from class: androidx.compose.foundation.gestures.i2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return l2.j(d9VarW, (o0.g) obj);
                }
            });
            h0Var.h0(r0Var);
            objR0 = r0Var;
        }
        o2 o2Var = (o2) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return o2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(d9 d9Var, o0.g gVar) {
        ((Function1) d9Var.getValue()).invoke(gVar);
        return Unit.f107790a;
    }
}