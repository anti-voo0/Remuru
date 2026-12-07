package androidx.compose.ui.semantics;

import androidx.compose.ui.g0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SemanticsModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/semantics/x;", "Landroidx/compose/ui/g0$c;", "", "getId", "()I", "getId$annotations", "()V", "id", "Landroidx/compose/ui/semantics/s;", "x0", "()Landroidx/compose/ui/semantics/s;", "semanticsConfiguration", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface x extends g0.c {

    /* JADX INFO: compiled from: SemanticsModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l x xVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return x.super.P(function1);
        }

        @Deprecated
        public static boolean b(@qd.l x xVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return x.super.c0(function1);
        }

        @Deprecated
        public static <R> R c(@qd.l x xVar, R r10, @qd.l Function2<? super R, ? super g0.c, ? extends R> function2) {
            return (R) x.P1(xVar, r10, function2);
        }

        @Deprecated
        public static <R> R d(@qd.l x xVar, R r10, @qd.l Function2<? super g0.c, ? super R, ? extends R> function2) {
            return (R) x.m1(xVar, r10, function2);
        }

        @Deprecated
        public static int e(@qd.l x xVar) {
            xVar.getClass();
            return -1;
        }

        @Deprecated(message = "SemanticsModifier.id is now unused and has been set to a fixed value. Retrieve the id from LayoutInfo instead.", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public static /* synthetic */ void f() {
        }

        @qd.l
        @Deprecated
        public static androidx.compose.ui.g0 g(@qd.l x xVar, @qd.l androidx.compose.ui.g0 g0Var) {
            return x.super.w3(g0Var);
        }
    }

    static Object P1(x xVar, Object obj, Function2 function2) {
        xVar.getClass();
        return function2.invoke(obj, xVar);
    }

    static /* synthetic */ int a1(x xVar) {
        xVar.getClass();
        return -1;
    }

    static Object m1(x xVar, Object obj, Function2 function2) {
        xVar.getClass();
        return function2.invoke(xVar, obj);
    }

    default int getId() {
        return -1;
    }

    @qd.l
    s x0();
}