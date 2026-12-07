package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import androidx.annotation.c1;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ModernAsyncTask.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class d<Params, Progress, Result> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f47091f = "AsyncTask";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f47092g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f47093h = 128;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f47094i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ThreadFactory f47095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final BlockingQueue<Runnable> f47096k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Executor f47097l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f47098m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f47099n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static f f47100o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile Executor f47101p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h<Params, Result> f47102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FutureTask<Result> f47103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile g f47104c = g.PENDING;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicBoolean f47105d = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicBoolean f47106e = new AtomicBoolean();

    /* JADX INFO: compiled from: ModernAsyncTask.java */
    static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f47107a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f47107a.getAndIncrement());
        }
    }

    /* JADX INFO: compiled from: ModernAsyncTask.java */
    class b extends h<Params, Result> {
        b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.concurrent.Callable
        public Result call() throws Exception {
            d.this.f47106e.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) d.this.b(this.f47113a);
                Binder.flushPendingCommands();
                return result;
            } finally {
            }
        }
    }

    /* JADX INFO: compiled from: ModernAsyncTask.java */
    class c extends FutureTask<Result> {
        c(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                d.this.r(get());
            } catch (InterruptedException unused) {
            } catch (CancellationException unused2) {
                d.this.r(null);
            } catch (ExecutionException e10) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e10.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.loader.content.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ModernAsyncTask.java */
    static /* synthetic */ class C0422d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f47110a;

        static {
            int[] iArr = new int[g.values().length];
            f47110a = iArr;
            try {
                iArr[g.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47110a[g.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: ModernAsyncTask.java */
    private static class e<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d f47111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Data[] f47112b;

        e(d dVar, Data... dataArr) {
            this.f47111a = dVar;
            this.f47112b = dataArr;
        }
    }

    /* JADX INFO: compiled from: ModernAsyncTask.java */
    private static class f extends Handler {
        f() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            e eVar = (e) message.obj;
            int i10 = message.what;
            if (i10 == 1) {
                eVar.f47111a.f(eVar.f47112b[0]);
            } else {
                if (i10 != 2) {
                    return;
                }
                eVar.f47111a.getClass();
            }
        }
    }

    /* JADX INFO: compiled from: ModernAsyncTask.java */
    public enum g {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* JADX INFO: compiled from: ModernAsyncTask.java */
    private static abstract class h<Params, Result> implements Callable<Result> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Params[] f47113a;

        h() {
        }
    }

    static {
        a aVar = new a();
        f47095j = aVar;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        f47096k = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, linkedBlockingQueue, aVar);
        f47097l = threadPoolExecutor;
        f47101p = threadPoolExecutor;
    }

    d() {
        b bVar = new b();
        this.f47102a = bVar;
        this.f47103b = new c(bVar);
    }

    public static void d(Runnable runnable) {
        f47101p.execute(runnable);
    }

    private static Handler i() {
        f fVar;
        synchronized (d.class) {
            try {
                if (f47100o == null) {
                    f47100o = new f();
                }
                fVar = f47100o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static void t(Executor executor) {
        f47101p = executor;
    }

    public final boolean a(boolean z10) {
        this.f47105d.set(true);
        return this.f47103b.cancel(z10);
    }

    protected abstract Result b(Params... paramsArr);

    public final d<Params, Progress, Result> c(Params... paramsArr) {
        e(f47101p, paramsArr);
        return this;
    }

    public final d<Params, Progress, Result> e(Executor executor, Params... paramsArr) {
        if (this.f47104c == g.PENDING) {
            this.f47104c = g.RUNNING;
            this.f47102a.f47113a = paramsArr;
            executor.execute(this.f47103b);
            return this;
        }
        int i10 = C0422d.f47110a[this.f47104c.ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i10 != 2) {
            throw new IllegalStateException("We should never reach this state");
        }
        throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
    }

    void f(Result result) {
        if (this.f47105d.get()) {
            m(result);
        } else {
            n(result);
        }
        this.f47104c = g.FINISHED;
    }

    public final Result g() throws ExecutionException, InterruptedException {
        return this.f47103b.get();
    }

    public final Result h(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f47103b.get(j10, timeUnit);
    }

    public final g j() {
        return this.f47104c;
    }

    public final boolean k() {
        return this.f47105d.get();
    }

    protected void l() {
    }

    protected void m(Result result) {
    }

    protected void n(Result result) {
    }

    protected void o() {
    }

    protected void p(Progress... progressArr) {
    }

    Result q(Result result) {
        i().obtainMessage(1, new e(this, result)).sendToTarget();
        return result;
    }

    void r(Result result) {
        if (this.f47106e.get()) {
            return;
        }
        q(result);
    }

    protected final void s(Progress... progressArr) {
        if (this.f47105d.get()) {
            return;
        }
        i().obtainMessage(2, new e(this, progressArr)).sendToTarget();
    }
}