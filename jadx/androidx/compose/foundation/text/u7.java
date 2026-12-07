package androidx.compose.foundation.text;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TextFieldPointerModifier.common.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aM\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/text/selection/s4;", "manager", "", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/text/s5;", "state", "Landroidx/compose/ui/focus/k0;", "focusRequester", "readOnly", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "c", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;ZLandroidx/compose/ui/text/input/m0;)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class u7 {

    /* JADX INFO: compiled from: TextFieldPointerModifier.common.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.selection.s4 f15890a;

        a(androidx.compose.foundation.text.selection.s4 s4Var) {
            this.f15890a = s4Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objI = androidx.compose.foundation.text.selection.y1.i(n0Var, this.f15890a.g0(), this.f15890a.s0(), continuation);
            return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
        }
    }

    public static Unit b(s5 s5Var, boolean z10) {
        s5Var.N(z10);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final androidx.compose.foundation.text.selection.s4 s4Var, final boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final s5 s5Var, @qd.l final androidx.compose.ui.focus.k0 k0Var, final boolean z11, @qd.l final androidx.compose.ui.text.input.m0 m0Var) {
        return androidx.compose.ui.input.pointer.b0.b(androidx.compose.ui.input.pointer.a1.f(y7.c(androidx.compose.foundation.text.selection.y1.r(g0Var, new Function1() { // from class: androidx.compose.foundation.text.s7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                s5Var.N(((Boolean) obj).booleanValue());
                return Unit.f107790a;
            }
        }), jVar, z10, new Function1() { // from class: androidx.compose.foundation.text.t7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return u7.e(s5Var, k0Var, z11, z10, s4Var, m0Var, (o0.g) obj);
            }
        }), s4Var.g0(), s4Var.s0(), new a(s4Var)), androidx.compose.ui.input.pointer.a0.f33773a.d(), false, 2, null);
    }

    private static final Unit d(s5 s5Var, boolean z10) {
        s5Var.N(z10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(s5 s5Var, androidx.compose.ui.focus.k0 k0Var, boolean z10, boolean z11, androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.ui.text.input.m0 m0Var, o0.g gVar) {
        f4.h0(s5Var, k0Var, !z10);
        if (s5Var.h() && z11) {
            if (s5Var.g() != n4.Selection) {
                r8 r8VarN = s5Var.n();
                if (r8VarN != null) {
                    y6.f16043a.o(gVar.B(), r8VarN, s5Var.s(), m0Var, s5Var.r());
                    if (s5Var.A().n().length() > 0) {
                        s5Var.L(n4.Cursor);
                    }
                }
            } else {
                s4Var.K(gVar);
            }
        }
        return Unit.f107790a;
    }
}