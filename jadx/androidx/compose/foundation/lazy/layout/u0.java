package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: LazyLayoutItemProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/layout/t0;", "", "key", "", "lastKnownIndex", "a", "(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;I)I", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class u0 {
    public static final int a(@qd.l t0 t0Var, @qd.m Object obj, int i10) {
        int iH0;
        return (obj == null || t0Var.a() == 0 || (i10 < t0Var.a() && obj.equals(t0Var.g0(i10))) || (iH0 = t0Var.h0(obj)) == -1) ? i10 : iH0;
    }
}