package androidx.compose.ui.focus;

import androidx.compose.ui.g0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FocusRequesterModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use FocusRequesterModifierNode instead")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/focus/n0;", "Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/focus/k0;", "J1", "()Landroidx/compose/ui/focus/k0;", "focusRequester", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface n0 extends g0.c {

    /* JADX INFO: compiled from: FocusRequesterModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l n0 n0Var, @qd.l Function1<? super g0.c, Boolean> function1) {
            return n0.super.P(function1);
        }

        @Deprecated
        public static boolean b(@qd.l n0 n0Var, @qd.l Function1<? super g0.c, Boolean> function1) {
            return n0.super.c0(function1);
        }

        @Deprecated
        public static <R> R c(@qd.l n0 n0Var, R r10, @qd.l Function2<? super R, ? super g0.c, ? extends R> function2) {
            return (R) n0.g5(n0Var, r10, function2);
        }

        @Deprecated
        public static <R> R d(@qd.l n0 n0Var, R r10, @qd.l Function2<? super g0.c, ? super R, ? extends R> function2) {
            return (R) n0.v4(n0Var, r10, function2);
        }

        @qd.l
        @Deprecated
        public static androidx.compose.ui.g0 e(@qd.l n0 n0Var, @qd.l androidx.compose.ui.g0 g0Var) {
            return n0.super.w3(g0Var);
        }
    }

    static Object g5(n0 n0Var, Object obj, Function2 function2) {
        n0Var.getClass();
        return function2.invoke(obj, n0Var);
    }

    static Object v4(n0 n0Var, Object obj, Function2 function2) {
        n0Var.getClass();
        return function2.invoke(n0Var, obj);
    }

    @qd.l
    k0 J1();
}