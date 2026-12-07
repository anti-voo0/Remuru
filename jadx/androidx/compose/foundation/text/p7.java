package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: TextFieldKeyInput.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ai\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/text/s5;", "state", "Landroidx/compose/foundation/text/selection/s4;", "manager", "Landroidx/compose/ui/text/input/y0;", "value", "Lkotlin/Function1;", "", "onValueChange", "", "editable", "singleLine", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/foundation/text/q9;", "undoManager", "Landroidx/compose/ui/text/input/t;", "imeAction", "c", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/y0;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/q9;I)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldKeyInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldKeyInput.kt\nandroidx/compose/foundation/text/TextFieldKeyInputKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,275:1\n1047#2,6:276\n1047#2,6:282\n1047#2,6:288\n*S KotlinDebug\n*F\n+ 1 TextFieldKeyInput.kt\nandroidx/compose/foundation/text/TextFieldKeyInputKt\n*L\n257#1:276,6\n258#1:282,6\n273#1:288,6\n*E\n"})
public final class p7 {

    /* JADX INFO: compiled from: TextFieldKeyInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<androidx.compose.ui.input.key.c, Boolean> {
        a(Object obj) {
            super(1, obj, m7.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
        }

        public final Boolean i(KeyEvent keyEvent) {
            return Boolean.valueOf(((m7) this.receiver).w(keyEvent));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.input.key.c cVar) {
            return i(cVar.h());
        }
    }

    public static Unit b(androidx.compose.ui.text.input.y0 y0Var) {
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final s5 s5Var, @qd.l final androidx.compose.foundation.text.selection.s4 s4Var, @qd.l final androidx.compose.ui.text.input.y0 y0Var, @qd.l final Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, final boolean z10, final boolean z11, @qd.l final androidx.compose.ui.text.input.m0 m0Var, @qd.l final q9 q9Var, final int i10) {
        return androidx.compose.ui.n.k(g0Var, null, new Function3() { // from class: androidx.compose.foundation.text.n7
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return p7.f(s5Var, s4Var, y0Var, z10, z11, m0Var, q9Var, function1, i10, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    public static /* synthetic */ androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, s5 s5Var, androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.ui.text.input.y0 y0Var, Function1 function1, boolean z10, boolean z11, androidx.compose.ui.text.input.m0 m0Var, q9 q9Var, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            function1 = new o7();
        }
        return c(g0Var, s5Var, s4Var, y0Var, function1, z10, z11, m0Var, q9Var, i10);
    }

    private static final Unit e(androidx.compose.ui.text.input.y0 y0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 12605, key = 851809892, startOffset = 11949)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 f(s5 s5Var, androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.ui.text.input.y0 y0Var, boolean z10, boolean z11, androidx.compose.ui.text.input.m0 m0Var, q9 q9Var, Function1 function1, int i10, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i11) {
        h0Var.N(851809892);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(851809892, i11, -1, "androidx.compose.foundation.text.textFieldKeyInput.<anonymous> (TextFieldKeyInput.kt:256)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = new androidx.compose.foundation.text.selection.u5();
            h0Var.h0(objR0);
        }
        androidx.compose.foundation.text.selection.u5 u5Var = (androidx.compose.foundation.text.selection.u5) objR0;
        Object objR02 = h0Var.r0();
        if (objR02 == aVar.a()) {
            objR02 = new j4();
            h0Var.h0(objR02);
        }
        m7 m7Var = new m7(s5Var, s4Var, y0Var, z10, z11, u5Var, m0Var, q9Var, (j4) objR02, null, function1, i10, 512, null);
        g0.a aVar2 = androidx.compose.ui.g0.O;
        boolean zT0 = h0Var.t0(m7Var);
        Object objR03 = h0Var.r0();
        if (zT0 || objR03 == aVar.a()) {
            objR03 = new a(m7Var);
            h0Var.h0(objR03);
        }
        androidx.compose.ui.g0 g0VarA = androidx.compose.ui.input.key.g.a(aVar2, (Function1) ((KFunction) objR03));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarA;
    }
}