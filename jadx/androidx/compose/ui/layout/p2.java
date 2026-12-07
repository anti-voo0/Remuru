package androidx.compose.ui.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ParentDataModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u0003*\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/p2;", "Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/unit/e;", "", "parentData", "Z", "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface p2 extends g0.c {

    /* JADX INFO: compiled from: ParentDataModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l p2 p2Var, @qd.l Function1<? super g0.c, Boolean> function1) {
            return p2.super.P(function1);
        }

        @Deprecated
        public static boolean b(@qd.l p2 p2Var, @qd.l Function1<? super g0.c, Boolean> function1) {
            return p2.super.c0(function1);
        }

        @Deprecated
        public static <R> R c(@qd.l p2 p2Var, R r10, @qd.l Function2<? super R, ? super g0.c, ? extends R> function2) {
            return (R) p2.G4(p2Var, r10, function2);
        }

        @Deprecated
        public static <R> R d(@qd.l p2 p2Var, R r10, @qd.l Function2<? super g0.c, ? super R, ? extends R> function2) {
            return (R) p2.h5(p2Var, r10, function2);
        }

        @qd.l
        @Deprecated
        public static androidx.compose.ui.g0 e(@qd.l p2 p2Var, @qd.l androidx.compose.ui.g0 g0Var) {
            return p2.super.w3(g0Var);
        }
    }

    static Object G4(p2 p2Var, Object obj, Function2 function2) {
        p2Var.getClass();
        return function2.invoke(obj, p2Var);
    }

    static Object h5(p2 p2Var, Object obj, Function2 function2) {
        p2Var.getClass();
        return function2.invoke(p2Var, obj);
    }

    @qd.m
    Object Z(@qd.l androidx.compose.ui.unit.e eVar, @qd.m Object obj);
}