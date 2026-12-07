package com.google.common.graph;

import com.google.common.base.b0;
import com.google.common.collect.a8;
import com.google.common.collect.z8;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: ElementOrder.java */
/* JADX INFO: loaded from: classes4.dex */
@y5.j
@g0
@com.google.common.annotations.a
public final class f0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f83869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.a
    private final Comparator<T> f83870b;

    /* JADX INFO: compiled from: ElementOrder.java */
    public enum a {
        UNORDERED,
        STABLE,
        INSERTION,
        SORTED
    }

    private f0(a type, @tb.a Comparator<T> comparator) {
        type.getClass();
        this.f83869a = type;
        this.f83870b = comparator;
        com.google.common.base.j0.g0((type == a.SORTED) == (comparator != null));
    }

    public static <S> f0<S> d() {
        return new f0<>(a.INSERTION, null);
    }

    public static <S extends Comparable<? super S>> f0<S> e() {
        return new f0<>(a.SORTED, z8.c0());
    }

    public static <S> f0<S> f(Comparator<S> comparator) {
        a aVar = a.SORTED;
        comparator.getClass();
        return new f0<>(aVar, comparator);
    }

    public static <S> f0<S> g() {
        return new f0<>(a.STABLE, null);
    }

    public static <S> f0<S> i() {
        return new f0<>(a.UNORDERED, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    <T1 extends T> f0<T1> a() {
        return this;
    }

    public Comparator<T> b() {
        Comparator<T> comparator = this.f83870b;
        if (comparator != null) {
            return comparator;
        }
        throw new UnsupportedOperationException("This ordering does not define a comparator.");
    }

    <K extends T, V> Map<K, V> c(int expectedSize) {
        int iOrdinal = this.f83869a.ordinal();
        if (iOrdinal == 0) {
            return a8.a0(expectedSize);
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            return a8.e0(expectedSize);
        }
        if (iOrdinal == 3) {
            return new TreeMap(b());
        }
        throw new AssertionError();
    }

    public boolean equals(@tb.a Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f83869a == f0Var.f83869a && com.google.common.base.d0.a(this.f83870b, f0Var.f83870b);
    }

    public a h() {
        return this.f83869a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f83869a, this.f83870b});
    }

    public String toString() {
        b0.b bVarC = com.google.common.base.b0.c(this);
        bVarC.f("type", this.f83869a);
        Comparator<T> comparator = this.f83870b;
        if (comparator != null) {
            bVarC.f("comparator", comparator);
        }
        return bVarC.toString();
    }
}