package kotlinx.coroutines.channels;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlinx.coroutines.channels.m0;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "E", "Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/channels/m0;", "c", "()Lkotlinx/coroutines/channels/m0;", "channel", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface j0<E> extends r0, m0<E> {

    /* JADX INFO: compiled from: Produce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
        public static <E> boolean a(@qd.l j0<? super E> j0Var, E e10) {
            return m0.a.c(j0Var, e10);
        }
    }

    @qd.l
    m0<E> c();
}