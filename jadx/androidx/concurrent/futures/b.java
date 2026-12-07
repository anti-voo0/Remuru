package androidx.concurrent.futures;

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

/* JADX INFO: compiled from: AbstractResolvableFuture.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public abstract class b<V> implements t1<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f37566d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f37567e = Logger.getLogger(b.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f37568f = 1000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final AbstractC0295b f37569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f37570h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    volatile Object f37571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    volatile e f37572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    volatile i f37573c;

    /* JADX INFO: renamed from: androidx.concurrent.futures.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static abstract class AbstractC0295b {
        private AbstractC0295b() {
        }

        abstract boolean a(b<?> bVar, e eVar, e eVar2);

        abstract boolean b(b<?> bVar, Object obj, Object obj2);

        abstract boolean c(b<?> bVar, i iVar, i iVar2);

        abstract void d(i iVar, i iVar2);

        abstract void e(i iVar, Thread thread);

        AbstractC0295b(a aVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f37574c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f37575d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f37576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        final Throwable f37577b;

        static {
            if (b.f37566d) {
                f37575d = null;
                f37574c = null;
            } else {
                f37575d = new c(false, null);
                f37574c = new c(true, null);
            }
        }

        c(boolean z10, @q0 Throwable th) {
            this.f37576a = z10;
            this.f37577b = th;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f37578b = new d(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f37579a;

        /* JADX INFO: compiled from: AbstractResolvableFuture.java */
        class a extends Throwable {
            a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            b.d(th);
            this.f37579a = th;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f37580d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f37581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f37582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        e f37583c;

        e(Runnable runnable, Executor executor) {
            this.f37581a = runnable;
            this.f37582b = executor;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class f extends AbstractC0295b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f37584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, i> f37585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<b, i> f37586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<b, e> f37587d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<b, Object> f37588e;

        f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<b, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<b, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<b, Object> atomicReferenceFieldUpdater5) {
            this.f37584a = atomicReferenceFieldUpdater;
            this.f37585b = atomicReferenceFieldUpdater2;
            this.f37586c = atomicReferenceFieldUpdater3;
            this.f37587d = atomicReferenceFieldUpdater4;
            this.f37588e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.b.AbstractC0295b
        boolean a(b<?> bVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.c.a(this.f37587d, bVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.b.AbstractC0295b
        boolean b(b<?> bVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.c.a(this.f37588e, bVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.b.AbstractC0295b
        boolean c(b<?> bVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.c.a(this.f37586c, bVar, iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.b.AbstractC0295b
        void d(i iVar, i iVar2) {
            this.f37585b.lazySet(iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.b.AbstractC0295b
        void e(i iVar, Thread thread) {
            this.f37584a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<V> f37589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final t1<? extends V> f37590b;

        g(b<V> bVar, t1<? extends V> t1Var) {
            this.f37589a = bVar;
            this.f37590b = t1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f37589a.f37571a != this) {
                return;
            }
            if (b.f37569g.b(this.f37589a, this, b.i(this.f37590b))) {
                b.f(this.f37589a);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class h extends AbstractC0295b {
        h() {
        }

        @Override // androidx.concurrent.futures.b.AbstractC0295b
        boolean a(b<?> bVar, e eVar, e eVar2) {
            synchronized (bVar) {
                try {
                    if (bVar.f37572b != eVar) {
                        return false;
                    }
                    bVar.f37572b = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.b.AbstractC0295b
        boolean b(b<?> bVar, Object obj, Object obj2) {
            synchronized (bVar) {
                try {
                    if (bVar.f37571a != obj) {
                        return false;
                    }
                    bVar.f37571a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.b.AbstractC0295b
        boolean c(b<?> bVar, i iVar, i iVar2) {
            synchronized (bVar) {
                try {
                    if (bVar.f37573c != iVar) {
                        return false;
                    }
                    bVar.f37573c = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.b.AbstractC0295b
        void d(i iVar, i iVar2) {
            iVar.f37593b = iVar2;
        }

        @Override // androidx.concurrent.futures.b.AbstractC0295b
        void e(i iVar, Thread thread) {
            iVar.f37592a = thread;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i f37591c = new i();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        volatile Thread f37592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        volatile i f37593b;

        i(boolean z10) {
        }

        void a(i iVar) {
            b.f37569g.d(this, iVar);
        }

        void b() {
            Thread thread = this.f37592a;
            if (thread != null) {
                this.f37592a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            b.f37569g.e(this, Thread.currentThread());
        }
    }

    static {
        AbstractC0295b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(b.class, i.class, "c"), AtomicReferenceFieldUpdater.newUpdater(b.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            hVar = new h();
        }
        f37569g = hVar;
        if (th != null) {
            f37567e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f37570h = new Object();
    }

    protected b() {
    }

    private void a(StringBuilder sb2) {
        try {
            Object objJ = j(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(s(objJ));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    private static CancellationException c(@q0 String str, @q0 Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    @o0
    static <T> T d(@q0 T t10) {
        t10.getClass();
        return t10;
    }

    private e e(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f37572b;
        } while (!f37569g.a(this, eVar2, e.f37580d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f37583c;
            eVar4.f37583c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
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
    static void f(b<?> bVar) {
        e eVar = null;
        while (true) {
            bVar.n();
            bVar.b();
            e eVarE = bVar.e(eVar);
            while (eVarE != null) {
                eVar = eVarE.f37583c;
                Runnable runnable = eVarE.f37581a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    bVar = gVar.f37589a;
                    if (bVar.f37571a == gVar) {
                        if (f37569g.b(bVar, gVar, i(gVar.f37590b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    g(runnable, eVarE.f37582b);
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
            f37567e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V h(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw c("Task was cancelled.", ((c) obj).f37577b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f37579a);
        }
        if (obj == f37570h) {
            return null;
        }
        return obj;
    }

    static Object i(t1<?> t1Var) {
        if (t1Var instanceof b) {
            Object obj = ((b) t1Var).f37571a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            return cVar.f37576a ? cVar.f37577b != null ? new c(false, cVar.f37577b) : c.f37575d : obj;
        }
        boolean zIsCancelled = t1Var.isCancelled();
        if ((!f37566d) && zIsCancelled) {
            return c.f37575d;
        }
        try {
            Object objJ = j(t1Var);
            return objJ == null ? f37570h : objJ;
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + t1Var, e10));
        } catch (ExecutionException e11) {
            return new d(e11.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    static <V> V j(Future<V> future) throws ExecutionException {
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
            iVar = this.f37573c;
        } while (!f37569g.c(this, iVar, i.f37591c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f37593b;
        }
    }

    private void o(i iVar) {
        iVar.f37592a = null;
        while (true) {
            i iVar2 = this.f37573c;
            if (iVar2 == i.f37591c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f37593b;
                if (iVar2.f37592a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f37593b = iVar4;
                    if (iVar3.f37592a == null) {
                        break;
                    }
                } else if (!f37569g.c(this, iVar2, iVar4)) {
                    break;
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String s(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.t1
    public final void addListener(Runnable runnable, Executor executor) {
        runnable.getClass();
        executor.getClass();
        e eVar = this.f37572b;
        if (eVar != e.f37580d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f37583c = eVar;
                if (f37569g.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f37572b;
                }
            } while (eVar != e.f37580d);
        }
        g(runnable, executor);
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
    public final boolean cancel(boolean z10) {
        Object obj = this.f37571a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        c cVar = f37566d ? new c(z10, new CancellationException("Future.cancel() was called.")) : z10 ? c.f37574c : c.f37575d;
        b<V> bVar = this;
        boolean z11 = false;
        while (true) {
            if (f37569g.b(bVar, obj, cVar)) {
                f(bVar);
                if (!(obj instanceof g)) {
                    break;
                }
                t1<? extends V> t1Var = ((g) obj).f37590b;
                if (!(t1Var instanceof b)) {
                    t1Var.cancel(z10);
                    break;
                }
                bVar = (b) t1Var;
                obj = bVar.f37571a;
                if (!(obj == null) && !(obj instanceof g)) {
                    break;
                }
                z11 = true;
            } else {
                obj = bVar.f37571a;
                if (!(obj instanceof g)) {
                    return z11;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f37571a;
        if ((obj != null) && (!(obj instanceof g))) {
            return h(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f37573c;
            if (iVar != i.f37591c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f37569g.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                o(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f37571a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        o(iVar2);
                    } else {
                        iVar = this.f37573c;
                    }
                } while (iVar != i.f37591c);
            }
            return h(this.f37571a);
        }
        while (nanos > 0) {
            Object obj3 = this.f37571a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return h(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbA = p0.a("Waited ", j10, " ");
        sbA.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbA.toString();
        if (nanos + 1000 < 0) {
            String strA = k.a(string3, " (plus ");
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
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
        return this.f37571a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof g)) & (this.f37571a != null);
    }

    protected void k() {
    }

    final void l(@q0 Future<?> future) {
        if ((future != null) && (this.f37571a instanceof c)) {
            future.cancel(t());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @q0
    protected String m() {
        Object obj = this.f37571a;
        if (obj instanceof g) {
            return android.support.v4.media.c.a(new StringBuilder("setFuture=["), s(((g) obj).f37590b), "]");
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
            v10 = (V) f37570h;
        }
        if (!f37569g.b(this, null, v10)) {
            return false;
        }
        f(this);
        return true;
    }

    protected boolean q(Throwable th) {
        th.getClass();
        if (!f37569g.b(this, null, new d(th))) {
            return false;
        }
        f(this);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected boolean r(t1<? extends V> t1Var) {
        d dVar;
        t1Var.getClass();
        Object obj = this.f37571a;
        if (obj != null) {
            if (obj instanceof c) {
                t1Var.cancel(((c) obj).f37576a);
            }
        } else if (t1Var.isDone()) {
            if (f37569g.b(this, null, i(t1Var))) {
                f(this);
                return true;
            }
        } else {
            g gVar = new g(this, t1Var);
            if (f37569g.b(this, null, gVar)) {
                try {
                    t1Var.addListener(gVar, androidx.concurrent.futures.e.INSTANCE);
                    return true;
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f37578b;
                    }
                    f37569g.b(this, gVar, dVar);
                    return true;
                }
            }
            obj = this.f37571a;
            if (obj instanceof c) {
            }
        }
        return false;
    }

    protected final boolean t() {
        Object obj = this.f37571a;
        return (obj instanceof c) && ((c) obj).f37576a;
    }

    public String toString() {
        String strM;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f37571a instanceof c) {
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
            Object obj2 = this.f37571a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return h(obj2);
            }
            i iVar = this.f37573c;
            if (iVar != i.f37591c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f37569g.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f37571a;
                            } else {
                                o(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return h(obj);
                    }
                    iVar = this.f37573c;
                } while (iVar != i.f37591c);
            }
            return h(this.f37571a);
        }
        throw new InterruptedException();
    }
}