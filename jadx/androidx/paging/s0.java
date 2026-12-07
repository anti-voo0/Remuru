package androidx.paging;

import androidx.annotation.c1;
import androidx.paging.k5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HintHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/paging/k5;", "previous", "Landroidx/paging/r1;", "loadType", "", "a", "(Landroidx/paging/k5;Landroidx/paging/k5;Landroidx/paging/r1;)Z", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class s0 {
    public static final boolean a(@qd.l k5 k5Var, @qd.m k5 k5Var2, @qd.l r1 loadType) {
        Intrinsics.p(k5Var, "<this>");
        Intrinsics.p(loadType, "loadType");
        if (k5Var2 == null) {
            return true;
        }
        if ((k5Var2 instanceof k5.b) && (k5Var instanceof k5.a)) {
            return true;
        }
        if ((k5Var instanceof k5.b) && (k5Var2 instanceof k5.a)) {
            return false;
        }
        return (k5Var.a() == k5Var2.a() && k5Var.b() == k5Var2.b() && k5Var2.e(loadType) <= k5Var.e(loadType)) ? false : true;
    }
}