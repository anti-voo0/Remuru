package com.google.common.eventbus;

import androidx.compose.runtime.d0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Subscriber.java */
/* JADX INFO: loaded from: classes4.dex */
@e
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @f7.m
    private f f83794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @com.google.common.annotations.e
    final Object f83795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f83796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f83797d;

    /* JADX INFO: compiled from: Subscriber.java */
    @com.google.common.annotations.e
    static final class b extends j {
        private b(f bus, Object target, Method method) {
            super(bus, target, method);
        }

        @Override // com.google.common.eventbus.j
        void e(Object event) throws InvocationTargetException {
            synchronized (this) {
                super.e(event);
            }
        }

        b(f fVar, Object obj, Method method, a aVar) {
            super(fVar, obj, method);
        }
    }

    public static /* synthetic */ void a(j jVar, Object obj) {
        jVar.getClass();
        try {
            jVar.e(obj);
        } catch (InvocationTargetException e10) {
            jVar.f83794a.b(e10.getCause(), jVar.b(obj));
        }
    }

    private k b(Object event) {
        return new k(this.f83794a, event, this.f83795b, this.f83796c);
    }

    static j c(f bus, Object listener, Method method) {
        return f(method) ? new j(bus, listener, method) : new b(bus, listener, method, null);
    }

    private static boolean f(Method method) {
        return method.getAnnotation(com.google.common.eventbus.a.class) != null;
    }

    final void d(final Object event) {
        this.f83797d.execute(new Runnable() { // from class: com.google.common.eventbus.i
            @Override // java.lang.Runnable
            public final void run() {
                j.a(this.f83792a, event);
            }
        });
    }

    @com.google.common.annotations.e
    void e(Object event) throws InvocationTargetException {
        try {
            Method method = this.f83796c;
            Object obj = this.f83795b;
            event.getClass();
            method.invoke(obj, event);
        } catch (IllegalAccessException e10) {
            throw new Error(d0.a("Method became inaccessible: ", event), e10);
        } catch (IllegalArgumentException e11) {
            throw new Error(d0.a("Method rejected target/argument: ", event), e11);
        } catch (InvocationTargetException e12) {
            if (!(e12.getCause() instanceof Error)) {
                throw e12;
            }
            throw ((Error) e12.getCause());
        }
    }

    public final boolean equals(@tb.a Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f83795b == jVar.f83795b && this.f83796c.equals(jVar.f83796c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f83795b) + ((this.f83796c.hashCode() + 31) * 31);
    }

    private j(f bus, Object target, Method method) {
        this.f83794a = bus;
        target.getClass();
        this.f83795b = target;
        this.f83796c = method;
        method.setAccessible(true);
        this.f83797d = bus.a();
    }
}