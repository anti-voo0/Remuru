package androidx.constraintlayout.compose;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConstraintSet.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\ba\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Landroidx/constraintlayout/compose/i0;", "Landroidx/constraintlayout/compose/a0;", "Landroidx/constraintlayout/compose/x2;", "state", "", "Landroidx/compose/ui/layout/e1;", "measurables", "", "a", "(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V", "v", "(Landroidx/constraintlayout/compose/x2;)V", "p", "()Landroidx/constraintlayout/compose/a0;", "extendFrom", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface i0 extends a0 {

    /* JADX INFO: compiled from: ConstraintSet.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static void a(@qd.l i0 i0Var, @qd.l x2 x2Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list) {
            i0.super.a(x2Var, list);
        }

        @Deprecated
        public static void b(@qd.l i0 i0Var, @qd.l androidx.constraintlayout.core.state.t tVar, int i10) {
            i0Var.getClass();
        }

        @Deprecated
        public static boolean c(@qd.l i0 i0Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list) {
            i0Var.getClass();
            return true;
        }

        @qd.l
        @Deprecated
        public static a0 d(@qd.l i0 i0Var, @qd.l String str, float f10) {
            i0Var.getClass();
            return i0Var;
        }
    }

    static /* synthetic */ boolean n(i0 i0Var, List list) {
        i0Var.getClass();
        return true;
    }

    static a0 r(i0 i0Var, String str, float f10) {
        i0Var.getClass();
        return i0Var;
    }

    @Override // androidx.constraintlayout.compose.a0
    default void a(@qd.l x2 x2Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list) {
        a0 a0VarP = p();
        if (a0VarP != null) {
            a0VarP.a(x2Var, list);
        }
        v(x2Var);
    }

    @qd.m
    a0 p();

    void v(@qd.l x2 x2Var);
}