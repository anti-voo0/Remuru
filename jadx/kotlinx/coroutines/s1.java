package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlinx.coroutines.r1;

/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8$X¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/s1;", "Lkotlinx/coroutines/q1;", "<init>", "()V", "", "Q1", "", "now", "Lkotlinx/coroutines/r1$c;", "delayedTask", "N1", "(JLkotlinx/coroutines/r1$c;)V", "Ljava/lang/Thread;", "K1", "()Ljava/lang/Thread;", "thread", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class s1 extends q1 {
    @qd.l
    protected abstract Thread K1();

    protected void N1(long j10, @qd.l r1.c cVar) {
        x0.f110841i.p3(j10, cVar);
    }

    protected final void Q1() {
        Thread threadK1 = K1();
        if (Thread.currentThread() != threadK1) {
            b bVarA = c.a();
            if (bVarA != null) {
                bVarA.g(threadK1);
            } else {
                LockSupport.unpark(threadK1);
            }
        }
    }
}