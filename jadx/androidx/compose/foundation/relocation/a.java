package androidx.compose.foundation.relocation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import qd.m;

/* JADX INFO: compiled from: BringIntoViewRequester.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u001c\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/relocation/a;", "", "Lo0/j;", "rect", "", "b", "(Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/relocation/d;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {
    static /* synthetic */ Object a(a aVar, o0.j jVar, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bringIntoView");
        }
        if ((i10 & 1) != 0) {
            jVar = null;
        }
        return aVar.b(jVar, continuation);
    }

    @m
    Object b(@m o0.j jVar, @qd.l Continuation<? super Unit> continuation);
}