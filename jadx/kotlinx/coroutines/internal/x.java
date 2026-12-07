package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.h2;

/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001>B!\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ4\u0010\u0011\u001a\u00020\u000f2\n\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0016\u0010\u0010\u001a\u0012\u0012\b\u0012\u00060\u000eR\u00020\u0000\u0012\u0004\u0012\u00020\u000f0\rH\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J&\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001aH\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ,\u0010!\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u00182\n\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0096\u0001¢\u0006\u0004\b!\u0010\"J!\u0010#\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\n\u0010\f\u001a\u00060\nj\u0002`\u000bH\u0016¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\n\u0010\f\u001a\u00060\nj\u0002`\u000bH\u0017¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010)J\u0018\u0010+\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u0018H\u0097A¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001e\u00106\u001a\f\u0012\b\u0012\u00060\nj\u0002`\u000b038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010;\u001a\u000607j\u0002`88\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u000b\u0010=\u001a\u00020<8\u0002X\u0082\u0004¨\u0006?"}, d2 = {"Lkotlinx/coroutines/internal/x;", "Lkotlinx/coroutines/m0;", "Lkotlinx/coroutines/b1;", "dispatcher", "", "parallelism", "", "name", "<init>", "(Lkotlinx/coroutines/m0;ILjava/lang/String;)V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/x$a;", "", "startWorker", "W0", "(Ljava/lang/Runnable;Lkotlin/jvm/functions/Function1;)V", "", "u1", "()Z", "m1", "()Ljava/lang/Runnable;", "", "timeMillis", "Lkotlinx/coroutines/n;", "continuation", "c0", "(JLkotlinx/coroutines/n;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/m1;", "l0", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/m1;", "M0", "(ILjava/lang/String;)Lkotlinx/coroutines/m0;", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "w0", "toString", "()Ljava/lang/String;", "time", "delay", "(J)V", "d", "Lkotlinx/coroutines/m0;", "e", "I", "f", "Ljava/lang/String;", "Lkotlinx/coroutines/internal/e0;", "g", "Lkotlinx/coroutines/internal/e0;", "queue", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "h", "Ljava/lang/Object;", "workerAllocationLock", "Lkotlinx/atomicfu/AtomicInt;", "runningWorkers", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLimitedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LimitedDispatcher.kt\nkotlinx/coroutines/internal/LimitedDispatcher\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,135:1\n62#1,8:136\n62#1,8:144\n27#2:152\n27#2:154\n16#3:153\n16#3:155\n*S KotlinDebug\n*F\n+ 1 LimitedDispatcher.kt\nkotlinx/coroutines/internal/LimitedDispatcher\n*L\n44#1:136,8\n51#1:144,8\n75#1:152\n88#1:154\n75#1:153\n88#1:155\n*E\n"})
public final class x extends kotlinx.coroutines.m0 implements kotlinx.coroutines.b1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f110502i = AtomicIntegerFieldUpdater.newUpdater(x.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ kotlinx.coroutines.b1 f110503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.m0 f110504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f110505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final String f110506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final e0<Runnable> f110507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Object f110508h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: compiled from: LimitedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00060\u0001j\u0002`\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/internal/x$a;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "currentTask", "<init>", "(Lkotlinx/coroutines/internal/x;Ljava/lang/Runnable;)V", "", "run", "()V", "a", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private Runnable f110509a;

        public a(@qd.l Runnable runnable) {
            this.f110509a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f110509a.run();
                } catch (Throwable th) {
                    kotlinx.coroutines.o0.b(EmptyCoroutineContext.f108033a, th);
                }
                Runnable runnableM1 = x.this.m1();
                if (runnableM1 == null) {
                    return;
                }
                this.f110509a = runnableM1;
                i10++;
                if (i10 >= 16 && x.this.f110504d.H0(x.this)) {
                    x.this.f110504d.q0(x.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x(@qd.l kotlinx.coroutines.m0 m0Var, int i10, @qd.m String str) {
        kotlinx.coroutines.b1 b1Var = m0Var instanceof kotlinx.coroutines.b1 ? (kotlinx.coroutines.b1) m0Var : null;
        this.f110503c = b1Var == null ? kotlinx.coroutines.y0.a() : b1Var;
        this.f110504d = m0Var;
        this.f110505e = i10;
        this.f110506f = str;
        this.f110507g = new e0<>(false);
        this.f110508h = new Object();
    }

    private final void W0(Runnable runnable, Function1<? super a, Unit> function1) {
        Runnable runnableM1;
        this.f110507g.a(runnable);
        if (f110502i.get(this) < this.f110505e && u1() && (runnableM1 = m1()) != null) {
            function1.invoke(new a(runnableM1));
        }
    }

    private final /* synthetic */ int b1() {
        return this.runningWorkers$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable m1() {
        while (true) {
            Runnable runnable = (Runnable) this.f110507g.j();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f110508h) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f110502i;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f110507g.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    private final /* synthetic */ void r1(int i10) {
        this.runningWorkers$volatile = i10;
    }

    private final boolean u1() {
        synchronized (this.f110508h) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f110502i;
            if (atomicIntegerFieldUpdater.get(this) >= this.f110505e) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.m0
    @qd.l
    public kotlinx.coroutines.m0 M0(int i10, @qd.m String str) {
        y.a(i10);
        return i10 >= this.f110505e ? y.b(this, str) : super.M0(i10, str);
    }

    @Override // kotlinx.coroutines.b1
    public void c0(long j10, @qd.l kotlinx.coroutines.n<? super Unit> nVar) {
        this.f110503c.c0(j10, nVar);
    }

    @Override // kotlinx.coroutines.b1
    @qd.l
    public kotlinx.coroutines.m1 l0(long j10, @qd.l Runnable runnable, @qd.l CoroutineContext coroutineContext) {
        return this.f110503c.l0(j10, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.b1
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @qd.m
    public Object p0(long j10, @qd.l Continuation<? super Unit> continuation) {
        return this.f110503c.p0(j10, continuation);
    }

    @Override // kotlinx.coroutines.m0
    public void q0(@qd.l CoroutineContext coroutineContext, @qd.l Runnable runnable) {
        Runnable runnableM1;
        this.f110507g.a(runnable);
        if (f110502i.get(this) >= this.f110505e || !u1() || (runnableM1 = m1()) == null) {
            return;
        }
        this.f110504d.q0(this, new a(runnableM1));
    }

    @Override // kotlinx.coroutines.m0
    @qd.l
    public String toString() {
        String str = this.f110506f;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f110504d);
        sb2.append(".limitedParallelism(");
        return androidx.collection.j0.a(sb2, this.f110505e, ')');
    }

    @Override // kotlinx.coroutines.m0
    @h2
    public void w0(@qd.l CoroutineContext coroutineContext, @qd.l Runnable runnable) {
        Runnable runnableM1;
        this.f110507g.a(runnable);
        if (f110502i.get(this) >= this.f110505e || !u1() || (runnableM1 = m1()) == null) {
            return;
        }
        this.f110504d.w0(this, new a(runnableM1));
    }
}