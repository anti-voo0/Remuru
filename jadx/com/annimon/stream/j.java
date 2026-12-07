package com.annimon.stream;

import com.annimon.stream.function.a1;
import com.annimon.stream.function.q;
import com.annimon.stream.function.r1;
import com.annimon.stream.function.s1;
import com.annimon.stream.function.t1;
import com.annimon.stream.function.u1;
import com.annimon.stream.function.z0;
import java.util.Collections;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Optional.java */
/* JADX INFO: loaded from: classes3.dex */
public class j<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j<?> f73203b = new j<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f73204a;

    private j() {
        this.f73204a = null;
    }

    public static <T> j<T> b() {
        return (j<T>) f73203b;
    }

    public static <T> j<T> r(T t10) {
        return new j<>(t10);
    }

    public static <T> j<T> s(T t10) {
        return t10 == null ? (j<T>) f73203b : new j<>(t10);
    }

    public <R> R a(q<j<T>, R> qVar) {
        qVar.getClass();
        return qVar.apply(this);
    }

    public j<T> c(Runnable runnable) {
        if (this.f73204a == null) {
            runnable.run();
        }
        return this;
    }

    public j<T> d(com.annimon.stream.function.h<? super T> hVar) {
        i(hVar);
        return this;
    }

    public j<T> e(z0<? super T> z0Var) {
        return (l() && !z0Var.test(this.f73204a)) ? (j<T>) f73203b : this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            return i.e(this.f73204a, ((j) obj).f73204a);
        }
        return false;
    }

    public j<T> f(z0<? super T> z0Var) {
        return e(z0.a.c(z0Var));
    }

    public <U> j<U> g(q<? super T, j<U>> qVar) {
        if (!l()) {
            return (j<U>) f73203b;
        }
        j<U> jVarApply = qVar.apply(this.f73204a);
        jVarApply.getClass();
        return jVarApply;
    }

    public T h() {
        return w();
    }

    public int hashCode() {
        return i.g(this.f73204a);
    }

    public void i(com.annimon.stream.function.h<? super T> hVar) {
        T t10 = this.f73204a;
        if (t10 != null) {
            hVar.accept(t10);
        }
    }

    public void j(com.annimon.stream.function.h<? super T> hVar, Runnable runnable) {
        T t10 = this.f73204a;
        if (t10 != null) {
            hVar.accept(t10);
        } else {
            runnable.run();
        }
    }

    public boolean k() {
        return this.f73204a == null;
    }

    public boolean l() {
        return this.f73204a != null;
    }

    public <U> j<U> m(q<? super T, ? extends U> qVar) {
        return !l() ? (j<U>) f73203b : s(qVar.apply(this.f73204a));
    }

    public k n(r1<? super T> r1Var) {
        return !l() ? k.b() : k.n(r1Var.a(this.f73204a));
    }

    public l o(s1<? super T> s1Var) {
        return !l() ? l.b() : l.p(s1Var.a(this.f73204a));
    }

    public m p(t1<? super T> t1Var) {
        return !l() ? m.b() : m.p(t1Var.applyAsInt(this.f73204a));
    }

    public n q(u1<? super T> u1Var) {
        return !l() ? n.b() : n.o(u1Var.a(this.f73204a));
    }

    public j<T> t(a1<j<T>> a1Var) {
        if (l()) {
            return this;
        }
        a1Var.getClass();
        j<T> jVar = a1Var.get();
        jVar.getClass();
        return jVar;
    }

    public String toString() {
        T t10 = this.f73204a;
        return t10 != null ? String.format("Optional[%s]", t10) : "Optional.empty";
    }

    public T u(T t10) {
        T t11 = this.f73204a;
        return t11 != null ? t11 : t10;
    }

    public T v(a1<? extends T> a1Var) {
        T t10 = this.f73204a;
        return t10 != null ? t10 : a1Var.get();
    }

    public T w() {
        T t10 = this.f73204a;
        if (t10 != null) {
            return t10;
        }
        throw new NoSuchElementException("No value present");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    public <X extends Throwable> T x(a1<? extends X> a1Var) throws Throwable {
        T t10 = this.f73204a;
        if (t10 != null) {
            return t10;
        }
        throw a1Var.get();
    }

    public <R> j<R> y(Class<R> cls) {
        cls.getClass();
        if (l()) {
            return s(cls.isInstance(this.f73204a) ? this.f73204a : null);
        }
        return (j<R>) f73203b;
    }

    public p<T> z() {
        return !l() ? p.K0(Collections.EMPTY_LIST) : p.R0(this.f73204a);
    }

    private j(T t10) {
        t10.getClass();
        this.f73204a = t10;
    }
}