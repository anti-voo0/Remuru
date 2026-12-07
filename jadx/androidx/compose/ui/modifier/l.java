package androidx.compose.ui.modifier;

import androidx.compose.runtime.a9;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ModifierLocalProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/modifier/l;", "T", "Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/modifier/p;", "getKey", "()Landroidx/compose/ui/modifier/p;", "key", "getValue", "()Ljava/lang/Object;", "value", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface l<T> extends g0.c {

    /* JADX INFO: compiled from: ModifierLocalProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static <T> boolean a(@qd.l l<T> lVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return l.super.P(function1);
        }

        @Deprecated
        public static <T> boolean b(@qd.l l<T> lVar, @qd.l Function1<? super g0.c, Boolean> function1) {
            return l.super.c0(function1);
        }

        @Deprecated
        public static <T, R> R c(@qd.l l<T> lVar, R r10, @qd.l Function2<? super R, ? super g0.c, ? extends R> function2) {
            return (R) l.da(lVar, r10, function2);
        }

        @Deprecated
        public static <T, R> R d(@qd.l l<T> lVar, R r10, @qd.l Function2<? super g0.c, ? super R, ? extends R> function2) {
            return (R) l.t9(lVar, r10, function2);
        }

        @qd.l
        @Deprecated
        public static <T> g0 e(@qd.l l<T> lVar, @qd.l g0 g0Var) {
            return l.super.w3(g0Var);
        }
    }

    static Object da(l lVar, Object obj, Function2 function2) {
        lVar.getClass();
        return function2.invoke(obj, lVar);
    }

    static Object t9(l lVar, Object obj, Function2 function2) {
        lVar.getClass();
        return function2.invoke(lVar, obj);
    }

    @qd.l
    p<T> getKey();

    T getValue();
}