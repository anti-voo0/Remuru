package androidx.compose.ui.draw;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/p;", "Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/graphics/drawscope/c;", "", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface p extends g0.c {

    /* JADX INFO: compiled from: DrawModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l p pVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return p.super.P(function1);
        }

        @Deprecated
        public static boolean b(@qd.l p pVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return p.super.c0(function1);
        }

        @Deprecated
        public static <R> R c(@qd.l p pVar, R r10, @qd.l Function2<? super R, ? super g0.c, ? extends R> function2) {
            return (R) p.p7(pVar, r10, function2);
        }

        @Deprecated
        public static <R> R d(@qd.l p pVar, R r10, @qd.l Function2<? super g0.c, ? super R, ? extends R> function2) {
            return (R) p.sa(pVar, r10, function2);
        }

        @qd.l
        @Deprecated
        public static androidx.compose.ui.g0 e(@qd.l p pVar, @qd.l androidx.compose.ui.g0 g0Var) {
            return p.super.w3(g0Var);
        }
    }

    static Object p7(p pVar, Object obj, Function2 function2) {
        pVar.getClass();
        return function2.invoke(obj, pVar);
    }

    static Object sa(p pVar, Object obj, Function2 function2) {
        pVar.getClass();
        return function2.invoke(pVar, obj);
    }

    void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar);
}