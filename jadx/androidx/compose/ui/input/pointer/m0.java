package androidx.compose.ui.input.pointer;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: PointerEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/m0;", "Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/input/pointer/l0;", "ca", "()Landroidx/compose/ui/input/pointer/l0;", "pointerInputFilter", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface m0 extends g0.c {

    /* JADX INFO: compiled from: PointerEvent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l m0 m0Var, @qd.l Function1<? super g0.c, Boolean> function1) {
            return m0.super.P(function1);
        }

        @Deprecated
        public static boolean b(@qd.l m0 m0Var, @qd.l Function1<? super g0.c, Boolean> function1) {
            return m0.super.c0(function1);
        }

        @Deprecated
        public static <R> R c(@qd.l m0 m0Var, R r10, @qd.l Function2<? super R, ? super g0.c, ? extends R> function2) {
            return (R) m0.U8(m0Var, r10, function2);
        }

        @Deprecated
        public static <R> R d(@qd.l m0 m0Var, R r10, @qd.l Function2<? super g0.c, ? super R, ? extends R> function2) {
            return (R) m0.c8(m0Var, r10, function2);
        }

        @qd.l
        @Deprecated
        public static androidx.compose.ui.g0 e(@qd.l m0 m0Var, @qd.l androidx.compose.ui.g0 g0Var) {
            return m0.super.w3(g0Var);
        }
    }

    static Object U8(m0 m0Var, Object obj, Function2 function2) {
        m0Var.getClass();
        return function2.invoke(obj, m0Var);
    }

    static Object c8(m0 m0Var, Object obj, Function2 function2) {
        m0Var.getClass();
        return function2.invoke(m0Var, obj);
    }

    @qd.l
    l0 ca();
}