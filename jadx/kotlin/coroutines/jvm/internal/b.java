package kotlin.coroutines.jvm.internal;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RunSuspend.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0007\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\u0004R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lkotlin/coroutines/jvm/internal/b;", "Lkotlin/coroutines/Continuation;", "", "<init>", "()V", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "a", "Lkotlin/Result;", "b", "()Lkotlin/Result;", "c", "(Lkotlin/Result;)V", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class b implements Continuation<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private Result<Unit> f108064a;

    public final void a() {
        synchronized (this) {
            while (true) {
                try {
                    Result<Unit> result = this.f108064a;
                    if (result == null) {
                        wait();
                    } else {
                        ResultKt.n(result.l());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @m
    public final Result<Unit> b() {
        return this.f108064a;
    }

    public final void c(@m Result<Unit> result) {
        this.f108064a = result;
    }

    @Override // kotlin.coroutines.Continuation
    @l
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.f108033a;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(@l Object obj) {
        synchronized (this) {
            this.f108064a = Result.a(obj);
            notifyAll();
            Unit unit = Unit.f107790a;
        }
    }
}