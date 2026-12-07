package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\t\u001a\u00020\u00012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0096\u0001¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0096\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/flow/internal/l;", "Lkotlin/coroutines/CoroutineContext;", "", "e", "originalContext", "<init>", "(Ljava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/coroutines/CoroutineContext$Key;", "key", "a", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext;", "context", "P", "(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;", "b", "Ljava/lang/Throwable;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l implements CoroutineContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ CoroutineContext f109940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public final Throwable f109941b;

    public l(@qd.l Throwable th, @qd.l CoroutineContext coroutineContext) {
        this.f109940a = coroutineContext;
        this.f109941b = th;
    }

    @Override // kotlin.coroutines.CoroutineContext
    @qd.l
    public CoroutineContext P(@qd.l CoroutineContext coroutineContext) {
        return this.f109940a.P(coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @qd.l
    public CoroutineContext a(@qd.l CoroutineContext.Key<?> key) {
        return this.f109940a.a(key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @qd.m
    public <E extends CoroutineContext.Element> E e(@qd.l CoroutineContext.Key<E> key) {
        return (E) this.f109940a.e(key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R k(R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) this.f109940a.k(r10, function2);
    }
}