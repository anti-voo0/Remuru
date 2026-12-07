package com.google.common.base;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: Absent.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
final class a<T> extends e0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final a<Object> f81789b = new a<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f81790c = 0;

    private a() {
    }

    private Object m() {
        return f81789b;
    }

    static <T> e0<T> n() {
        return f81789b;
    }

    @Override // com.google.common.base.e0
    public Set<T> b() {
        return Collections.EMPTY_SET;
    }

    @Override // com.google.common.base.e0
    public T d() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.common.base.e0
    public boolean e() {
        return false;
    }

    @Override // com.google.common.base.e0
    public boolean equals(@tb.a Object object) {
        return object == this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.base.e0
    public e0<T> g(e0<? extends T> secondChoice) {
        secondChoice.getClass();
        return secondChoice;
    }

    @Override // com.google.common.base.e0
    public T h(s0<? extends T> supplier) {
        T t10 = supplier.get();
        j0.F(t10, "use Optional.orNull() instead of a Supplier that returns null");
        return t10;
    }

    @Override // com.google.common.base.e0
    public int hashCode() {
        return 2040732332;
    }

    @Override // com.google.common.base.e0
    public T i(T defaultValue) {
        j0.F(defaultValue, "use Optional.orNull() instead of Optional.or(null)");
        return defaultValue;
    }

    @Override // com.google.common.base.e0
    @tb.a
    public T j() {
        return null;
    }

    @Override // com.google.common.base.e0
    public <V> e0<V> l(t<? super T, V> function) {
        function.getClass();
        return n();
    }

    @Override // com.google.common.base.e0
    public String toString() {
        return "Optional.absent()";
    }
}