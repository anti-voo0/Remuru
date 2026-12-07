package kotlinx.coroutines.channels;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.channels.l0;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: Actor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/channels/c;", "E", "Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/channels/l0;", "Lkotlinx/coroutines/channels/p;", "c", "()Lkotlinx/coroutines/channels/p;", "channel", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@b3
public interface c<E> extends r0, l0<E> {

    /* JADX INFO: compiled from: Actor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        @qd.l
        public static <E> kotlinx.coroutines.selects.g<E> b(@qd.l c<E> cVar) {
            return l0.a.d(cVar);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @ReplaceWith(expression = "tryReceive().getOrNull()", imports = {}))
        @qd.m
        public static <E> E c(@qd.l c<E> cVar) {
            return (E) l0.a.h(cVar);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @ReplaceWith(expression = "receiveCatching().getOrNull()", imports = {}))
        @LowPriorityInOverloadResolution
        @qd.m
        public static <E> Object d(@qd.l c<E> cVar, @qd.l Continuation<? super E> continuation) {
            return l0.a.i(cVar, continuation);
        }
    }

    @qd.l
    p<E> c();
}