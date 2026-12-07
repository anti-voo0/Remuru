package com.google.common.graph;

import com.google.common.collect.n5;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: InvalidatableSet.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
final class b1<E> extends n5<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.base.s0<Boolean> f83841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<E> f83842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.common.base.s0<String> f83843c;

    private b1(Set<E> delegate, com.google.common.base.s0<Boolean> validator, com.google.common.base.s0<String> errorMessage) {
        this.f83842b = delegate;
        this.f83841a = validator;
        this.f83843c = errorMessage;
    }

    public static final <E> b1<E> e5(Set<E> delegate, com.google.common.base.s0<Boolean> validator, com.google.common.base.s0<String> errorMessage) {
        delegate.getClass();
        validator.getClass();
        errorMessage.getClass();
        return new b1<>(delegate, validator, errorMessage);
    }

    private void f5() {
        if (!((Boolean) this.f83841a.get()).booleanValue()) {
            throw new IllegalStateException((String) this.f83843c.get());
        }
    }

    @Override // com.google.common.collect.n5, com.google.common.collect.u4, com.google.common.collect.l5
    /* JADX INFO: renamed from: O4 */
    protected Object P4() {
        f5();
        return this.f83842b;
    }

    @Override // com.google.common.collect.n5, com.google.common.collect.u4
    protected Collection P4() {
        f5();
        return this.f83842b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.n5
    /* JADX INFO: renamed from: b5 */
    public Set<E> P4() {
        f5();
        return this.f83842b;
    }

    @Override // com.google.common.collect.n5, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f83842b.hashCode();
    }
}