package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lkotlinx/coroutines/g;", "T", "Lkotlinx/coroutines/a;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "Ljava/lang/Thread;", "blockedThread", "Lkotlinx/coroutines/q1;", "eventLoop", "<init>", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Thread;Lkotlinx/coroutines/q1;)V", "", "state", "", "C0", "(Ljava/lang/Object;)V", "f2", "()Ljava/lang/Object;", "d", "Ljava/lang/Thread;", "e", "Lkotlinx/coroutines/q1;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/BlockingCoroutine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
final class g<T> extends a<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Thread f110385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final q1 f110386e;

    public g(@qd.l CoroutineContext coroutineContext, @qd.l Thread thread, @qd.m q1 q1Var) {
        super(coroutineContext, true, true);
        this.f110385d = thread;
        this.f110386e = q1Var;
    }

    @Override // kotlinx.coroutines.s2
    protected void C0(@qd.m Object obj) {
        if (Intrinsics.g(Thread.currentThread(), this.f110385d)) {
            return;
        }
        Thread thread = this.f110385d;
        b bVarA = c.a();
        if (bVarA != null) {
            bVarA.g(thread);
        } else {
            LockSupport.unpark(thread);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T f2() throws Throwable {
        b bVarA = c.a();
        if (bVarA != null) {
            bVarA.d();
        }
        try {
            q1 q1Var = this.f110386e;
            if (q1Var != null) {
                q1.r1(q1Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    q1 q1Var2 = this.f110386e;
                    long jF1 = q1Var2 != null ? q1Var2.F1() : Long.MAX_VALUE;
                    if (o()) {
                        q1 q1Var3 = this.f110386e;
                        if (q1Var3 != null) {
                            q1.V0(q1Var3, false, 1, null);
                        }
                        T t10 = (T) t2.h(g1());
                        c0 c0Var = t10 instanceof c0 ? (c0) t10 : null;
                        if (c0Var == null) {
                            return t10;
                        }
                        throw c0Var.f108955a;
                    }
                    b bVarA2 = c.a();
                    if (bVarA2 != null) {
                        bVarA2.c(this, jF1);
                    } else {
                        LockSupport.parkNanos(this, jF1);
                    }
                } catch (Throwable th) {
                    q1 q1Var4 = this.f110386e;
                    if (q1Var4 != null) {
                        q1.V0(q1Var4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            H0(interruptedException);
            throw interruptedException;
        } finally {
            b bVarA3 = c.a();
            if (bVarA3 != null) {
                bVarA3.h();
            }
        }
    }
}