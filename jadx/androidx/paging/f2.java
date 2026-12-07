package androidx.paging;

import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageFetcherSnapshot.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/paging/o0;", "previous", "Landroidx/paging/r1;", "loadType", "", "a", "(Landroidx/paging/o0;Landroidx/paging/o0;Landroidx/paging/r1;)Z", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class f2 {
    public static final boolean a(@qd.l o0 o0Var, @qd.l o0 previous, @qd.l r1 loadType) {
        Intrinsics.p(o0Var, "<this>");
        Intrinsics.p(previous, "previous");
        Intrinsics.p(loadType, "loadType");
        if (o0Var.e() > previous.e()) {
            return true;
        }
        if (o0Var.e() < previous.e()) {
            return false;
        }
        return s0.a(o0Var.f(), previous.f(), loadType);
    }
}