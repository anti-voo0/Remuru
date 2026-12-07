package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.flow.internal.p;
import kotlinx.coroutines.m2;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Context.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0010\u0010\u000b\u001a\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"T", "Lkotlinx/coroutines/flow/i;", "", "capacity", "Lkotlinx/coroutines/channels/j;", "onBufferOverflow", "b", "(Lkotlinx/coroutines/flow/i;ILkotlinx/coroutines/channels/j;)Lkotlinx/coroutines/flow/i;", "a", "(Lkotlinx/coroutines/flow/i;I)Lkotlinx/coroutines/flow/i;", "g", "(Lkotlinx/coroutines/flow/i;)Lkotlinx/coroutines/flow/i;", "Lkotlin/coroutines/CoroutineContext;", "context", "h", "(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/flow/i;", "e", "", "f", "(Lkotlin/coroutines/CoroutineContext;)V", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class p {
    @qd.l
    public static final <T> i<T> b(@qd.l i<? extends T> iVar, int i10, @qd.l kotlinx.coroutines.channels.j jVar) {
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ", i10).toString());
        }
        if (i10 == -1 && jVar != kotlinx.coroutines.channels.j.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == -1) {
            jVar = kotlinx.coroutines.channels.j.DROP_OLDEST;
            i10 = 0;
        }
        int i11 = i10;
        kotlinx.coroutines.channels.j jVar2 = jVar;
        return iVar instanceof kotlinx.coroutines.flow.internal.p ? p.a.a((kotlinx.coroutines.flow.internal.p) iVar, null, i11, jVar2, 1, null) : new kotlinx.coroutines.flow.internal.h(iVar, null, i11, jVar2, 2, null);
    }

    public static /* synthetic */ i c(i iVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -2;
        }
        return d(iVar, i10, null, 2, null);
    }

    public static i d(i iVar, int i10, kotlinx.coroutines.channels.j jVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -2;
        }
        if ((i11 & 2) != 0) {
            jVar = kotlinx.coroutines.channels.j.SUSPEND;
        }
        return b(iVar, i10, jVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final <T> i<T> e(@qd.l i<? extends T> iVar) {
        return iVar instanceof c ? iVar : new d(iVar);
    }

    private static final void f(CoroutineContext coroutineContext) {
        if (coroutineContext.e(m2.Z1) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + coroutineContext).toString());
    }

    @qd.l
    public static final <T> i<T> g(@qd.l i<? extends T> iVar) {
        return d(iVar, -1, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final <T> i<T> h(@qd.l i<? extends T> iVar, @qd.l CoroutineContext coroutineContext) {
        f(coroutineContext);
        return coroutineContext.equals(EmptyCoroutineContext.f108033a) ? iVar : iVar instanceof kotlinx.coroutines.flow.internal.p ? p.a.a((kotlinx.coroutines.flow.internal.p) iVar, coroutineContext, 0, null, 6, null) : new kotlinx.coroutines.flow.internal.h(iVar, coroutineContext, 0, null, 12, null);
    }
}