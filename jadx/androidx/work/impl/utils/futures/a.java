package androidx.work.impl.utils.futures;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.k;
import androidx.compose.runtime.snapshots.p0;
import com.google.common.util.concurrent.t1;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: AbstractFuture.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public abstract class a<V> implements t1<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f65739d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f65740e = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f65741f = 1000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final b f65742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f65743h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    volatile Object f65744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    volatile e f65745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    volatile i f65746c;

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static abstract class b {
        private b() {
        }

        abstract boolean a(a<?> future, e expect, e update);

        abstract boolean b(a<?> future, Object expect, Object update);

        abstract boolean c(a<?> future, i expect, i update);

        abstract void d(i waiter, i newValue);

        abstract void e(i waiter, Thread newValue);

        b(C0660a c0660a) {
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f65747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f65748d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f65749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        final Throwable f65750b;

        static {
            if (a.f65739d) {
                f65748d = null;
                f65747c = null;
            } else {
                f65748d = new c(false, null);
                f65747c = new c(true, null);
            }
        }

        c(boolean wasInterrupted, @q0 Throwable cause) {
            this.f65749a = wasInterrupted;
            this.f65750b = cause;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f65751b = new d(new C0661a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f65752a;

        /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractFuture.java */
        class C0661a extends Throwable {
            C0661a(String message) {
                super(message);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable exception) {
            a.d(exception);
            this.f65752a = exception;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f65753d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f65754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f65755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        e f65756c;

        e(Runnable task, Executor executor) {
            this.f65754a = task;
            this.f65755b = executor;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f65757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, i> f65758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, i> f65759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, e> f65760d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, Object> f65761e;

        f(AtomicReferenceFieldUpdater<i, Thread> waiterThreadUpdater, AtomicReferenceFieldUpdater<i, i> waiterNextUpdater, AtomicReferenceFieldUpdater<a, i> waitersUpdater, AtomicReferenceFieldUpdater<a, e> listenersUpdater, AtomicReferenceFieldUpdater<a, Object> valueUpdater) {
            this.f65757a = waiterThreadUpdater;
            this.f65758b = waiterNextUpdater;
            this.f65759c = waitersUpdater;
            this.f65760d = listenersUpdater;
            this.f65761e = valueUpdater;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a<?> future, e expect, e update) {
            return androidx.concurrent.futures.c.a(this.f65760d, future, expect, update);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a<?> future, Object expect, Object update) {
            return androidx.concurrent.futures.c.a(this.f65761e, future, expect, update);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a<?> future, i expect, i update) {
            return androidx.concurrent.futures.c.a(this.f65759c, future, expect, update);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i waiter, i newValue) {
            this.f65758b.lazySet(waiter, newValue);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i waiter, Thread newValue) {
            this.f65757a.lazySet(waiter, newValue);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<V> f65762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final t1<? extends V> f65763b;

        g(a<V> owner, t1<? extends V> future) {
            this.f65762a = owner;
            this.f65763b = future;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f65762a.f65744a != this) {
                return;
            }
            if (a.f65742g.b(this.f65762a, this, a.i(this.f65763b))) {
                a.f(this.f65762a);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class h extends b {
        h() {
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a<?> future, e expect, e update) {
            synchronized (future) {
                try {
                    if (future.f65745b != expect) {
                        return false;
                    }
                    future.f65745b = update;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a<?> future, Object expect, Object update) {
            synchronized (future) {
                try {
                    if (future.f65744a != expect) {
                        return false;
                    }
                    future.f65744a = update;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a<?> future, i expect, i update) {
            synchronized (future) {
                try {
                    if (future.f65746c != expect) {
                        return false;
                    }
                    future.f65746c = update;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i waiter, i newValue) {
            waiter.f65766b = newValue;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i waiter, Thread newValue) {
            waiter.f65765a = newValue;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i f65764c = new i();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        volatile Thread f65765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        volatile i f65766b;

        i(boolean unused) {
        }

        void a(i next) {
            a.f65742g.d(this, next);
        }

        void b() {
            Thread thread = this.f65765a;
            if (thread != null) {
                this.f65765a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            a.f65742g.e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, i.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            hVar = new h();
        }
        f65742g = hVar;
        if (th != null) {
            f65740e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f65743h = new Object();
    }

    protected a() {
    }

    private void a(StringBuilder builder) {
        try {
            Object objJ = j(this);
            builder.append("SUCCESS, result=[");
            builder.append(s(objJ));
            builder.append("]");
        } catch (CancellationException unused) {
            builder.append("CANCELLED");
        } catch (RuntimeException e10) {
            builder.append("UNKNOWN, cause=[");
            builder.append(e10.getClass());
            builder.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            builder.append("FAILURE, cause=[");
            builder.append(e11.getCause());
            builder.append("]");
        }
    }

    private static CancellationException c(@q0 String message, @q0 Throwable cause) {
        CancellationException cancellationException = new CancellationException(message);
        cancellationException.initCause(cause);
        return cancellationException;
    }

    @o0
    static <T> T d(@q0 T reference) {
        reference.getClass();
        return reference;
    }

    private e e(e onto) {
        e eVar;
        do {
            eVar = this.f65745b;
        } while (!f65742g.a(this, eVar, e.f65753d));
        e eVar2 = onto;
        e eVar3 = eVar;
        while (eVar3 != null) {
            e eVar4 = eVar3.f65756c;
            eVar3.f65756c = eVar2;
            eVar2 = eVar3;
            eVar3 = eVar4;
        }
        return eVar2;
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
    static void f(a<?> aVar) {
        e eVar = null;
        while (true) {
            aVar.n();
            e eVarE = aVar.e(eVar);
            while (eVarE != null) {
                eVar = eVarE.f65756c;
                Runnable runnable = eVarE.f65754a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f65762a;
                    if (aVar.f65744a == gVar) {
                        if (f65742g.b(aVar, gVar, i(gVar.f65763b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    g(runnable, eVarE.f65755b);
                }
                eVarE = eVar;
            }
            return;
        }
    }

    private static void g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f65740e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V h(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw c("Task was cancelled.", ((c) obj).f65750b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f65752a);
        }
        if (obj == f65743h) {
            return null;
        }
        return obj;
    }

    static Object i(t1<?> future) {
        if (future instanceof a) {
            Object obj = ((a) future).f65744a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            return cVar.f65749a ? cVar.f65750b != null ? new c(false, cVar.f65750b) : c.f65748d : obj;
        }
        boolean zIsCancelled = future.isCancelled();
        if ((!f65739d) && zIsCancelled) {
            return c.f65748d;
        }
        try {
            Object objJ = j(future);
            return objJ == null ? f65743h : objJ;
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + future, e10));
        } catch (ExecutionException e11) {
            return new d(e11.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    private static <V> V j(Future<V> future) throws ExecutionException {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v10;
    }

    private void n() {
        i iVar;
        do {
            iVar = this.f65746c;
        } while (!f65742g.c(this, iVar, i.f65764c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f65766b;
        }
    }

    private void o(i node) {
        node.f65765a = null;
        while (true) {
            i iVar = this.f65746c;
            if (iVar == i.f65764c) {
                return;
            }
            i iVar2 = null;
            while (iVar != null) {
                i iVar3 = iVar.f65766b;
                if (iVar.f65765a != null) {
                    iVar2 = iVar;
                } else if (iVar2 != null) {
                    iVar2.f65766b = iVar3;
                    if (iVar2.f65765a == null) {
                        break;
                    }
                } else if (!f65742g.c(this, iVar, iVar3)) {
                    break;
                }
                iVar = iVar3;
            }
            return;
        }
    }

    private String s(Object o10) {
        return o10 == this ? "this future" : String.valueOf(o10);
    }

    @Override // com.google.common.util.concurrent.t1
    public final void addListener(Runnable listener, Executor executor) {
        listener.getClass();
        executor.getClass();
        e eVar = this.f65745b;
        if (eVar != e.f65753d) {
            e eVar2 = new e(listener, executor);
            do {
                eVar2.f65756c = eVar;
                if (f65742g.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f65745b;
                }
            } while (eVar != e.f65753d);
        }
        g(listener, executor);
    }

    protected void b() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0053, code lost:
    
        return true;
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean cancel(boolean mayInterruptIfRunning) {
        Object obj = this.f65744a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        c cVar = f65739d ? new c(mayInterruptIfRunning, new CancellationException("Future.cancel() was called.")) : mayInterruptIfRunning ? c.f65747c : c.f65748d;
        a<V> aVar = this;
        boolean z10 = false;
        while (true) {
            if (f65742g.b(aVar, obj, cVar)) {
                f(aVar);
                if (!(obj instanceof g)) {
                    break;
                }
                t1<? extends V> t1Var = ((g) obj).f65763b;
                if (!(t1Var instanceof a)) {
                    t1Var.cancel(mayInterruptIfRunning);
                    break;
                }
                aVar = (a) t1Var;
                obj = aVar.f65744a;
                if (!(obj == null) && !(obj instanceof g)) {
                    break;
                }
                z10 = true;
            } else {
                obj = aVar.f65744a;
                if (!(obj instanceof g)) {
                    return z10;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final V get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = unit.toNanos(timeout);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f65744a;
        if ((obj != null) && (!(obj instanceof g))) {
            return h(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f65746c;
            if (iVar != i.f65764c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f65742g.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                o(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f65744a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        o(iVar2);
                    } else {
                        iVar = this.f65746c;
                    }
                } while (iVar != i.f65764c);
            }
            return h(this.f65744a);
        }
        while (nanos > 0) {
            Object obj3 = this.f65744a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return h(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = unit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbA = p0.a("Waited ", timeout, " ");
        sbA.append(unit.toString().toLowerCase(locale));
        String string3 = sbA.toString();
        if (nanos + 1000 < 0) {
            String strA = k.a(string3, " (plus ");
            long j10 = -nanos;
            long jConvert = unit.convert(j10, TimeUnit.NANOSECONDS);
            long nanos2 = j10 - unit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strA2 = strA + jConvert + " " + lowerCase;
                if (z10) {
                    strA2 = k.a(strA2, ",");
                }
                strA = k.a(strA2, " ");
            }
            if (z10) {
                strA = strA + nanos2 + " nanoseconds ";
            }
            string3 = k.a(strA, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(k.a(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(androidx.camera.core.impl.utils.i.a(string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f65744a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof g)) & (this.f65744a != null);
    }

    protected void k() {
    }

    final void l(@q0 Future<?> related) {
        if ((related != null) && (this.f65744a instanceof c)) {
            related.cancel(t());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @q0
    protected String m() {
        Object obj = this.f65744a;
        if (obj instanceof g) {
            return android.support.v4.media.c.a(new StringBuilder("setFuture=["), s(((g) obj).f65763b), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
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
    protected boolean p(@q0 V v10) {
        if (v10 == null) {
            v10 = (V) f65743h;
        }
        if (!f65742g.b(this, null, v10)) {
            return false;
        }
        f(this);
        return true;
    }

    protected boolean q(Throwable throwable) {
        throwable.getClass();
        if (!f65742g.b(this, null, new d(throwable))) {
            return false;
        }
        f(this);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected boolean r(t1<? extends V> future) {
        d dVar;
        future.getClass();
        Object obj = this.f65744a;
        if (obj != null) {
            if (obj instanceof c) {
                future.cancel(((c) obj).f65749a);
            }
        } else if (future.isDone()) {
            if (f65742g.b(this, null, i(future))) {
                f(this);
                return true;
            }
        } else {
            g gVar = new g(this, future);
            if (f65742g.b(this, null, gVar)) {
                try {
                    future.addListener(gVar, androidx.work.impl.utils.futures.b.INSTANCE);
                    return true;
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f65751b;
                    }
                    f65742g.b(this, gVar, dVar);
                    return true;
                }
            }
            obj = this.f65744a;
            if (obj instanceof c) {
            }
        }
        return false;
    }

    protected final boolean t() {
        Object obj = this.f65744a;
        return (obj instanceof c) && ((c) obj).f65749a;
    }

    public String toString() {
        String strM;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f65744a instanceof c) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strM = m();
            } catch (RuntimeException e10) {
                strM = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strM != null && !strM.isEmpty()) {
                androidx.concurrent.futures.a.a(sb2, "PENDING, info=[", strM, "]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f65744a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return h(obj2);
            }
            i iVar = this.f65746c;
            if (iVar != i.f65764c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f65742g.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f65744a;
                            } else {
                                o(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return h(obj);
                    }
                    iVar = this.f65746c;
                } while (iVar != i.f65764c);
            }
            return h(this.f65744a);
        }
        throw new InterruptedException();
    }
}