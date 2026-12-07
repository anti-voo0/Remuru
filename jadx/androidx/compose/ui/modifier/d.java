package androidx.compose.ui.modifier;

import androidx.compose.runtime.a9;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ModifierLocalConsumer.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/modifier/d;", "Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/modifier/n;", "scope", "", "x9", "(Landroidx/compose/ui/modifier/n;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d extends g0.c {

    /* JADX INFO: compiled from: ModifierLocalConsumer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l d dVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return d.super.P(function1);
        }

        @Deprecated
        public static boolean b(@qd.l d dVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return d.super.c0(function1);
        }

        @Deprecated
        public static <R> R c(@qd.l d dVar, R r10, @qd.l Function2<? super R, ? super g0.c, ? extends R> function2) {
            return (R) d.W3(dVar, r10, function2);
        }

        @Deprecated
        public static <R> R d(@qd.l d dVar, R r10, @qd.l Function2<? super g0.c, ? super R, ? extends R> function2) {
            return (R) d.I5(dVar, r10, function2);
        }

        @qd.l
        @Deprecated
        public static g0 e(@qd.l d dVar, @qd.l g0 g0Var) {
            return d.super.w3(g0Var);
        }
    }

    static Object I5(d dVar, Object obj, Function2 function2) {
        dVar.getClass();
        return function2.invoke(dVar, obj);
    }

    static Object W3(d dVar, Object obj, Function2 function2) {
        dVar.getClass();
        return function2.invoke(obj, dVar);
    }

    void x9(@qd.l n nVar);
}