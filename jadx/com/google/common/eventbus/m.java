package com.google.common.eventbus;

import com.google.common.base.b0;
import com.google.common.base.j0;
import com.google.common.base.v0;
import com.google.common.cache.CacheLoader;
import com.google.common.collect.j8;
import com.google.common.collect.k6;
import com.google.common.collect.mb;
import com.google.common.collect.o7;
import com.google.common.collect.w7;
import com.google.common.collect.y5;
import com.google.common.collect.y6;
import com.google.common.reflect.q;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: SubscriberRegistry.java */
/* JADX INFO: loaded from: classes4.dex */
@e
final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.common.cache.l<Class<?>, k6<Method>> f83802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.common.cache.l<Class<?>, y6<Class<?>>> f83803d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, CopyOnWriteArraySet<j>> f83804a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @f7.m
    private final f f83805b;

    /* JADX INFO: compiled from: SubscriberRegistry.java */
    class a extends CacheLoader<Class<?>, k6<Method>> {
        a() {
        }

        @Override // com.google.common.cache.CacheLoader
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public k6<Method> d(Class<?> concreteClass) throws Exception {
            return m.e(concreteClass);
        }
    }

    /* JADX INFO: compiled from: SubscriberRegistry.java */
    class b extends CacheLoader<Class<?>, y6<Class<?>>> {
        b() {
        }

        @Override // com.google.common.cache.CacheLoader
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public y6<Class<?>> d(Class<?> concreteClass) {
            return y6.B(q.S(concreteClass).D().g5());
        }
    }

    /* JADX INFO: compiled from: SubscriberRegistry.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f83806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<Class<?>> f83807b;

        c(Method method) {
            this.f83806a = method.getName();
            this.f83807b = Arrays.asList(method.getParameterTypes());
        }

        public boolean equals(@tb.a Object o10) {
            if (o10 instanceof c) {
                c cVar = (c) o10;
                if (this.f83806a.equals(cVar.f83806a) && this.f83807b.equals(cVar.f83807b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f83806a, this.f83807b});
        }
    }

    static {
        com.google.common.cache.d dVarF = com.google.common.cache.d.F();
        dVarF.Q();
        f83802c = dVarF.b(new a());
        com.google.common.cache.d dVarF2 = com.google.common.cache.d.F();
        dVarF2.Q();
        f83803d = dVarF2.b(new b());
    }

    m(f bus) {
        bus.getClass();
        this.f83805b = bus;
    }

    private j8<Class<?>, j> b(Object listener) {
        y5 y5VarI = y5.I();
        mb it = d(listener.getClass()).iterator();
        while (it.hasNext()) {
            Method method = (Method) it.next();
            y5VarI.put(method.getParameterTypes()[0], j.c(this.f83805b, listener, method));
        }
        return y5VarI;
    }

    @com.google.common.annotations.e
    static y6<Class<?>> c(Class<?> concreteClass) {
        try {
            return (y6) f83803d.I2(concreteClass);
        } catch (UncheckedExecutionException e10) {
            v0.q(e10.getCause());
            throw null;
        }
    }

    private static k6<Method> d(Class<?> clazz) {
        try {
            return (k6) f83802c.I2(clazz);
        } catch (UncheckedExecutionException e10) {
            v0.w(e10.getCause());
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static k6<Method> e(Class<?> clazz) {
        Set setG5 = q.S(clazz).D().g5();
        HashMap map = new HashMap();
        Iterator it = setG5.iterator();
        while (it.hasNext()) {
            for (Method method : ((Class) it.next()).getDeclaredMethods()) {
                if (method.isAnnotationPresent(h.class) && !method.isSynthetic()) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    j0.w(parameterTypes.length == 1, "Method %s has @Subscribe annotation but has %s parameters. Subscriber methods must have exactly 1 parameter.", method, parameterTypes.length);
                    j0.z(!parameterTypes[0].isPrimitive(), "@Subscribe method %s's parameter is %s. Subscriber methods cannot accept primitives. Consider changing the parameter to %s.", method, parameterTypes[0].getName(), com.google.common.primitives.q.f(parameterTypes[0]).getSimpleName());
                    c cVar = new c(method);
                    if (!map.containsKey(cVar)) {
                        map.put(cVar, method);
                    }
                }
            }
        }
        return k6.z(map.values());
    }

    Iterator<j> f(Object event) {
        y6<Class<?>> y6VarC = c(event.getClass());
        ArrayList arrayListU = w7.u(y6VarC.size());
        mb it = y6VarC.iterator();
        while (it.hasNext()) {
            CopyOnWriteArraySet<j> copyOnWriteArraySet = this.f83804a.get((Class) it.next());
            if (copyOnWriteArraySet != null) {
                arrayListU.add(copyOnWriteArraySet.iterator());
            }
        }
        return o7.h(arrayListU.iterator());
    }

    @com.google.common.annotations.e
    Set<j> g(Class<?> eventType) {
        return (Set) b0.a(this.f83804a.get(eventType), y6.J());
    }

    void h(Object listener) {
        for (Map.Entry entry : ((y5) b(listener)).e().entrySet()) {
            Class<?> cls = (Class) entry.getKey();
            Collection<? extends j> collection = (Collection) entry.getValue();
            CopyOnWriteArraySet<j> copyOnWriteArraySet = this.f83804a.get(cls);
            if (copyOnWriteArraySet == null) {
                CopyOnWriteArraySet<j> copyOnWriteArraySet2 = new CopyOnWriteArraySet<>();
                copyOnWriteArraySet = (CopyOnWriteArraySet) b0.a(this.f83804a.putIfAbsent(cls, copyOnWriteArraySet2), copyOnWriteArraySet2);
            }
            copyOnWriteArraySet.addAll(collection);
        }
    }

    void i(Object listener) {
        for (Map.Entry entry : ((y5) b(listener)).e().entrySet()) {
            Class cls = (Class) entry.getKey();
            Collection<?> collection = (Collection) entry.getValue();
            CopyOnWriteArraySet<j> copyOnWriteArraySet = this.f83804a.get(cls);
            if (copyOnWriteArraySet == null || !copyOnWriteArraySet.removeAll(collection)) {
                throw new IllegalArgumentException("missing event subscriber for an annotated method. Is " + listener + " registered?");
            }
        }
    }
}