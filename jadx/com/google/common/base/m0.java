package com.google.common.base;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: Present.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
final class m0<T> extends e0<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f81943c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f81944b;

    m0(T reference) {
        this.f81944b = reference;
    }

    @Override // com.google.common.base.e0
    public Set<T> b() {
        return Collections.singleton(this.f81944b);
    }

    @Override // com.google.common.base.e0
    public T d() {
        return this.f81944b;
    }

    @Override // com.google.common.base.e0
    public boolean e() {
        return true;
    }

    @Override // com.google.common.base.e0
    public boolean equals(@tb.a Object object) {
        if (object instanceof m0) {
            return this.f81944b.equals(((m0) object).f81944b);
        }
        return false;
    }

    @Override // com.google.common.base.e0
    public e0<T> g(e0<? extends T> secondChoice) {
        secondChoice.getClass();
        return this;
    }

    @Override // com.google.common.base.e0
    public T h(s0<? extends T> supplier) {
        supplier.getClass();
        return this.f81944b;
    }

    @Override // com.google.common.base.e0
    public int hashCode() {
        return this.f81944b.hashCode() + 1502476572;
    }

    @Override // com.google.common.base.e0
    public T i(T defaultValue) {
        j0.F(defaultValue, "use Optional.orNull() instead of Optional.or(null)");
        return this.f81944b;
    }

    @Override // com.google.common.base.e0
    public T j() {
        return this.f81944b;
    }

    @Override // com.google.common.base.e0
    public <V> e0<V> l(t<? super T, V> tVar) {
        V vApply = tVar.apply(this.f81944b);
        j0.F(vApply, "the Function passed to Optional.transform() must not return null.");
        return new m0(vApply);
    }

    @Override // com.google.common.base.e0
    public String toString() {
        return androidx.camera.core.impl.d.a(new StringBuilder("Optional.of("), this.f81944b, ")");
    }
}