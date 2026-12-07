package com.google.common.collect;

import com.google.common.collect.p8;
import com.google.common.collect.q8;
import java.util.Collection;
import java.util.Comparator;
import java.util.NavigableSet;

/* JADX INFO: compiled from: UnmodifiableSortedMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
final class ob<E> extends q8.m<E> implements fa<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f83131f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient ob<E> f83132e;

    ob(fa<E> delegate) {
        super(delegate);
    }

    @Override // com.google.common.collect.fa
    public fa<E> K1() {
        ob<E> obVar = this.f83132e;
        if (obVar != null) {
            return obVar;
        }
        ob<E> obVar2 = new ob<>((p8) ((fa) this.f83233a).K1());
        obVar2.f83132e = this;
        this.f83132e = obVar2;
        return obVar2;
    }

    @Override // com.google.common.collect.fa
    public fa<E> N3(@a9 E lowerBound, x lowerBoundType, @a9 E upperBound, x upperBoundType) {
        return q8.C(((fa) this.f83233a).N3(lowerBound, lowerBoundType, upperBound, upperBoundType));
    }

    @Override // com.google.common.collect.q8.m, com.google.common.collect.i5, com.google.common.collect.u4, com.google.common.collect.l5
    /* JADX INFO: renamed from: O4 */
    protected Object P4() {
        return (fa) this.f83233a;
    }

    @Override // com.google.common.collect.q8.m, com.google.common.collect.i5, com.google.common.collect.u4
    protected Collection P4() {
        return (fa) this.f83233a;
    }

    @Override // com.google.common.collect.fa
    public fa<E> a2(@a9 E upperBound, x boundType) {
        return q8.C(((fa) this.f83233a).a2(upperBound, boundType));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.q8.m, com.google.common.collect.i5
    /* JADX INFO: renamed from: b5 */
    public p8 P4() {
        return (fa) this.f83233a;
    }

    @Override // com.google.common.collect.fa, com.google.common.collect.ba
    public Comparator<? super E> comparator() {
        return ((fa) this.f83233a).comparator();
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> firstEntry() {
        return ((fa) this.f83233a).firstEntry();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.q8.m
    /* JADX INFO: renamed from: l5, reason: merged with bridge method [inline-methods] */
    public NavigableSet<E> k5() {
        return y9.P(((fa) this.f83233a).d());
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> lastEntry() {
        return ((fa) this.f83233a).lastEntry();
    }

    protected fa<E> m5() {
        return (fa) this.f83233a;
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.fa
    public fa<E> t4(@a9 E lowerBound, x boundType) {
        return q8.C(((fa) this.f83233a).t4(lowerBound, boundType));
    }

    @Override // com.google.common.collect.q8.m, com.google.common.collect.i5, com.google.common.collect.p8
    public NavigableSet<E> d() {
        return (NavigableSet) super.d();
    }
}