package androidx.compose.ui.focus;

import androidx.compose.ui.g0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FocusOrderModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use Modifier.focusProperties() instead")
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/focus/v;", "Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/focus/u;", "focusOrder", "", "E4", "(Landroidx/compose/ui/focus/u;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface v extends g0.c {

    /* JADX INFO: compiled from: FocusOrderModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l v vVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return v.super.P(function1);
        }

        @Deprecated
        public static boolean b(@qd.l v vVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return v.super.c0(function1);
        }

        @Deprecated
        public static <R> R c(@qd.l v vVar, R r10, @qd.l Function2<? super R, ? super g0.c, ? extends R> function2) {
            return (R) v.n3(vVar, r10, function2);
        }

        @Deprecated
        public static <R> R d(@qd.l v vVar, R r10, @qd.l Function2<? super g0.c, ? super R, ? extends R> function2) {
            return (R) v.z2(vVar, r10, function2);
        }

        @qd.l
        @Deprecated
        public static androidx.compose.ui.g0 e(@qd.l v vVar, @qd.l androidx.compose.ui.g0 g0Var) {
            return v.super.w3(g0Var);
        }
    }

    static Object n3(v vVar, Object obj, Function2 function2) {
        vVar.getClass();
        return function2.invoke(obj, vVar);
    }

    static Object z2(v vVar, Object obj, Function2 function2) {
        vVar.getClass();
        return function2.invoke(vVar, obj);
    }

    void E4(@qd.l u uVar);
}