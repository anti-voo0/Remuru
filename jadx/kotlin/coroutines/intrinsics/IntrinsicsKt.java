package kotlin.coroutines.intrinsics;

import kotlin.Metadata;
import qd.l;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"kotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt", "kotlin/coroutines/intrinsics/a"}, d2 = {}, k = 4, mv = {2, 2, 0}, xi = 49)
public final class IntrinsicsKt extends a {
    private IntrinsicsKt() {
    }

    @l
    public static Object l() {
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}