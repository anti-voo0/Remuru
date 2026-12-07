package androidx.compose.material3.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: LayoutUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\b\u001a\u0004\u0018\u00010\u0005*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\f\u001a\u00020\u0000*\u0004\u0018\u00010\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u001a\u0010\u000e\u001a\u00020\u0000*\u0004\u0018\u00010\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u000f"}, d2 = {"", "other", "d", "(II)I", "Landroidx/compose/ui/layout/a0;", "", "b", "(Landroidx/compose/ui/layout/a0;)Ljava/lang/Object;", "layoutId", "Landroidx/compose/ui/layout/t2;", "c", "(Landroidx/compose/ui/layout/t2;)I", "widthOrZero", "a", "heightOrZero", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class u2 {
    public static final int a(@qd.m androidx.compose.ui.layout.t2 t2Var) {
        if (t2Var != null) {
            return t2Var.t1();
        }
        return 0;
    }

    @qd.m
    public static final Object b(@qd.l androidx.compose.ui.layout.a0 a0Var) {
        Object objI = a0Var.i();
        androidx.compose.ui.layout.p0 p0Var = objI instanceof androidx.compose.ui.layout.p0 ? (androidx.compose.ui.layout.p0) objI : null;
        if (p0Var != null) {
            return p0Var.e9();
        }
        return null;
    }

    public static final int c(@qd.m androidx.compose.ui.layout.t2 t2Var) {
        if (t2Var != null) {
            return t2Var.w1();
        }
        return 0;
    }

    public static final int d(int i10, int i11) {
        if (i10 == Integer.MAX_VALUE) {
            return i10;
        }
        int i12 = i10 - i11;
        if (i12 < 0) {
            return 0;
        }
        return i12;
    }
}