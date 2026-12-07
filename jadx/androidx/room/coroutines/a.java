package androidx.room.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionPoolImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/room/coroutines/a;", "Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlin/coroutines/CoroutineContext$Key;", "key", "Landroidx/room/coroutines/r;", "connectionWrapper", "<init>", "(Lkotlin/coroutines/CoroutineContext$Key;Landroidx/room/coroutines/r;)V", "a", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "b", "Landroidx/room/coroutines/r;", "c", "()Landroidx/room/coroutines/r;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class a implements CoroutineContext.Element {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final CoroutineContext.Key<a> f62040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final r f62041b;

    public a(@qd.l CoroutineContext.Key<a> key, @qd.l r connectionWrapper) {
        Intrinsics.p(key, "key");
        Intrinsics.p(connectionWrapper, "connectionWrapper");
        this.f62040a = key;
        this.f62041b = connectionWrapper;
    }

    @Override // kotlin.coroutines.CoroutineContext
    @qd.l
    public CoroutineContext P(@qd.l CoroutineContext coroutineContext) {
        return CoroutineContext.Element.DefaultImpls.d(this, coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @qd.l
    public CoroutineContext a(@qd.l CoroutineContext.Key<?> key) {
        return CoroutineContext.Element.DefaultImpls.c(this, key);
    }

    @qd.l
    public final r c() {
        return this.f62041b;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @qd.m
    public <E extends CoroutineContext.Element> E e(@qd.l CoroutineContext.Key<E> key) {
        return (E) CoroutineContext.Element.DefaultImpls.b(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @qd.l
    public CoroutineContext.Key<a> getKey() {
        return this.f62040a;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R k(R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineContext.Element.DefaultImpls.a(this, r10, function2);
    }
}