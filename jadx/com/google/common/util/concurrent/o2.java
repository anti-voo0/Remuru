package com.google.common.util.concurrent;

import com.google.common.collect.w8;
import com.google.common.util.concurrent.o2;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: SimpleTimeLimiter.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public final class o2 implements z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f85045a;

    /* JADX INFO: compiled from: SimpleTimeLimiter.java */
    class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f85046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f85047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TimeUnit f85048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Set f85049d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ o2 f85050e;

        a(final o2 this$0, final Object val$target, final long val$timeoutDuration, final TimeUnit val$timeoutUnit, final Set val$interruptibleMethods) {
            this.f85046a = val$target;
            this.f85047b = val$timeoutDuration;
            this.f85048c = val$timeoutUnit;
            this.f85049d = val$interruptibleMethods;
            this.f85050e = this$0;
        }

        public static /* synthetic */ Object a(Method method, Object obj, Object[] objArr) throws Exception {
            try {
                return method.invoke(obj, objArr);
            } catch (InvocationTargetException e10) {
                o2.g(e10, false);
                throw null;
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        @tb.a
        public Object invoke(Object obj, final Method method, @tb.a final Object[] args) throws Throwable {
            final Object obj2 = this.f85046a;
            return this.f85050e.h(new Callable() { // from class: com.google.common.util.concurrent.n2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return o2.a.a(method, obj2, args);
                }
            }, this.f85047b, this.f85048c, this.f85049d.contains(method));
        }
    }

    private o2(ExecutorService executor) {
        executor.getClass();
        this.f85045a = executor;
    }

    static /* synthetic */ Exception g(Exception exc, boolean z10) throws Exception {
        n(exc, z10);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @d2
    public <T> T h(Callable<T> callable, long j10, TimeUnit timeUnit, boolean z10) throws Exception {
        callable.getClass();
        timeUnit.getClass();
        i(j10);
        Future<T> futureSubmit = this.f85045a.submit(callable);
        try {
            return z10 ? futureSubmit.get(j10, timeUnit) : (T) d3.g(futureSubmit, j10, timeUnit);
        } catch (InterruptedException e10) {
            futureSubmit.cancel(true);
            throw e10;
        } catch (ExecutionException e11) {
            n(e11, true);
            throw null;
        } catch (TimeoutException e12) {
            futureSubmit.cancel(true);
            throw new UncheckedTimeoutException(e12);
        }
    }

    private static void i(long timeoutDuration) {
        com.google.common.base.j0.p(timeoutDuration > 0, "timeout must be positive: %s", timeoutDuration);
    }

    public static o2 j(ExecutorService executor) {
        return new o2(executor);
    }

    private static boolean k(Method method) {
        for (Class<?> cls : method.getExceptionTypes()) {
            if (cls == InterruptedException.class) {
                return true;
            }
        }
        return false;
    }

    private static Set<Method> l(Class<?> interfaceType) {
        HashSet hashSet = new HashSet();
        for (Method method : interfaceType.getMethods()) {
            if (k(method)) {
                hashSet.add(method);
            }
        }
        return hashSet;
    }

    private static <T> T m(Class<T> interfaceType, InvocationHandler handler) {
        return interfaceType.cast(Proxy.newProxyInstance(interfaceType.getClassLoader(), new Class[]{interfaceType}, handler));
    }

    private static Exception n(Exception e10, boolean combineStackTraces) throws Exception {
        Throwable cause = e10.getCause();
        if (cause == null) {
            throw e10;
        }
        if (combineStackTraces) {
            cause.setStackTrace((StackTraceElement[]) w8.f(cause.getStackTrace(), e10.getStackTrace(), StackTraceElement.class));
        }
        if (cause instanceof Exception) {
            throw ((Exception) cause);
        }
        if (cause instanceof Error) {
            throw ((Error) cause);
        }
        throw e10;
    }

    private void o(Throwable cause) throws ExecutionException {
        if (cause instanceof Error) {
            throw new p0(cause);
        }
        if (!(cause instanceof RuntimeException)) {
            throw new ExecutionException(cause);
        }
        throw new UncheckedExecutionException(cause);
    }

    private void p(Throwable cause) {
        if (!(cause instanceof Error)) {
            throw new UncheckedExecutionException(cause);
        }
        throw new p0(cause);
    }

    @Override // com.google.common.util.concurrent.z2
    public void a(Runnable runnable, long timeoutDuration, TimeUnit timeoutUnit) throws TimeoutException {
        runnable.getClass();
        timeoutUnit.getClass();
        i(timeoutDuration);
        Future<?> futureSubmit = this.f85045a.submit(runnable);
        try {
            d3.g(futureSubmit, timeoutDuration, timeoutUnit);
        } catch (ExecutionException e10) {
            p(e10.getCause());
            throw null;
        } catch (TimeoutException e11) {
            futureSubmit.cancel(true);
            throw e11;
        }
    }

    @Override // com.google.common.util.concurrent.z2
    @d2
    @y5.a
    public <T> T b(Callable<T> callable, long j10, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        callable.getClass();
        timeUnit.getClass();
        i(j10);
        Future<T> futureSubmit = this.f85045a.submit(callable);
        try {
            return (T) d3.g(futureSubmit, j10, timeUnit);
        } catch (ExecutionException e10) {
            o(e10.getCause());
            throw null;
        } catch (TimeoutException e11) {
            futureSubmit.cancel(true);
            throw e11;
        }
    }

    @Override // com.google.common.util.concurrent.z2
    @d2
    @y5.a
    public <T> T c(Callable<T> callable, long timeoutDuration, TimeUnit timeoutUnit) throws Throwable {
        callable.getClass();
        timeoutUnit.getClass();
        i(timeoutDuration);
        Future<T> futureSubmit = this.f85045a.submit(callable);
        try {
            return futureSubmit.get(timeoutDuration, timeoutUnit);
        } catch (InterruptedException e10) {
            e = e10;
            futureSubmit.cancel(true);
            throw e;
        } catch (ExecutionException e11) {
            o(e11.getCause());
            throw null;
        } catch (TimeoutException e12) {
            e = e12;
            futureSubmit.cancel(true);
            throw e;
        }
    }

    @Override // com.google.common.util.concurrent.z2
    public void d(Runnable runnable, long timeoutDuration, TimeUnit timeoutUnit) throws Throwable {
        runnable.getClass();
        timeoutUnit.getClass();
        i(timeoutDuration);
        Future<?> futureSubmit = this.f85045a.submit(runnable);
        try {
            futureSubmit.get(timeoutDuration, timeoutUnit);
        } catch (InterruptedException e10) {
            e = e10;
            futureSubmit.cancel(true);
            throw e;
        } catch (ExecutionException e11) {
            p(e11.getCause());
            throw null;
        } catch (TimeoutException e12) {
            e = e12;
            futureSubmit.cancel(true);
            throw e;
        }
    }

    @Override // com.google.common.util.concurrent.z2
    public <T> T e(T t10, Class<T> cls, long j10, TimeUnit timeUnit) {
        t10.getClass();
        cls.getClass();
        timeUnit.getClass();
        i(j10);
        com.google.common.base.j0.e(cls.isInterface(), "interfaceType must be an interface type");
        return (T) m(cls, new a(this, t10, j10, timeUnit, l(cls)));
    }
}