package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: FunctionalEquivalence.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
final class u<F, T> extends m<F> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f82010c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<? super F, ? extends T> f82011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m<T> f82012b;

    u(t<? super F, ? extends T> function, m<T> resultEquivalence) {
        function.getClass();
        this.f82011a = function;
        resultEquivalence.getClass();
        this.f82012b = resultEquivalence;
    }

    @Override // com.google.common.base.m
    protected boolean a(F f10, F f11) {
        return this.f82012b.d(this.f82011a.apply(f10), this.f82011a.apply(f11));
    }

    @Override // com.google.common.base.m
    protected int b(F f10) {
        return this.f82012b.f(this.f82011a.apply(f10));
    }

    public boolean equals(@tb.a Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f82011a.equals(uVar.f82011a) && this.f82012b.equals(uVar.f82012b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f82011a, this.f82012b});
    }

    public String toString() {
        return this.f82012b + ".onResultOf(" + this.f82011a + ")";
    }
}