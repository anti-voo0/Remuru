package o3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: CloseBarrier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a%\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0006"}, d2 = {"Lo3/c;", "Lkotlin/Function0;", "", "action", "a", "(Lo3/c;Lkotlin/jvm/functions/Function0;)V", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class d {
    public static final void a(@l c cVar, @l Function0<Unit> action) {
        Intrinsics.p(cVar, "<this>");
        Intrinsics.p(action, "action");
        if (cVar.a()) {
            try {
                action.invoke();
            } finally {
                cVar.d();
            }
        }
    }
}