package com.google.common.util.concurrent;

import com.google.common.collect.z8;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: FuturesGetChecked.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z8<List<Class<?>>> f85002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z8<Constructor<?>> f85003b;

    /* JADX INFO: compiled from: FuturesGetChecked.java */
    @com.google.common.annotations.e
    interface a {
        void a(Class<? extends Exception> exceptionClass);
    }

    /* JADX INFO: compiled from: FuturesGetChecked.java */
    @com.google.common.annotations.e
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f85004a = l1.n();

        /* JADX INFO: compiled from: FuturesGetChecked.java */
        enum a implements a {
            INSTANCE;

            private static final Set<WeakReference<Class<? extends Exception>>> validClasses = new CopyOnWriteArraySet();

            private static /* synthetic */ a[] b() {
                return new a[]{INSTANCE};
            }

            @Override // com.google.common.util.concurrent.l1.a
            public void a(Class<? extends Exception> exceptionClass) {
                Iterator<WeakReference<Class<? extends Exception>>> it = validClasses.iterator();
                while (it.hasNext()) {
                    if (exceptionClass.equals(it.next().get())) {
                        return;
                    }
                }
                l1.e(exceptionClass);
                Set<WeakReference<Class<? extends Exception>>> set = validClasses;
                if (set.size() > 1000) {
                    set.clear();
                }
                set.add(new WeakReference<>(exceptionClass));
            }
        }

        b() {
        }

        static a a() {
            return l1.n();
        }
    }

    static {
        z8<List<Class<?>>> z8VarL0 = z8.c0().k0(new i1()).k(z8.c0().k0(new j1())).l0();
        f85002a = z8VarL0;
        f85003b = z8VarL0.k0(new k1());
    }

    private l1() {
    }

    private static a d() {
        return b.f85004a;
    }

    @com.google.common.annotations.e
    static void e(Class<? extends Exception> exceptionClass) {
        com.google.common.base.j0.u(j(exceptionClass), "Futures.getChecked exception type (%s) must not be a RuntimeException", exceptionClass);
        com.google.common.base.j0.u(i(exceptionClass), "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", exceptionClass);
    }

    @d2
    @com.google.common.annotations.e
    @y5.a
    static <V, X extends Exception> V f(a validator, Future<V> future, Class<X> exceptionClass) throws Exception {
        validator.a(exceptionClass);
        try {
            return future.get();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            throw l(exceptionClass, e10);
        } catch (ExecutionException e11) {
            o(e11.getCause(), exceptionClass);
            throw null;
        }
    }

    @d2
    @y5.a
    static <V, X extends Exception> V g(Future<V> future, Class<X> cls) throws Exception {
        return (V) f(b.f85004a, future, cls);
    }

    @d2
    @y5.a
    static <V, X extends Exception> V h(Future<V> future, Class<X> exceptionClass, long timeout, TimeUnit unit) throws Exception {
        b.f85004a.a(exceptionClass);
        try {
            return future.get(timeout, unit);
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            throw l(exceptionClass, e10);
        } catch (ExecutionException e11) {
            o(e11.getCause(), exceptionClass);
            throw null;
        } catch (TimeoutException e12) {
            throw l(exceptionClass, e12);
        }
    }

    private static boolean i(Class<? extends Exception> exceptionClass) {
        try {
            l(exceptionClass, new Exception());
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @com.google.common.annotations.e
    static boolean j(Class<? extends Exception> type) {
        return !RuntimeException.class.isAssignableFrom(type);
    }

    @tb.a
    private static <X> X k(Constructor<X> constructor, Throwable cause) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        Object[] objArr = new Object[parameterTypes.length];
        for (int i10 = 0; i10 < parameterTypes.length; i10++) {
            Class<?> cls = parameterTypes[i10];
            if (cls.equals(String.class)) {
                objArr[i10] = cause.toString();
            } else {
                if (!cls.equals(Throwable.class)) {
                    return null;
                }
                objArr[i10] = cause;
            }
        }
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private static <X extends Exception> X l(Class<X> exceptionClass, Throwable cause) {
        ArrayList arrayList = (ArrayList) f85003b.m0(Arrays.asList(exceptionClass.getConstructors()));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            X x10 = (X) k((Constructor) obj, cause);
            if (x10 != null) {
                if (x10.getCause() == null) {
                    x10.initCause(cause);
                }
                return x10;
            }
        }
        throw new IllegalArgumentException("No appropriate constructor for exception of type " + exceptionClass + " in response to chained exception", cause);
    }

    private static <X extends Exception> List<Constructor<X>> m(List<Constructor<X>> constructors) {
        return f85003b.m0(constructors);
    }

    @com.google.common.annotations.e
    static a n() {
        return b.a.INSTANCE;
    }

    private static <X extends Exception> void o(Throwable cause, Class<X> exceptionClass) throws Exception {
        if (cause instanceof Error) {
            throw new p0(cause);
        }
        if (!(cause instanceof RuntimeException)) {
            throw l(exceptionClass, cause);
        }
        throw new UncheckedExecutionException(cause);
    }
}