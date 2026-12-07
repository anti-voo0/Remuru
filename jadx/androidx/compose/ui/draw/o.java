package androidx.compose.ui.draw;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/o;", "Landroidx/compose/ui/draw/p;", "Landroidx/compose/ui/draw/h;", "params", "", "l4", "(Landroidx/compose/ui/draw/h;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface o extends p {

    /* JADX INFO: compiled from: DrawModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l o oVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return o.super.P(function1);
        }

        @Deprecated
        public static boolean b(@qd.l o oVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return o.super.c0(function1);
        }

        @Deprecated
        public static <R> R c(@qd.l o oVar, R r10, @qd.l Function2<? super R, ? super g0.c, ? extends R> function2) {
            return (R) o.C0(oVar, r10, function2);
        }

        @Deprecated
        public static <R> R d(@qd.l o oVar, R r10, @qd.l Function2<? super g0.c, ? super R, ? extends R> function2) {
            return (R) o.A1(oVar, r10, function2);
        }

        @qd.l
        @Deprecated
        public static androidx.compose.ui.g0 e(@qd.l o oVar, @qd.l androidx.compose.ui.g0 g0Var) {
            return o.super.w3(g0Var);
        }
    }

    static Object A1(o oVar, Object obj, Function2 function2) {
        oVar.getClass();
        return function2.invoke(oVar, obj);
    }

    static Object C0(o oVar, Object obj, Function2 function2) {
        oVar.getClass();
        return function2.invoke(obj, oVar);
    }

    void l4(@qd.l h hVar);
}