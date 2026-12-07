package com.google.firebase.components;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: RestrictedComponentContainer.java */
/* JADX INFO: loaded from: classes5.dex */
final class c0 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<a0<?>> f88230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<a0<?>> f88231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<a0<?>> f88232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<a0<?>> f88233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<a0<?>> f88234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<Class<?>> f88235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f88236g;

    /* JADX INFO: compiled from: RestrictedComponentContainer.java */
    private static class a implements o6.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<Class<?>> f88237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o6.c f88238b;

        public a(Set<Class<?>> set, o6.c cVar) {
            this.f88237a = set;
            this.f88238b = cVar;
        }

        @Override // o6.c
        public void a(o6.a<?> aVar) {
            if (!this.f88237a.contains(aVar.b())) {
                throw new DependencyException(String.format("Attempting to publish an undeclared event %s.", aVar));
            }
            this.f88238b.a(aVar);
        }
    }

    c0(c<?> cVar, d dVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (q qVar : cVar.j()) {
            if (qVar.f()) {
                if (qVar.h()) {
                    hashSet4.add(qVar.d());
                } else {
                    hashSet.add(qVar.d());
                }
            } else if (qVar.e()) {
                hashSet3.add(qVar.d());
            } else if (qVar.h()) {
                hashSet5.add(qVar.d());
            } else {
                hashSet2.add(qVar.d());
            }
        }
        if (!cVar.n().isEmpty()) {
            hashSet.add(a0.b(o6.c.class));
        }
        this.f88230a = Collections.unmodifiableSet(hashSet);
        this.f88231b = Collections.unmodifiableSet(hashSet2);
        this.f88232c = Collections.unmodifiableSet(hashSet3);
        this.f88233d = Collections.unmodifiableSet(hashSet4);
        this.f88234e = Collections.unmodifiableSet(hashSet5);
        this.f88235f = cVar.n();
        this.f88236g = dVar;
    }

    @Override // com.google.firebase.components.d
    public <T> r6.b<Set<T>> b(Class<T> cls) {
        return h(a0.b(cls));
    }

    @Override // com.google.firebase.components.d
    public <T> r6.b<T> d(Class<T> cls) {
        return f(a0.b(cls));
    }

    @Override // com.google.firebase.components.d
    public <T> r6.a<T> e(a0<T> a0Var) {
        if (this.f88232c.contains(a0Var)) {
            return this.f88236g.e(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", a0Var));
    }

    @Override // com.google.firebase.components.d
    public <T> r6.b<T> f(a0<T> a0Var) {
        if (this.f88231b.contains(a0Var)) {
            return this.f88236g.f(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", a0Var));
    }

    @Override // com.google.firebase.components.d
    public <T> Set<T> g(a0<T> a0Var) {
        if (this.f88233d.contains(a0Var)) {
            return this.f88236g.g(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", a0Var));
    }

    @Override // com.google.firebase.components.d
    public <T> T get(Class<T> cls) {
        if (!this.f88230a.contains(a0.b(cls))) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t10 = (T) this.f88236g.get(cls);
        return !cls.equals(o6.c.class) ? t10 : (T) new a(this.f88235f, (o6.c) t10);
    }

    @Override // com.google.firebase.components.d
    public <T> r6.b<Set<T>> h(a0<T> a0Var) {
        if (this.f88234e.contains(a0Var)) {
            return this.f88236g.h(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", a0Var));
    }

    @Override // com.google.firebase.components.d
    public <T> T i(a0<T> a0Var) {
        if (this.f88230a.contains(a0Var)) {
            return (T) this.f88236g.i(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", a0Var));
    }

    @Override // com.google.firebase.components.d
    public <T> r6.a<T> j(Class<T> cls) {
        return e(a0.b(cls));
    }
}