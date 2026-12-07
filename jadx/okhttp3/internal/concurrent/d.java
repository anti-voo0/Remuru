package okhttp3.internal.concurrent;

import gc.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TaskRunner.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0003\u001d\"\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010&R\u0016\u0010)\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010/¨\u00061"}, d2 = {"Lokhttp3/internal/concurrent/d;", "", "Lokhttp3/internal/concurrent/d$a;", "backend", "<init>", "(Lokhttp3/internal/concurrent/d$a;)V", "Lokhttp3/internal/concurrent/a;", "task", "", "f", "(Lokhttp3/internal/concurrent/a;)V", "k", "", "delayNanos", "d", "(Lokhttp3/internal/concurrent/a;J)V", "Lokhttp3/internal/concurrent/c;", "taskQueue", "i", "(Lokhttp3/internal/concurrent/c;)V", "e", "()Lokhttp3/internal/concurrent/a;", "j", "()Lokhttp3/internal/concurrent/c;", "", "c", "()Ljava/util/List;", "g", "()V", "a", "Lokhttp3/internal/concurrent/d$a;", "h", "()Lokhttp3/internal/concurrent/d$a;", "", "b", "I", "nextQueueName", "", "Z", "coordinatorWaiting", "J", "coordinatorWakeUpAt", "", "Ljava/util/List;", "busyQueues", "readyQueues", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "runnable", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTaskRunner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskRunner.kt\nokhttp3/internal/concurrent/TaskRunner\n+ 2 Util.kt\nokhttp3/internal/Util\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,314:1\n608#2,4:315\n608#2,4:319\n615#2,4:323\n608#2,4:327\n608#2,4:331\n1#3:335\n*S KotlinDebug\n*F\n+ 1 TaskRunner.kt\nokhttp3/internal/concurrent/TaskRunner\n*L\n79#1:315,4\n97#1:319,4\n108#1:323,4\n126#1:327,4\n152#1:331,4\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    public static final b f114952h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    @JvmField
    public static final d f114953i = new d(new c(f.Y(f.f98162i + " TaskRunner", true)));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private static final Logger f114954j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final a f114955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f114956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f114957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f114958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final List<okhttp3.internal.concurrent.c> f114959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final List<okhttp3.internal.concurrent.c> f114960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final Runnable f114961g;

    /* JADX INFO: compiled from: TaskRunner.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0006J\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/concurrent/d$a;", "", "Lokhttp3/internal/concurrent/d;", "taskRunner", "", "c", "(Lokhttp3/internal/concurrent/d;)V", "", "nanoTime", "()J", "a", "nanos", "b", "(Lokhttp3/internal/concurrent/d;J)V", "Ljava/lang/Runnable;", "runnable", "execute", "(Ljava/lang/Runnable;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a {
        void a(@l d dVar);

        void b(@l d dVar, long j10);

        void c(@l d dVar);

        void execute(@l Runnable runnable);

        long nanoTime();
    }

    /* JADX INFO: compiled from: TaskRunner.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lokhttp3/internal/concurrent/d$b;", "", "<init>", "()V", "Ljava/util/logging/Logger;", "logger", "Ljava/util/logging/Logger;", "a", "()Ljava/util/logging/Logger;", "Lokhttp3/internal/concurrent/d;", "INSTANCE", "Lokhttp3/internal/concurrent/d;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @l
        public final Logger a() {
            return d.f114954j;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: TaskRunner.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019¨\u0006\u001b"}, d2 = {"Lokhttp3/internal/concurrent/d$c;", "Lokhttp3/internal/concurrent/d$a;", "Ljava/util/concurrent/ThreadFactory;", "threadFactory", "<init>", "(Ljava/util/concurrent/ThreadFactory;)V", "Lokhttp3/internal/concurrent/d;", "taskRunner", "", "c", "(Lokhttp3/internal/concurrent/d;)V", "", "nanoTime", "()J", "a", "nanos", "b", "(Lokhttp3/internal/concurrent/d;J)V", "Ljava/lang/Runnable;", "runnable", "execute", "(Ljava/lang/Runnable;)V", "d", "()V", "Ljava/util/concurrent/ThreadPoolExecutor;", "Ljava/util/concurrent/ThreadPoolExecutor;", "executor", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTaskRunner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskRunner.kt\nokhttp3/internal/concurrent/TaskRunner$RealBackend\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,314:1\n560#2:315\n*S KotlinDebug\n*F\n+ 1 TaskRunner.kt\nokhttp3/internal/concurrent/TaskRunner$RealBackend\n*L\n281#1:315\n*E\n"})
    public static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final ThreadPoolExecutor f114962a;

        public c(@l ThreadFactory threadFactory) {
            Intrinsics.p(threadFactory, "threadFactory");
            this.f114962a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // okhttp3.internal.concurrent.d.a
        public void a(@l d taskRunner) {
            Intrinsics.p(taskRunner, "taskRunner");
            taskRunner.notify();
        }

        @Override // okhttp3.internal.concurrent.d.a
        public void b(@l d taskRunner, long j10) throws InterruptedException {
            Intrinsics.p(taskRunner, "taskRunner");
            long j11 = j10 / 1000000;
            long j12 = j10 - (1000000 * j11);
            if (j11 > 0 || j10 > 0) {
                taskRunner.wait(j11, (int) j12);
            }
        }

        @Override // okhttp3.internal.concurrent.d.a
        public void c(@l d taskRunner) {
            Intrinsics.p(taskRunner, "taskRunner");
        }

        public final void d() {
            this.f114962a.shutdown();
        }

        @Override // okhttp3.internal.concurrent.d.a
        public void execute(@l Runnable runnable) {
            Intrinsics.p(runnable, "runnable");
            this.f114962a.execute(runnable);
        }

        @Override // okhttp3.internal.concurrent.d.a
        public long nanoTime() {
            return System.nanoTime();
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.concurrent.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TaskRunner.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"okhttp3/internal/concurrent/d$d", "Ljava/lang/Runnable;", "", "run", "()V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTaskRunner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskRunner.kt\nokhttp3/internal/concurrent/TaskRunner$runnable$1\n+ 2 TaskLogger.kt\nokhttp3/internal/concurrent/TaskLoggerKt\n*L\n1#1,314:1\n35#2,19:315\n*S KotlinDebug\n*F\n+ 1 TaskRunner.kt\nokhttp3/internal/concurrent/TaskRunner$runnable$1\n*L\n62#1:315,19\n*E\n"})
    public static final class RunnableC1258d implements Runnable {
        RunnableC1258d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            okhttp3.internal.concurrent.a aVarE;
            long jNanoTime;
            while (true) {
                d dVar = d.this;
                synchronized (dVar) {
                    aVarE = dVar.e();
                }
                if (aVarE == null) {
                    return;
                }
                okhttp3.internal.concurrent.c cVarD = aVarE.d();
                Intrinsics.m(cVarD);
                d dVar2 = d.this;
                d.f114952h.getClass();
                boolean zIsLoggable = d.f114954j.isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jNanoTime = cVarD.k().h().nanoTime();
                    okhttp3.internal.concurrent.b.c(aVarE, cVarD, "starting");
                } else {
                    jNanoTime = -1;
                }
                try {
                    try {
                        dVar2.k(aVarE);
                        Unit unit = Unit.f107790a;
                        if (zIsLoggable) {
                            okhttp3.internal.concurrent.b.c(aVarE, cVarD, "finished run in ".concat(okhttp3.internal.concurrent.b.b(cVarD.k().h().nanoTime() - jNanoTime)));
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    if (zIsLoggable) {
                        okhttp3.internal.concurrent.b.c(aVarE, cVarD, "failed a run in ".concat(okhttp3.internal.concurrent.b.b(cVarD.k().h().nanoTime() - jNanoTime)));
                    }
                    throw th;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(d.class.getName());
        Intrinsics.o(logger, "getLogger(TaskRunner::class.java.name)");
        f114954j = logger;
    }

    public d(@l a backend) {
        Intrinsics.p(backend, "backend");
        this.f114955a = backend;
        this.f114956b = 10000;
        this.f114959e = new ArrayList();
        this.f114960f = new ArrayList();
        this.f114961g = new RunnableC1258d();
    }

    private final void d(okhttp3.internal.concurrent.a aVar, long j10) {
        if (f.f98161h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        okhttp3.internal.concurrent.c cVarD = aVar.d();
        Intrinsics.m(cVarD);
        if (cVarD.e() != aVar) {
            throw new IllegalStateException("Check failed.");
        }
        boolean zF = cVarD.f();
        cVarD.s(false);
        cVarD.r(null);
        this.f114959e.remove(cVarD);
        if (j10 != -1 && !zF && !cVarD.j()) {
            cVarD.q(aVar, j10, true);
        }
        if (cVarD.g().isEmpty()) {
            return;
        }
        this.f114960f.add(cVarD);
    }

    private final void f(okhttp3.internal.concurrent.a aVar) {
        if (f.f98161h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        aVar.g(-1L);
        okhttp3.internal.concurrent.c cVarD = aVar.d();
        Intrinsics.m(cVarD);
        cVarD.g().remove(aVar);
        this.f114960f.remove(cVarD);
        cVarD.r(aVar);
        this.f114959e.add(cVarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(okhttp3.internal.concurrent.a aVar) {
        if (f.f98161h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(aVar.b());
        try {
            long jF = aVar.f();
            synchronized (this) {
                d(aVar, jF);
                Unit unit = Unit.f107790a;
            }
            threadCurrentThread.setName(name);
        } catch (Throwable th) {
            synchronized (this) {
                d(aVar, -1L);
                Unit unit2 = Unit.f107790a;
                threadCurrentThread.setName(name);
                throw th;
            }
        }
    }

    @l
    public final List<okhttp3.internal.concurrent.c> c() {
        List<okhttp3.internal.concurrent.c> listI4;
        synchronized (this) {
            listI4 = CollectionsKt.I4(this.f114959e, this.f114960f);
        }
        return listI4;
    }

    @m
    public final okhttp3.internal.concurrent.a e() {
        boolean z10;
        if (f.f98161h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        while (true) {
            if (this.f114960f.isEmpty()) {
                break;
            }
            long jNanoTime = this.f114955a.nanoTime();
            Iterator<okhttp3.internal.concurrent.c> it = this.f114960f.iterator();
            long jMin = Long.MAX_VALUE;
            okhttp3.internal.concurrent.a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                okhttp3.internal.concurrent.a aVar2 = it.next().g().get(0);
                long jMax = Math.max(0L, aVar2.c() - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar != null) {
                        z10 = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                f(aVar);
                if (z10 || (!this.f114957c && !this.f114960f.isEmpty())) {
                    this.f114955a.execute(this.f114961g);
                }
                return aVar;
            }
            if (!this.f114957c) {
                this.f114957c = true;
                this.f114958d = jNanoTime + jMin;
                try {
                    try {
                        this.f114955a.b(this, jMin);
                    } catch (InterruptedException unused) {
                        g();
                    }
                } finally {
                    this.f114957c = false;
                }
            } else if (jMin < this.f114958d - jNanoTime) {
                this.f114955a.a(this);
            }
        }
        return null;
    }

    public final void g() {
        int size = this.f114959e.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                this.f114959e.get(size).b();
            }
        }
        for (int size2 = this.f114960f.size() - 1; -1 < size2; size2--) {
            okhttp3.internal.concurrent.c cVar = this.f114960f.get(size2);
            cVar.b();
            if (cVar.g().isEmpty()) {
                this.f114960f.remove(size2);
            }
        }
    }

    @l
    public final a h() {
        return this.f114955a;
    }

    public final void i(@l okhttp3.internal.concurrent.c taskQueue) {
        Intrinsics.p(taskQueue, "taskQueue");
        if (f.f98161h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (taskQueue.e() == null) {
            if (taskQueue.g().isEmpty()) {
                this.f114960f.remove(taskQueue);
            } else {
                f.c(this.f114960f, taskQueue);
            }
        }
        if (this.f114957c) {
            this.f114955a.a(this);
        } else {
            this.f114955a.execute(this.f114961g);
        }
    }

    @l
    public final okhttp3.internal.concurrent.c j() {
        int i10;
        synchronized (this) {
            i10 = this.f114956b;
            this.f114956b = i10 + 1;
        }
        return new okhttp3.internal.concurrent.c(this, android.support.v4.media.a.a("Q", i10));
    }
}