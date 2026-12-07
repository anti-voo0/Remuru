package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Collection;
import java.util.EnumSet;

/* JADX INFO: compiled from: ImmutableEnumSet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
final class j6<E extends Enum<E>> extends y6<E> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final transient EnumSet<E> f82731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @z5.b
    private transient int f82732j;

    /* JADX INFO: compiled from: ImmutableEnumSet.java */
    @com.google.common.annotations.d
    private static class b<E extends Enum<E>> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82733b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final EnumSet<E> f82734a;

        b(EnumSet<E> delegate) {
            this.f82734a = delegate;
        }

        Object a() {
            return new j6(this.f82734a.clone());
        }
    }

    static <E extends Enum<E>> y6<E> a0(EnumSet<E> set) {
        int size = set.size();
        return size != 0 ? size != 1 ? new j6(set) : new z9((Enum) o7.J(set.iterator())) : o9.f83125o;
    }

    @com.google.common.annotations.d
    private void m(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.y6
    boolean I() {
        return true;
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object object) {
        return this.f82731i.contains(object);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        if (collection instanceof j6) {
            collection = ((j6) collection).f82731i;
        }
        return this.f82731i.containsAll(collection);
    }

    @Override // com.google.common.collect.y6, java.util.Collection, java.util.Set
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof j6) {
            object = ((j6) object).f82731i;
        }
        return this.f82731i.equals(object);
    }

    @Override // com.google.common.collect.y6, java.util.Collection, java.util.Set
    public int hashCode() {
        int i10 = this.f82732j;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = this.f82731i.hashCode();
        this.f82732j = iHashCode;
        return iHashCode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f82731i.isEmpty();
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return false;
    }

    @Override // com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    /* JADX INFO: renamed from: l */
    public mb<E> iterator() {
        return o7.e0(this.f82731i.iterator());
    }

    @Override // com.google.common.collect.y6, com.google.common.collect.g6
    @com.google.common.annotations.d
    Object n() {
        return new b(this.f82731i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f82731i.size();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return this.f82731i.toString();
    }

    private j6(EnumSet<E> delegate) {
        this.f82731i = delegate;
    }
}