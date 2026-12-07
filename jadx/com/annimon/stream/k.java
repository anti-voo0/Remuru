package com.annimon.stream;

import com.annimon.stream.function.a1;
import com.annimon.stream.function.f;
import com.annimon.stream.function.q;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: OptionalBoolean.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k f73205c = new k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k f73206d = new k(true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final k f73207e = new k(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f73208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f73209b;

    private k() {
        this.f73208a = false;
        this.f73209b = false;
    }

    public static k b() {
        return f73205c;
    }

    public static k n(boolean z10) {
        return z10 ? f73206d : f73207e;
    }

    public static k o(Boolean bool) {
        return bool == null ? f73205c : n(bool.booleanValue());
    }

    public <R> R a(q<k, R> qVar) {
        qVar.getClass();
        return (R) qVar.apply(this);
    }

    public k c(Runnable runnable) {
        if (!this.f73208a) {
            runnable.run();
        }
        return this;
    }

    public k d(com.annimon.stream.function.d dVar) {
        h(dVar);
        return this;
    }

    public k e(com.annimon.stream.function.f fVar) {
        return (this.f73208a && !fVar.a(this.f73209b)) ? f73205c : this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        boolean z10 = this.f73208a;
        return (z10 && kVar.f73208a) ? this.f73209b == kVar.f73209b : z10 == kVar.f73208a;
    }

    public k f(com.annimon.stream.function.f fVar) {
        return e(f.a.c(fVar));
    }

    public boolean g() {
        return s();
    }

    public void h(com.annimon.stream.function.d dVar) {
        if (this.f73208a) {
            dVar.a(this.f73209b);
        }
    }

    public int hashCode() {
        if (this.f73208a) {
            return this.f73209b ? 1231 : 1237;
        }
        return 0;
    }

    public void i(com.annimon.stream.function.d dVar, Runnable runnable) {
        if (this.f73208a) {
            dVar.a(this.f73209b);
        } else {
            runnable.run();
        }
    }

    public boolean j() {
        return !this.f73208a;
    }

    public boolean k() {
        return this.f73208a;
    }

    public k l(com.annimon.stream.function.f fVar) {
        if (!this.f73208a) {
            return f73205c;
        }
        fVar.getClass();
        return n(fVar.a(this.f73209b));
    }

    public <U> j<U> m(com.annimon.stream.function.e<U> eVar) {
        if (!this.f73208a) {
            return j.b();
        }
        eVar.getClass();
        return j.s(eVar.a(this.f73209b));
    }

    public k p(a1<k> a1Var) {
        if (this.f73208a) {
            return this;
        }
        a1Var.getClass();
        Object obj = a1Var.get();
        obj.getClass();
        return (k) obj;
    }

    public boolean q(boolean z10) {
        return this.f73208a ? this.f73209b : z10;
    }

    public boolean r(com.annimon.stream.function.g gVar) {
        return this.f73208a ? this.f73209b : gVar.getAsBoolean();
    }

    public boolean s() {
        if (this.f73208a) {
            return this.f73209b;
        }
        throw new NoSuchElementException("No value present");
    }

    public <X extends Throwable> boolean t(a1<X> a1Var) throws Throwable {
        if (this.f73208a) {
            return this.f73209b;
        }
        throw ((Throwable) a1Var.get());
    }

    public String toString() {
        return this.f73208a ? this.f73209b ? "OptionalBoolean[true]" : "OptionalBoolean[false]" : "OptionalBoolean.empty";
    }

    private k(boolean z10) {
        this.f73208a = true;
        this.f73209b = z10;
    }
}