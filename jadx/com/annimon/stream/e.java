package com.annimon.stream;

import com.annimon.stream.function.a1;
import com.annimon.stream.function.g1;
import com.annimon.stream.function.q;
import com.annimon.stream.function.q1;

/* JADX INFO: compiled from: Exceptional.java */
/* JADX INFO: loaded from: classes3.dex */
public class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f73018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f73019b;

    private e(T t10, Throwable th) {
        this.f73018a = t10;
        this.f73019b = th;
    }

    public static <T> e<T> o(q1<T, Throwable> q1Var) {
        try {
            return new e<>(q1Var.get(), null);
        } catch (Throwable th) {
            return p(th);
        }
    }

    public static <T> e<T> p(Throwable th) {
        return new e<>(null, th);
    }

    public <R> R a(q<e<T>, R> qVar) {
        qVar.getClass();
        return qVar.apply(this);
    }

    public T b() {
        return this.f73018a;
    }

    public Throwable c() {
        return this.f73019b;
    }

    public j<T> d() {
        return j.s(this.f73018a);
    }

    public T e(a1<? extends T> a1Var) {
        return this.f73019b == null ? this.f73018a : a1Var.get();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return i.e(this.f73018a, eVar.f73018a) && i.e(this.f73019b, eVar.f73019b);
    }

    public T f(T t10) {
        return this.f73019b == null ? this.f73018a : t10;
    }

    public T g() throws Throwable {
        Throwable th = this.f73019b;
        if (th == null) {
            return this.f73018a;
        }
        throw th;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Throwable */
    public <E extends Throwable> T h(E e10) throws Throwable {
        Throwable th = this.f73019b;
        if (th == null) {
            return this.f73018a;
        }
        e10.initCause(th);
        throw e10;
    }

    public int hashCode() {
        return i.f(this.f73018a, this.f73019b);
    }

    public T i() throws RuntimeException {
        if (this.f73019b == null) {
            return this.f73018a;
        }
        throw new RuntimeException(this.f73019b);
    }

    public e<T> j(com.annimon.stream.function.h<Throwable> hVar) {
        Throwable th = this.f73019b;
        if (th != null) {
            hVar.accept(th);
        }
        return this;
    }

    public <E extends Throwable> e<T> k(Class<E> cls, com.annimon.stream.function.h<? super E> hVar) {
        Throwable th = this.f73019b;
        if (th != null && cls.isAssignableFrom(th.getClass())) {
            hVar.accept(this.f73019b);
        }
        return this;
    }

    public e<T> l(com.annimon.stream.function.h<? super T> hVar) {
        if (this.f73019b == null) {
            hVar.accept(this.f73018a);
        }
        return this;
    }

    public boolean m() {
        return this.f73019b == null;
    }

    public <U> e<U> n(g1<? super T, ? extends U, Throwable> g1Var) {
        Throwable th = this.f73019b;
        if (th != null) {
            return p(th);
        }
        g1Var.getClass();
        try {
            return new e<>(g1Var.apply(this.f73018a), null);
        } catch (Throwable th2) {
            return p(th2);
        }
    }

    public e<T> q(a1<e<T>> a1Var) {
        if (this.f73019b == null) {
            return this;
        }
        a1Var.getClass();
        e<T> eVar = a1Var.get();
        eVar.getClass();
        return eVar;
    }

    public e<T> r(g1<Throwable, ? extends T, Throwable> g1Var) {
        if (this.f73019b == null) {
            return this;
        }
        g1Var.getClass();
        try {
            return new e<>(g1Var.apply(this.f73019b), null);
        } catch (Throwable th) {
            return p(th);
        }
    }

    public e<T> s(q<Throwable, ? extends e<T>> qVar) {
        if (this.f73019b == null) {
            return this;
        }
        qVar.getClass();
        e<T> eVarApply = qVar.apply(this.f73019b);
        eVarApply.getClass();
        return eVarApply;
    }

    public String toString() {
        Throwable th = this.f73019b;
        return th == null ? String.format("Exceptional value %s", this.f73018a) : String.format("Exceptional throwable %s", th);
    }
}