package androidx.compose.ui.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: LayoutModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\f*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00020\f*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ#\u0010\u0012\u001a\u00020\f*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ#\u0010\u0013\u001a\u00020\f*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/t0;", "Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "Y", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "width", "q0", "b0", "j0", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface t0 extends g0.c {

    /* JADX INFO: compiled from: LayoutModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l t0 t0Var, @qd.l Function1<? super g0.c, Boolean> function1) {
            return t0.super.P(function1);
        }

        @Deprecated
        public static boolean b(@qd.l t0 t0Var, @qd.l Function1<? super g0.c, Boolean> function1) {
            return t0.super.c0(function1);
        }

        @Deprecated
        public static <R> R c(@qd.l t0 t0Var, R r10, @qd.l Function2<? super R, ? super g0.c, ? extends R> function2) {
            return (R) t0.z0(t0Var, r10, function2);
        }

        @Deprecated
        public static <R> R d(@qd.l t0 t0Var, R r10, @qd.l Function2<? super g0.c, ? super R, ? extends R> function2) {
            return (R) t0.v1(t0Var, r10, function2);
        }

        @Deprecated
        public static int e(@qd.l t0 t0Var, @qd.l b0 b0Var, @qd.l a0 a0Var, int i10) {
            return t0.H0(t0Var, b0Var, a0Var, i10);
        }

        @Deprecated
        public static int f(@qd.l t0 t0Var, @qd.l b0 b0Var, @qd.l a0 a0Var, int i10) {
            return t0.k6(t0Var, b0Var, a0Var, i10);
        }

        @Deprecated
        public static int g(@qd.l t0 t0Var, @qd.l b0 b0Var, @qd.l a0 a0Var, int i10) {
            return t0.t1(t0Var, b0Var, a0Var, i10);
        }

        @Deprecated
        public static int h(@qd.l t0 t0Var, @qd.l b0 b0Var, @qd.l a0 a0Var, int i10) {
            return t0.l2(t0Var, b0Var, a0Var, i10);
        }

        @qd.l
        @Deprecated
        public static androidx.compose.ui.g0 i(@qd.l t0 t0Var, @qd.l androidx.compose.ui.g0 g0Var) {
            return t0.super.w3(g0Var);
        }
    }

    static int H0(t0 t0Var, b0 b0Var, a0 a0Var, int i10) {
        t0Var.getClass();
        return k1.f34180a.a(t0Var, b0Var, a0Var, i10);
    }

    static int k6(t0 t0Var, b0 b0Var, a0 a0Var, int i10) {
        t0Var.getClass();
        return k1.f34180a.b(t0Var, b0Var, a0Var, i10);
    }

    static int l2(t0 t0Var, b0 b0Var, a0 a0Var, int i10) {
        t0Var.getClass();
        return k1.f34180a.d(t0Var, b0Var, a0Var, i10);
    }

    static int t1(t0 t0Var, b0 b0Var, a0 a0Var, int i10) {
        t0Var.getClass();
        return k1.f34180a.c(t0Var, b0Var, a0Var, i10);
    }

    static Object v1(t0 t0Var, Object obj, Function2 function2) {
        t0Var.getClass();
        return function2.invoke(t0Var, obj);
    }

    static Object z0(t0 t0Var, Object obj, Function2 function2) {
        t0Var.getClass();
        return function2.invoke(obj, t0Var);
    }

    default int Y(@qd.l b0 b0Var, @qd.l a0 a0Var, int i10) {
        return k1.f34180a.d(this, b0Var, a0Var, i10);
    }

    default int b0(@qd.l b0 b0Var, @qd.l a0 a0Var, int i10) {
        return k1.f34180a.b(this, b0Var, a0Var, i10);
    }

    @qd.l
    g1 i(@qd.l h1 h1Var, @qd.l e1 e1Var, long j10);

    default int j0(@qd.l b0 b0Var, @qd.l a0 a0Var, int i10) {
        return k1.f34180a.a(this, b0Var, a0Var, i10);
    }

    default int q0(@qd.l b0 b0Var, @qd.l a0 a0Var, int i10) {
        return k1.f34180a.c(this, b0Var, a0Var, i10);
    }
}