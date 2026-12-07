package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0005¢\u0006\u0004\b\b\u0010\t*\u0010\b\u0007\u0010\u000b\"\u00020\u00012\u00020\u0001B\u0002\b\n¨\u0006\f"}, d2 = {"Ljava/util/concurrent/ExecutorService;", "Lkotlinx/coroutines/x1;", "d", "(Ljava/util/concurrent/ExecutorService;)Lkotlinx/coroutines/x1;", "Ljava/util/concurrent/Executor;", "Lkotlinx/coroutines/m0;", "c", "(Ljava/util/concurrent/Executor;)Lkotlinx/coroutines/m0;", "b", "(Lkotlinx/coroutines/m0;)Ljava/util/concurrent/Executor;", "Lkotlinx/coroutines/a2;", "CloseableCoroutineDispatcher", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class z1 {
    @a2
    public static /* synthetic */ void a() {
    }

    @qd.l
    public static final Executor b(@qd.l m0 m0Var) {
        Executor executorU0;
        x1 x1Var = m0Var instanceof x1 ? (x1) m0Var : null;
        return (x1Var == null || (executorU0 = x1Var.U0()) == null) ? new i1(m0Var) : executorU0;
    }

    @qd.l
    @JvmName(name = "from")
    public static final m0 c(@qd.l Executor executor) {
        m0 m0Var;
        i1 i1Var = executor instanceof i1 ? (i1) executor : null;
        return (i1Var == null || (m0Var = i1Var.f110400a) == null) ? new y1(executor) : m0Var;
    }

    @qd.l
    @JvmName(name = "from")
    public static final x1 d(@qd.l ExecutorService executorService) {
        return new y1(executorService);
    }
}