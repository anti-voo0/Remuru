package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.scheduling.a;

/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a \u0010\t\u001a\u00020\u00072\u000e\b\u0004\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0080\b¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u000b\u0010\u0005\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/q1;", "a", "()Lkotlinx/coroutines/q1;", "", "d", "()J", "Lkotlin/Function0;", "", "block", "c", "(Lkotlin/jvm/functions/Function0;)V", "e", "Ljava/lang/Thread;", "", "b", "(Ljava/lang/Thread;)Z", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t1 {
    @qd.l
    public static final q1 a() {
        return new h(Thread.currentThread());
    }

    @h2
    @PublishedApi
    @e1
    public static final boolean b(@qd.l Thread thread) {
        if (thread instanceof a.c) {
            return ((a.c) thread).m();
        }
        return false;
    }

    public static final void c(@qd.l Function0<Unit> function0) {
        function0.invoke();
    }

    @h2
    public static final long d() {
        q1 q1VarA = p3.f110550a.a();
        if (q1VarA != null) {
            return q1VarA.F1();
        }
        return Long.MAX_VALUE;
    }

    @h2
    @PublishedApi
    @e1
    public static final long e() {
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread instanceof a.c) {
            return ((a.c) threadCurrentThread).q();
        }
        throw new IllegalStateException("Expected CoroutineScheduler.Worker, but got " + threadCurrentThread);
    }
}