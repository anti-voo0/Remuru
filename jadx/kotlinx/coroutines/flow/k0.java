package kotlinx.coroutines.flow;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096A¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0011\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00198\u0016X\u0096\u0005R\u000b\u0010\u001b\u001a\u00028\u00008\u0016X\u0096\u0005¨\u0006\u001c"}, d2 = {"Lkotlinx/coroutines/flow/k0;", "T", "Lkotlinx/coroutines/flow/x0;", "Lkotlinx/coroutines/flow/c;", "Lkotlinx/coroutines/flow/internal/p;", "flow", "Lkotlinx/coroutines/m2;", "job", "<init>", "(Lkotlinx/coroutines/flow/x0;Lkotlinx/coroutines/m2;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lkotlinx/coroutines/channels/j;", "onBufferOverflow", "Lkotlinx/coroutines/flow/i;", "b", "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/j;)Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;)Ljava/lang/Void;", "Lkotlinx/coroutines/m2;", "", "replayCache", "value", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class k0<T> implements x0<T>, c<T>, kotlinx.coroutines.flow.internal.p<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ x0<T> f109971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final m2 f109972b;

    /* JADX WARN: Multi-variable type inference failed */
    public k0(@qd.l x0<? extends T> x0Var, @qd.m m2 m2Var) {
        this.f109971a = x0Var;
        this.f109972b = m2Var;
    }

    @Override // kotlinx.coroutines.flow.m0
    @qd.l
    public List<T> a() {
        return this.f109971a.a();
    }

    @Override // kotlinx.coroutines.flow.internal.p
    @qd.l
    public i<T> b(@qd.l CoroutineContext coroutineContext, int i10, @qd.l kotlinx.coroutines.channels.j jVar) {
        return z0.d(this, coroutineContext, i10, jVar);
    }

    @Override // kotlinx.coroutines.flow.m0, kotlinx.coroutines.flow.i
    @qd.m
    public Object collect(@qd.l j<? super T> jVar, @qd.l Continuation<?> continuation) {
        return this.f109971a.collect(jVar, continuation);
    }

    @Override // kotlinx.coroutines.flow.x0
    public T getValue() {
        return this.f109971a.getValue();
    }
}