package com.google.common.util.concurrent;

import f7.h;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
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
import sun.misc.Unsafe;

/* JADX INFO: compiled from: AbstractFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@f7.h(h.a.FULL)
@o0
@com.google.common.annotations.b(emulated = true)
public abstract class f<V> extends com.google.common.util.concurrent.internal.a implements t1<V> {
    private static final b ATOMIC_HELPER;
    static final boolean GENERATE_CANCELLATION_CAUSES;
    private static final Object NULL;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    static final s1 log;

    @tb.a
    private volatile e listeners;

    @tb.a
    private volatile Object value;

    @tb.a
    private volatile l waiters;

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static abstract class b {
        private b() {
        }

        abstract boolean a(f<?> future, @tb.a e expect, e update);

        abstract boolean b(f<?> future, @tb.a Object expect, Object update);

        abstract boolean c(f<?> future, @tb.a l expect, @tb.a l update);

        abstract e d(f<?> future, e update);

        abstract l e(f<?> future, l update);

        abstract void f(l waiter, @tb.a l newValue);

        abstract void g(l waiter, Thread newValue);

        b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        static final c f84834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        static final c f84835d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f84836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        final Throwable f84837b;

        static {
            if (f.GENERATE_CANCELLATION_CAUSES) {
                f84835d = null;
                f84834c = null;
            } else {
                f84835d = new c(false, null);
                f84834c = new c(true, null);
            }
        }

        c(boolean wasInterrupted, @tb.a Throwable cause) {
            this.f84836a = wasInterrupted;
            this.f84837b = cause;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f84838b = new d(new a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f84839a;

        /* JADX INFO: compiled from: AbstractFuture.java */
        class a extends Throwable {
            a(String message) {
                super(message);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable exception) {
            exception.getClass();
            this.f84839a = exception;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class C0903f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<l, Thread> f84844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<l, l> f84845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<? super f<?>, l> f84846c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<? super f<?>, e> f84847d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<? super f<?>, Object> f84848e;

        C0903f(AtomicReferenceFieldUpdater<l, Thread> waiterThreadUpdater, AtomicReferenceFieldUpdater<l, l> waiterNextUpdater, AtomicReferenceFieldUpdater<? super f<?>, l> waitersUpdater, AtomicReferenceFieldUpdater<? super f<?>, e> listenersUpdater, AtomicReferenceFieldUpdater<? super f<?>, Object> valueUpdater) {
            this.f84844a = waiterThreadUpdater;
            this.f84845b = waiterNextUpdater;
            this.f84846c = waitersUpdater;
            this.f84847d = listenersUpdater;
            this.f84848e = valueUpdater;
        }

        @Override // com.google.common.util.concurrent.f.b
        boolean a(f<?> future, @tb.a e expect, e update) {
            return androidx.concurrent.futures.c.a(this.f84847d, future, expect, update);
        }

        @Override // com.google.common.util.concurrent.f.b
        boolean b(f<?> future, @tb.a Object expect, Object update) {
            return androidx.concurrent.futures.c.a(this.f84848e, future, expect, update);
        }

        @Override // com.google.common.util.concurrent.f.b
        boolean c(f<?> future, @tb.a l expect, @tb.a l update) {
            return androidx.concurrent.futures.c.a(this.f84846c, future, expect, update);
        }

        @Override // com.google.common.util.concurrent.f.b
        e d(f<?> future, e update) {
            return this.f84847d.getAndSet(future, update);
        }

        @Override // com.google.common.util.concurrent.f.b
        l e(f<?> future, l update) {
            return this.f84846c.getAndSet(future, update);
        }

        @Override // com.google.common.util.concurrent.f.b
        void f(l waiter, @tb.a l newValue) {
            this.f84845b.lazySet(waiter, newValue);
        }

        @Override // com.google.common.util.concurrent.f.b
        void g(l waiter, Thread newValue) {
            this.f84844a.lazySet(waiter, newValue);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f<V> f84849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final t1<? extends V> f84850b;

        g(f<V> owner, t1<? extends V> future) {
            this.f84849a = owner;
            this.f84850b = future;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((f) this.f84849a).value != this) {
                return;
            }
            if (f.ATOMIC_HELPER.b(this.f84849a, this, f.getFutureValue(this.f84850b))) {
                f.complete(this.f84849a, false);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class h extends b {
        private h() {
        }

        @Override // com.google.common.util.concurrent.f.b
        boolean a(f<?> future, @tb.a e expect, e update) {
            synchronized (future) {
                try {
                    if (((f) future).listeners != expect) {
                        return false;
                    }
                    ((f) future).listeners = update;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.f.b
        boolean b(f<?> future, @tb.a Object expect, Object update) {
            synchronized (future) {
                try {
                    if (((f) future).value != expect) {
                        return false;
                    }
                    ((f) future).value = update;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.f.b
        boolean c(f<?> future, @tb.a l expect, @tb.a l update) {
            synchronized (future) {
                try {
                    if (((f) future).waiters != expect) {
                        return false;
                    }
                    ((f) future).waiters = update;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.f.b
        e d(f<?> future, e update) {
            e eVar;
            synchronized (future) {
                try {
                    eVar = ((f) future).listeners;
                    if (eVar != update) {
                        ((f) future).listeners = update;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return eVar;
        }

        @Override // com.google.common.util.concurrent.f.b
        l e(f<?> future, l update) {
            l lVar;
            synchronized (future) {
                try {
                    lVar = ((f) future).waiters;
                    if (lVar != update) {
                        ((f) future).waiters = update;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lVar;
        }

        @Override // com.google.common.util.concurrent.f.b
        void f(l waiter, @tb.a l newValue) {
            waiter.f84859b = newValue;
        }

        @Override // com.google.common.util.concurrent.f.b
        void g(l waiter, Thread newValue) {
            waiter.f84858a = newValue;
        }

        h(a aVar) {
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    interface i<V> extends t1<V> {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: AbstractFuture.java */
    public static abstract class j<V> extends f<V> implements i<V> {
        j() {
        }

        @Override // com.google.common.util.concurrent.f, com.google.common.util.concurrent.t1
        public void addListener(Runnable listener, Executor executor) {
            super.addListener(listener, executor);
        }

        @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
        @y5.a
        public boolean cancel(boolean mayInterruptIfRunning) {
            return super.cancel(mayInterruptIfRunning);
        }

        @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
        @d2
        @y5.a
        public V get() throws ExecutionException, InterruptedException {
            return (V) super.get();
        }

        @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
        public boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.f, java.util.concurrent.Future
        @d2
        @y5.a
        public final V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) super.get(j10, timeUnit);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class k extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Unsafe f84851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final long f84852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final long f84853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final long f84854d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f84855e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f84856f;

        /* JADX INFO: compiled from: AbstractFuture.java */
        class a implements PrivilegedExceptionAction<Unsafe> {
            a() {
            }

            @Override // java.security.PrivilegedExceptionAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unsafe run() throws Exception {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e10) {
                    throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new a());
            }
            try {
                f84853c = unsafe.objectFieldOffset(f.class.getDeclaredField("waiters"));
                f84852b = unsafe.objectFieldOffset(f.class.getDeclaredField("listeners"));
                f84854d = unsafe.objectFieldOffset(f.class.getDeclaredField("value"));
                f84855e = unsafe.objectFieldOffset(l.class.getDeclaredField("a"));
                f84856f = unsafe.objectFieldOffset(l.class.getDeclaredField("b"));
                f84851a = unsafe;
            } catch (NoSuchFieldException e11) {
                throw new RuntimeException(e11);
            }
        }

        private k() {
        }

        @Override // com.google.common.util.concurrent.f.b
        boolean a(f<?> future, @tb.a e expect, e update) {
            return com.google.common.util.concurrent.g.a(f84851a, future, f84852b, expect, update);
        }

        @Override // com.google.common.util.concurrent.f.b
        boolean b(f<?> future, @tb.a Object expect, Object update) {
            return com.google.common.util.concurrent.g.a(f84851a, future, f84854d, expect, update);
        }

        @Override // com.google.common.util.concurrent.f.b
        boolean c(f<?> future, @tb.a l expect, @tb.a l update) {
            return com.google.common.util.concurrent.g.a(f84851a, future, f84853c, expect, update);
        }

        @Override // com.google.common.util.concurrent.f.b
        e d(f<?> future, e update) {
            e eVar;
            do {
                eVar = ((f) future).listeners;
                if (update == eVar) {
                    break;
                }
            } while (!a(future, eVar, update));
            return eVar;
        }

        @Override // com.google.common.util.concurrent.f.b
        l e(f<?> future, l update) {
            l lVar;
            do {
                lVar = ((f) future).waiters;
                if (update == lVar) {
                    break;
                }
            } while (!c(future, lVar, update));
            return lVar;
        }

        @Override // com.google.common.util.concurrent.f.b
        void f(l waiter, @tb.a l newValue) {
            f84851a.putObject(waiter, f84856f, newValue);
        }

        @Override // com.google.common.util.concurrent.f.b
        void g(l waiter, Thread newValue) {
            f84851a.putObject(waiter, f84855e, newValue);
        }

        k(a aVar) {
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final l f84857c = new l();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        volatile Thread f84858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        volatile l f84859b;

        l(boolean unused) {
        }

        void a(@tb.a l next) {
            f.ATOMIC_HELPER.f(this, next);
        }

        void b() {
            Thread thread = this.f84858a;
            if (thread != null) {
                this.f84858a = null;
                LockSupport.unpark(thread);
            }
        }

        l() {
            f.ATOMIC_HELPER.g(this, Thread.currentThread());
        }
    }

    static {
        boolean z10;
        Throwable th;
        b hVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        GENERATE_CANCELLATION_CAUSES = z10;
        log = new s1(f.class);
        Throwable th2 = null;
        try {
            hVar = new k();
            th = null;
        } catch (Error | Exception e10) {
            th = e10;
            try {
                hVar = new C0903f(AtomicReferenceFieldUpdater.newUpdater(l.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(l.class, l.class, "b"), AtomicReferenceFieldUpdater.newUpdater(f.class, l.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(f.class, e.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "value"));
            } catch (Error | Exception e11) {
                th2 = e11;
                hVar = new h();
            }
        }
        ATOMIC_HELPER = hVar;
        if (th2 != null) {
            s1 s1Var = log;
            Logger loggerA = s1Var.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", th);
            s1Var.a().log(level, "SafeAtomicHelper is broken!", th2);
        }
        NULL = new Object();
    }

    protected f() {
    }

    private void addDoneString(StringBuilder builder) {
        try {
            Object uninterruptibly = getUninterruptibly(this);
            builder.append("SUCCESS, result=[");
            appendResultObject(builder, uninterruptibly);
            builder.append("]");
        } catch (CancellationException unused) {
            builder.append("CANCELLED");
        } catch (ExecutionException e10) {
            builder.append("FAILURE, cause=[");
            builder.append(e10.getCause());
            builder.append("]");
        } catch (Exception e11) {
            builder.append("UNKNOWN, cause=[");
            builder.append(e11.getClass());
            builder.append(" thrown from get()]");
        }
    }

    private void addPendingString(StringBuilder builder) {
        String strC;
        int length = builder.length();
        builder.append("PENDING");
        Object obj = this.value;
        if (obj instanceof g) {
            builder.append(", setFuture=[");
            appendUserObject(builder, ((g) obj).f84850b);
            builder.append("]");
        } else {
            try {
                strC = com.google.common.base.r0.c(pendingToString());
            } catch (Exception | StackOverflowError e10) {
                strC = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strC != null) {
                androidx.concurrent.futures.a.a(builder, ", info=[", strC, "]");
            }
        }
        if (isDone()) {
            builder.delete(length, builder.length());
            addDoneString(builder);
        }
    }

    private void appendResultObject(StringBuilder builder, @tb.a Object o10) {
        if (o10 == null) {
            builder.append("null");
        } else {
            if (o10 == this) {
                builder.append("this future");
                return;
            }
            builder.append(o10.getClass().getName());
            builder.append("@");
            builder.append(Integer.toHexString(System.identityHashCode(o10)));
        }
    }

    private void appendUserObject(StringBuilder builder, @tb.a Object o10) {
        try {
            if (o10 == this) {
                builder.append("this future");
            } else {
                builder.append(o10);
            }
        } catch (Exception e10) {
            e = e10;
            builder.append("Exception thrown from implementation: ");
            builder.append(e.getClass());
        } catch (StackOverflowError e11) {
            e = e11;
            builder.append("Exception thrown from implementation: ");
            builder.append(e.getClass());
        }
    }

    private static CancellationException cancellationExceptionWithCause(String message, @tb.a Throwable cause) {
        CancellationException cancellationException = new CancellationException(message);
        cancellationException.initCause(cause);
        return cancellationException;
    }

    @tb.a
    private e clearListeners(@tb.a e onto) {
        e eVar = onto;
        e eVarD = ATOMIC_HELPER.d(this, e.f84840d);
        while (eVarD != null) {
            e eVar2 = eVarD.f84843c;
            eVarD.f84843c = eVar;
            eVar = eVarD;
            eVarD = eVar2;
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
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
    public static void complete(f<?> fVar, boolean z10) {
        e eVar = null;
        while (true) {
            fVar.releaseWaiters();
            if (z10) {
                fVar.interruptTask();
                z10 = false;
            }
            fVar.afterDone();
            e eVarClearListeners = fVar.clearListeners(eVar);
            while (eVarClearListeners != null) {
                eVar = eVarClearListeners.f84843c;
                Runnable runnable = eVarClearListeners.f84841a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof g) {
                    g gVar = (g) runnable2;
                    fVar = gVar.f84849a;
                    if (((f) fVar).value == gVar) {
                        if (ATOMIC_HELPER.b(fVar, gVar, getFutureValue(gVar.f84850b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = eVarClearListeners.f84842b;
                    Objects.requireNonNull(executor);
                    executeListener(runnable2, executor);
                }
                eVarClearListeners = eVar;
            }
            return;
        }
    }

    private static void executeListener(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            log.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @d2
    private V getDoneValue(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw cancellationExceptionWithCause("Task was cancelled.", ((c) obj).f84837b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f84839a);
        }
        if (obj == NULL) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object getFutureValue(t1<?> future) {
        Throwable thA;
        if (future instanceof i) {
            Object cVar = ((f) future).value;
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                if (cVar2.f84836a) {
                    cVar = cVar2.f84837b != null ? new c(false, cVar2.f84837b) : c.f84835d;
                }
            }
            Objects.requireNonNull(cVar);
            return cVar;
        }
        if ((future instanceof com.google.common.util.concurrent.internal.a) && (thA = com.google.common.util.concurrent.internal.b.a((com.google.common.util.concurrent.internal.a) future)) != null) {
            return new d(thA);
        }
        boolean zIsCancelled = future.isCancelled();
        if ((!GENERATE_CANCELLATION_CAUSES) && zIsCancelled) {
            c cVar3 = c.f84835d;
            Objects.requireNonNull(cVar3);
            return cVar3;
        }
        try {
            Object uninterruptibly = getUninterruptibly(future);
            if (!zIsCancelled) {
                return uninterruptibly == null ? NULL : uninterruptibly;
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + future));
        } catch (Error | Exception e10) {
            return new d(e10);
        } catch (CancellationException e11) {
            if (zIsCancelled) {
                return new c(false, e11);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + future, e11));
        } catch (ExecutionException e12) {
            if (!zIsCancelled) {
                return new d(e12.getCause());
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + future, e12));
        }
    }

    @d2
    private static <V> V getUninterruptibly(Future<V> future) throws ExecutionException {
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

    private void releaseWaiters() {
        for (l lVarE = ATOMIC_HELPER.e(this, l.f84857c); lVarE != null; lVarE = lVarE.f84859b) {
            lVarE.b();
        }
    }

    private void removeWaiter(l node) {
        node.f84858a = null;
        while (true) {
            l lVar = this.waiters;
            if (lVar == l.f84857c) {
                return;
            }
            l lVar2 = null;
            while (lVar != null) {
                l lVar3 = lVar.f84859b;
                if (lVar.f84858a != null) {
                    lVar2 = lVar;
                } else if (lVar2 != null) {
                    lVar2.f84859b = lVar3;
                    if (lVar2.f84858a == null) {
                        break;
                    }
                } else if (!ATOMIC_HELPER.c(this, lVar, lVar3)) {
                    break;
                }
                lVar = lVar3;
            }
            return;
        }
    }

    @Override // com.google.common.util.concurrent.t1
    public void addListener(Runnable listener, Executor executor) {
        e eVar;
        com.google.common.base.j0.F(listener, "Runnable was null.");
        com.google.common.base.j0.F(executor, "Executor was null.");
        if (!isDone() && (eVar = this.listeners) != e.f84840d) {
            e eVar2 = new e(listener, executor);
            do {
                eVar2.f84843c = eVar;
                if (ATOMIC_HELPER.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.listeners;
                }
            } while (eVar != e.f84840d);
        }
        executeListener(listener, executor);
    }

    @y5.g
    protected void afterDone() {
    }

    @Override // java.util.concurrent.Future
    @y5.a
    public boolean cancel(boolean mayInterruptIfRunning) {
        c cVar;
        Object obj = this.value;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (GENERATE_CANCELLATION_CAUSES) {
            cVar = new c(mayInterruptIfRunning, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = mayInterruptIfRunning ? c.f84834c : c.f84835d;
            Objects.requireNonNull(cVar);
        }
        f<V> fVar = this;
        boolean z10 = false;
        while (true) {
            if (ATOMIC_HELPER.b(fVar, obj, cVar)) {
                complete(fVar, mayInterruptIfRunning);
                if (!(obj instanceof g)) {
                    break;
                }
                t1<? extends V> t1Var = ((g) obj).f84850b;
                if (!(t1Var instanceof i)) {
                    t1Var.cancel(mayInterruptIfRunning);
                    break;
                }
                fVar = (f) t1Var;
                obj = fVar.value;
                if (!(obj == null) && !(obj instanceof g)) {
                    break;
                }
                z10 = true;
            } else {
                obj = fVar.value;
                if (!(obj instanceof g)) {
                    return z10;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    @d2
    @y5.a
    public V get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = unit.toNanos(timeout);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.value;
        if ((obj != null) && (!(obj instanceof g))) {
            return getDoneValue(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            l lVar = this.waiters;
            if (lVar != l.f84857c) {
                l lVar2 = new l();
                do {
                    lVar2.a(lVar);
                    if (ATOMIC_HELPER.c(this, lVar, lVar2)) {
                        do {
                            c2.a(this, nanos);
                            if (Thread.interrupted()) {
                                removeWaiter(lVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.value;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return getDoneValue(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        removeWaiter(lVar2);
                    } else {
                        lVar = this.waiters;
                    }
                } while (lVar != l.f84857c);
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return getDoneValue(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.value;
            if ((obj4 != null) && (!(obj4 instanceof g))) {
                return getDoneValue(obj4);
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
        StringBuilder sbA = androidx.compose.runtime.snapshots.p0.a("Waited ", timeout, " ");
        sbA.append(unit.toString().toLowerCase(locale));
        String string3 = sbA.toString();
        if (nanos + 1000 < 0) {
            String strA = androidx.camera.core.k.a(string3, " (plus ");
            long j10 = -nanos;
            long jConvert = unit.convert(j10, TimeUnit.NANOSECONDS);
            long nanos2 = j10 - unit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strA2 = strA + jConvert + " " + lowerCase;
                if (z10) {
                    strA2 = androidx.camera.core.k.a(strA2, ",");
                }
                strA = androidx.camera.core.k.a(strA2, " ");
            }
            if (z10) {
                strA = strA + nanos2 + " nanoseconds ";
            }
            string3 = androidx.camera.core.k.a(strA, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(androidx.camera.core.k.a(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(androidx.camera.core.impl.utils.i.a(string3, " for ", string));
    }

    protected void interruptTask() {
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.value instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r0 instanceof g)) & (this.value != null);
    }

    final void maybePropagateCancellationTo(@tb.a Future<?> related) {
        if ((related != null) && isCancelled()) {
            related.cancel(wasInterrupted());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @tb.a
    protected String pendingToString() {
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
    @y5.a
    protected boolean set(@d2 V v10) {
        if (v10 == null) {
            v10 = (V) NULL;
        }
        if (!ATOMIC_HELPER.b(this, null, v10)) {
            return false;
        }
        complete(this, false);
        return true;
    }

    @y5.a
    protected boolean setException(Throwable throwable) {
        throwable.getClass();
        if (!ATOMIC_HELPER.b(this, null, new d(throwable))) {
            return false;
        }
        complete(this, false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    @y5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected boolean setFuture(t1<? extends V> future) {
        d dVar;
        future.getClass();
        Object obj = this.value;
        if (obj != null) {
            if (obj instanceof c) {
                future.cancel(((c) obj).f84836a);
            }
        } else if (future.isDone()) {
            if (ATOMIC_HELPER.b(this, null, getFutureValue(future))) {
                complete(this, false);
                return true;
            }
        } else {
            g gVar = new g(this, future);
            if (ATOMIC_HELPER.b(this, null, gVar)) {
                try {
                    future.addListener(gVar, m0.INSTANCE);
                    return true;
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Error | Exception unused) {
                        dVar = d.f84838b;
                    }
                    ATOMIC_HELPER.b(this, gVar, dVar);
                    return true;
                }
            }
            obj = this.value;
            if (obj instanceof c) {
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            addDoneString(sb2);
        } else {
            addPendingString(sb2);
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // com.google.common.util.concurrent.internal.a
    @tb.a
    protected final Throwable tryInternalFastPathGetFailure() {
        if (!(this instanceof i)) {
            return null;
        }
        Object obj = this.value;
        if (obj instanceof d) {
            return ((d) obj).f84839a;
        }
        return null;
    }

    protected final boolean wasInterrupted() {
        Object obj = this.value;
        return (obj instanceof c) && ((c) obj).f84836a;
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f84840d = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        final Runnable f84841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        final Executor f84842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        e f84843c;

        e(Runnable task, Executor executor) {
            this.f84841a = task;
            this.f84842b = executor;
        }

        e() {
            this.f84841a = null;
            this.f84842b = null;
        }
    }

    @Override // java.util.concurrent.Future
    @d2
    @y5.a
    public V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return getDoneValue(obj2);
            }
            l lVar = this.waiters;
            if (lVar != l.f84857c) {
                l lVar2 = new l();
                do {
                    lVar2.a(lVar);
                    if (ATOMIC_HELPER.c(this, lVar, lVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                removeWaiter(lVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return getDoneValue(obj);
                    }
                    lVar = this.waiters;
                } while (lVar != l.f84857c);
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return getDoneValue(obj3);
        }
        throw new InterruptedException();
    }
}