package androidx.constraintlayout.compose;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConstraintSet.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0003"}, d2 = {"Landroidx/constraintlayout/compose/a0;", "", "Landroidx/constraintlayout/compose/x2;", "state", "", "Landroidx/compose/ui/layout/e1;", "measurables", "", "a", "(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V", "", "name", "", "value", "g", "(Ljava/lang/String;F)Landroidx/constraintlayout/compose/a0;", "Landroidx/constraintlayout/core/state/t;", "transition", "", "type", "s", "(Landroidx/constraintlayout/core/state/t;I)V", "", "m", "(Ljava/util/List;)Z", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface a0 {

    /* JADX INFO: compiled from: ConstraintSet.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static void a(@qd.l a0 a0Var, @qd.l androidx.constraintlayout.core.state.t tVar, int i10) {
            a0Var.getClass();
        }

        @Deprecated
        public static boolean b(@qd.l a0 a0Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list) {
            a0Var.getClass();
            return true;
        }

        @qd.l
        @Deprecated
        public static a0 c(@qd.l a0 a0Var, @qd.l String str, float f10) {
            a0Var.getClass();
            return a0Var;
        }
    }

    static /* synthetic */ boolean C(a0 a0Var, List list) {
        a0Var.getClass();
        return true;
    }

    static a0 o(a0 a0Var, String str, float f10) {
        a0Var.getClass();
        return a0Var;
    }

    void a(@qd.l x2 x2Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list);

    @qd.l
    default a0 g(@qd.l String str, float f10) {
        return this;
    }

    default boolean m(@qd.l List<? extends androidx.compose.ui.layout.e1> list) {
        return true;
    }

    default void s(@qd.l androidx.constraintlayout.core.state.t tVar, int i10) {
    }
}