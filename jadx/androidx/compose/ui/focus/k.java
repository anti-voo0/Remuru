package androidx.compose.ui.focus;

import androidx.compose.ui.g0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FocusEventModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use FocusEventModifierNode instead")
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/focus/k;", "Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/focus/v0;", "focusState", "", "e0", "(Landroidx/compose/ui/focus/v0;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface k extends g0.c {

    /* JADX INFO: compiled from: FocusEventModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l k kVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return k.super.P(function1);
        }

        @Deprecated
        public static boolean b(@qd.l k kVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return k.super.c0(function1);
        }

        @Deprecated
        public static <R> R c(@qd.l k kVar, R r10, @qd.l Function2<? super R, ? super g0.c, ? extends R> function2) {
            return (R) k.Z4(kVar, r10, function2);
        }

        @Deprecated
        public static <R> R d(@qd.l k kVar, R r10, @qd.l Function2<? super g0.c, ? super R, ? extends R> function2) {
            return (R) k.P6(kVar, r10, function2);
        }

        @qd.l
        @Deprecated
        public static androidx.compose.ui.g0 e(@qd.l k kVar, @qd.l androidx.compose.ui.g0 g0Var) {
            return k.super.w3(g0Var);
        }
    }

    static Object P6(k kVar, Object obj, Function2 function2) {
        kVar.getClass();
        return function2.invoke(kVar, obj);
    }

    static Object Z4(k kVar, Object obj, Function2 function2) {
        kVar.getClass();
        return function2.invoke(obj, kVar);
    }

    void e0(@qd.l v0 v0Var);
}