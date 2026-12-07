package com.google.firebase.components;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Component.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f88216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<a0<? super T>> f88217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<q> f88218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f88219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f88220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g<T> f88221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<Class<?>> f88222g;

    public static /* synthetic */ Object a(Object obj, d dVar) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, d dVar) {
        return obj;
    }

    public static /* synthetic */ Object c(Object obj, d dVar) {
        return obj;
    }

    public static /* synthetic */ Object d(Object obj, d dVar) {
        return obj;
    }

    public static /* synthetic */ Object e(Object obj, d dVar) {
        return obj;
    }

    public static <T> b<T> f(a0<T> a0Var) {
        return new b<>(a0Var, new a0[0]);
    }

    @SafeVarargs
    public static <T> b<T> g(a0<T> a0Var, a0<? super T>... a0VarArr) {
        return new b<>(a0Var, a0VarArr);
    }

    public static <T> b<T> h(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> b<T> i(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public static <T> c<T> o(T t10, a0<T> a0Var) {
        b bVarQ = q(a0Var);
        bVarQ.f(new com.google.firebase.components.b(t10));
        return bVarQ.d();
    }

    public static <T> c<T> p(T t10, Class<T> cls) {
        b bVarR = r(cls);
        bVarR.f(new com.google.firebase.components.b(t10));
        return bVarR.d();
    }

    public static <T> b<T> q(a0<T> a0Var) {
        b<T> bVarF = f(a0Var);
        b.a(bVarF);
        return bVarF;
    }

    public static <T> b<T> r(Class<T> cls) {
        b<T> bVarH = h(cls);
        b.a(bVarH);
        return bVarH;
    }

    @Deprecated
    public static <T> c<T> w(Class<T> cls, T t10) {
        b bVarH = h(cls);
        bVarH.f(new com.google.firebase.components.b(t10));
        return bVarH.d();
    }

    @SafeVarargs
    public static <T> c<T> x(T t10, a0<T> a0Var, a0<? super T>... a0VarArr) {
        b bVarG = g(a0Var, a0VarArr);
        bVarG.f(new com.google.firebase.components.b(t10));
        return bVarG.d();
    }

    @SafeVarargs
    public static <T> c<T> y(T t10, Class<T> cls, Class<? super T>... clsArr) {
        b bVarI = i(cls, clsArr);
        bVarI.f(new com.google.firebase.components.b(t10));
        return bVarI.d();
    }

    public Set<q> j() {
        return this.f88218c;
    }

    public g<T> k() {
        return this.f88221f;
    }

    @q0
    public String l() {
        return this.f88216a;
    }

    public Set<a0<? super T>> m() {
        return this.f88217b;
    }

    public Set<Class<?>> n() {
        return this.f88222g;
    }

    public boolean s() {
        return this.f88219d == 1;
    }

    public boolean t() {
        return this.f88219d == 2;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f88217b.toArray()) + ">{" + this.f88219d + ", type=" + this.f88220e + ", deps=" + Arrays.toString(this.f88218c.toArray()) + "}";
    }

    public boolean u() {
        return this.f88219d == 0;
    }

    public boolean v() {
        return this.f88220e == 0;
    }

    public c<T> z(g<T> gVar) {
        return new c<>(this.f88216a, this.f88217b, this.f88218c, this.f88219d, this.f88220e, gVar, this.f88222g);
    }

    /* JADX INFO: compiled from: Component.java */
    public static class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f88223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<a0<? super T>> f88224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<q> f88225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f88226d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f88227e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private g<T> f88228f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Set<Class<?>> f88229g;

        static b a(b bVar) {
            bVar.f88227e = 1;
            return bVar;
        }

        @y5.a
        private b<T> g() {
            this.f88227e = 1;
            return this;
        }

        @y5.a
        private b<T> j(int i10) {
            z.d(this.f88226d == 0, "Instantiation type has already been set.");
            this.f88226d = i10;
            return this;
        }

        private void k(a0<?> a0Var) {
            z.a(!this.f88224b.contains(a0Var), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        @y5.a
        public b<T> b(q qVar) {
            z.c(qVar, "Null dependency");
            k(qVar.d());
            this.f88225c.add(qVar);
            return this;
        }

        @y5.a
        public b<T> c() {
            j(1);
            return this;
        }

        public c<T> d() {
            z.d(this.f88228f != null, "Missing required property: factory.");
            return new c<>(this.f88223a, new HashSet(this.f88224b), new HashSet(this.f88225c), this.f88226d, this.f88227e, this.f88228f, this.f88229g);
        }

        @y5.a
        public b<T> e() {
            j(2);
            return this;
        }

        @y5.a
        public b<T> f(g<T> gVar) {
            z.c(gVar, "Null factory");
            this.f88228f = gVar;
            return this;
        }

        public b<T> h(@o0 String str) {
            this.f88223a = str;
            return this;
        }

        @y5.a
        public b<T> i(Class<?> cls) {
            this.f88229g.add(cls);
            return this;
        }

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            this.f88223a = null;
            HashSet hashSet = new HashSet();
            this.f88224b = hashSet;
            this.f88225c = new HashSet();
            this.f88226d = 0;
            this.f88227e = 0;
            this.f88229g = new HashSet();
            z.c(cls, "Null interface");
            hashSet.add(a0.b(cls));
            for (Class<? super T> cls2 : clsArr) {
                z.c(cls2, "Null interface");
                this.f88224b.add(a0.b(cls2));
            }
        }

        @SafeVarargs
        private b(a0<T> a0Var, a0<? super T>... a0VarArr) {
            this.f88223a = null;
            HashSet hashSet = new HashSet();
            this.f88224b = hashSet;
            this.f88225c = new HashSet();
            this.f88226d = 0;
            this.f88227e = 0;
            this.f88229g = new HashSet();
            z.c(a0Var, "Null interface");
            hashSet.add(a0Var);
            for (a0<? super T> a0Var2 : a0VarArr) {
                z.c(a0Var2, "Null interface");
            }
            Collections.addAll(this.f88224b, a0VarArr);
        }
    }

    private c(@q0 String str, Set<a0<? super T>> set, Set<q> set2, int i10, int i11, g<T> gVar, Set<Class<?>> set3) {
        this.f88216a = str;
        this.f88217b = Collections.unmodifiableSet(set);
        this.f88218c = Collections.unmodifiableSet(set2);
        this.f88219d = i10;
        this.f88220e = i11;
        this.f88221f = gVar;
        this.f88222g = Collections.unmodifiableSet(set3);
    }
}