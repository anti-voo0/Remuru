package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r1;

/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0015\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u001b\u0010\u0010\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00122\n\u0010\u001a\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0006H\u0000¢\u0006\u0004\b!\u0010\u0005J\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0012¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020%8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,R\u001e\u00100\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b0\u00101\u0012\u0004\b2\u0010\u0005R\u0014\u00106\u001a\u0002038\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00108\u001a\u0002038\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u00105R\u0014\u0010:\u001a\u0002038\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u00105R\u0014\u0010<\u001a\u0002038\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u00105R\u0014\u0010>\u001a\u0002038\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u00105R\u0016\u0010?\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00105R\u0014\u0010A\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\rR\u0014\u0010C\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\rR\u0014\u0010E\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\nR\u0014\u0010G\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\r¨\u0006H"}, d2 = {"Lkotlinx/coroutines/x0;", "Lkotlinx/coroutines/r1;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "<init>", "()V", "", "y4", "Ljava/lang/Thread;", "U3", "()Ljava/lang/Thread;", "", "w4", "()Z", "P3", "task", "a2", "(Ljava/lang/Runnable;)V", "", "now", "Lkotlinx/coroutines/r1$c;", "delayedTask", "N1", "(JLkotlinx/coroutines/r1$c;)V", "shutdown", "timeMillis", "block", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/m1;", "l0", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/m1;", "run", "g4", "timeout", "C4", "(J)V", "", "toString", "()Ljava/lang/String;", "j", "Ljava/lang/String;", "THREAD_NAME", "k", "J", "DEFAULT_KEEP_ALIVE_MS", "l", "KEEP_ALIVE_NANOS", "_thread", "Ljava/lang/Thread;", "o4", "", "m", "I", "FRESH", "n", "ACTIVE", "o", "SHUTDOWN_REQ", "p", "SHUTDOWN_ACK", "q", "SHUTDOWN", "debugStatus", "q4", "isShutDown", "t4", "isShutdownRequested", "K1", "thread", "u4", "isThreadPresent", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultExecutor.kt\nkotlinx/coroutines/DefaultExecutor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
public final class x0 extends r1 implements Runnable {

    @qd.m
    private static volatile Thread _thread = null;
    private static volatile int debugStatus = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final x0 f110841i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final String f110842j = "kotlinx.coroutines.DefaultExecutor";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f110843k = 1000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f110844l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f110845m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f110846n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f110847o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f110848p = 3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f110849q = 4;

    static {
        Long l10;
        x0 x0Var = new x0();
        f110841i = x0Var;
        q1.r1(x0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        f110844l = timeUnit.toNanos(l10.longValue());
    }

    private x0() {
    }

    private final synchronized void P3() {
        if (t4()) {
            debugStatus = 3;
            Z2();
            notifyAll();
        }
    }

    private final synchronized Thread U3() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f110841i.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private static /* synthetic */ void o4() {
    }

    private final boolean q4() {
        return debugStatus == 4;
    }

    private final boolean t4() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    private final synchronized boolean w4() {
        if (t4()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    private final void y4() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void C4(long j10) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() + j10;
            if (!t4()) {
                debugStatus = 2;
            }
            while (debugStatus != 3 && _thread != null) {
                Thread thread = _thread;
                if (thread != null) {
                    b bVarA = c.a();
                    if (bVarA != null) {
                        bVarA.g(thread);
                    } else {
                        LockSupport.unpark(thread);
                    }
                }
                if (jCurrentTimeMillis - System.currentTimeMillis() <= 0) {
                    break;
                } else {
                    wait(j10);
                }
            }
            debugStatus = 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // kotlinx.coroutines.s1
    @qd.l
    protected Thread K1() {
        Thread thread = _thread;
        return thread == null ? U3() : thread;
    }

    @Override // kotlinx.coroutines.s1
    protected void N1(long j10, @qd.l r1.c cVar) {
        y4();
        throw null;
    }

    @Override // kotlinx.coroutines.r1
    public void a2(@qd.l Runnable runnable) {
        if (q4()) {
            y4();
            throw null;
        }
        super.a2(runnable);
    }

    public final synchronized void g4() {
        debugStatus = 0;
        U3();
        while (debugStatus == 0) {
            wait();
        }
    }

    @Override // kotlinx.coroutines.r1, kotlinx.coroutines.b1
    @qd.l
    public m1 l0(long j10, @qd.l Runnable runnable, @qd.l CoroutineContext coroutineContext) {
        return A3(j10, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        p3.f110550a.d(this);
        b bVarA = c.a();
        if (bVarA != null) {
            bVarA.d();
        }
        try {
            if (!w4()) {
                _thread = null;
                P3();
                b bVarA2 = c.a();
                if (bVarA2 != null) {
                    bVarA2.h();
                }
                if (u1()) {
                    return;
                }
                K1();
                return;
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jF1 = F1();
                if (jF1 == Long.MAX_VALUE) {
                    b bVarA3 = c.a();
                    long jB = bVarA3 != null ? bVarA3.b() : System.nanoTime();
                    if (j10 == Long.MAX_VALUE) {
                        j10 = f110844l + jB;
                    }
                    long j11 = j10 - jB;
                    if (j11 <= 0) {
                        _thread = null;
                        P3();
                        b bVarA4 = c.a();
                        if (bVarA4 != null) {
                            bVarA4.h();
                        }
                        if (u1()) {
                            return;
                        }
                        K1();
                        return;
                    }
                    if (jF1 > j11) {
                        jF1 = j11;
                    }
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (jF1 > 0) {
                    if (t4()) {
                        _thread = null;
                        P3();
                        b bVarA5 = c.a();
                        if (bVarA5 != null) {
                            bVarA5.h();
                        }
                        if (u1()) {
                            return;
                        }
                        K1();
                        return;
                    }
                    b bVarA6 = c.a();
                    if (bVarA6 != null) {
                        bVarA6.c(this, jF1);
                    } else {
                        LockSupport.parkNanos(this, jF1);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            P3();
            b bVarA7 = c.a();
            if (bVarA7 != null) {
                bVarA7.h();
            }
            if (!u1()) {
                K1();
            }
            throw th;
        }
    }

    @Override // kotlinx.coroutines.r1, kotlinx.coroutines.q1
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // kotlinx.coroutines.m0
    @qd.l
    public String toString() {
        return "DefaultExecutor";
    }

    public final boolean u4() {
        return _thread != null;
    }
}