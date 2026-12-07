package androidx.compose.ui.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: OnGloballyPositionedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/w1;", "Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/layout/j0;", "coordinates", "", "t0", "(Landroidx/compose/ui/layout/j0;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface w1 extends g0.c {

    /* JADX INFO: compiled from: OnGloballyPositionedModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l w1 w1Var, @qd.l Function1<? super g0.c, Boolean> function1) {
            return w1.super.P(function1);
        }

        @Deprecated
        public static boolean b(@qd.l w1 w1Var, @qd.l Function1<? super g0.c, Boolean> function1) {
            return w1.super.c0(function1);
        }

        @Deprecated
        public static <R> R c(@qd.l w1 w1Var, R r10, @qd.l Function2<? super R, ? super g0.c, ? extends R> function2) {
            return (R) w1.C1(w1Var, r10, function2);
        }

        @Deprecated
        public static <R> R d(@qd.l w1 w1Var, R r10, @qd.l Function2<? super g0.c, ? super R, ? extends R> function2) {
            return (R) w1.Z0(w1Var, r10, function2);
        }

        @qd.l
        @Deprecated
        public static androidx.compose.ui.g0 e(@qd.l w1 w1Var, @qd.l androidx.compose.ui.g0 g0Var) {
            return w1.super.w3(g0Var);
        }
    }

    static Object C1(w1 w1Var, Object obj, Function2 function2) {
        w1Var.getClass();
        return function2.invoke(obj, w1Var);
    }

    static Object Z0(w1 w1Var, Object obj, Function2 function2) {
        w1Var.getClass();
        return function2.invoke(w1Var, obj);
    }

    void t0(@qd.l j0 j0Var);
}