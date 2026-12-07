package coil3.network.okhttp.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p;
import okhttp3.f0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: calls.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0080@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lokhttp3/e;", "Lokhttp3/f0;", "a", "(Lokhttp3/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coil-network-okhttp"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\ncalls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 calls.kt\ncoil3/network/okhttp/internal/CallsKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,42:1\n351#2,11:43\n*S KotlinDebug\n*F\n+ 1 calls.kt\ncoil3/network/okhttp/internal/CallsKt\n*L\n14#1:43,11\n*E\n"})
public final class b {
    @m
    public static final Object a(@l okhttp3.e eVar, @l Continuation<? super f0> continuation) {
        p pVar = new p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        c cVar = new c(eVar, pVar);
        eVar.j7(cVar);
        pVar.Y(cVar);
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }
}