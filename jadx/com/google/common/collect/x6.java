package com.google.common.collect;

import com.google.common.collect.da;
import com.google.common.collect.k6;
import com.google.common.collect.o7;
import com.google.common.collect.t3;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Collector;

/* JADX INFO: compiled from: ImmutableRangeSet.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
public final class x6<C extends Comparable> extends k<C> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final x6<Comparable<?>> f83516c = new x6<>(k6.I());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x6<Comparable<?>> f83517d = new x6<>(k6.J(e9.a()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient k6<e9<C>> f83518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient x6<C> f83519b;

    /* JADX INFO: compiled from: ImmutableRangeSet.java */
    class a extends k6<e9<C>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f83520f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f83521g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ e9 f83522h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ x6 f83523i;

        a(final x6 this$0, final int val$length, final int val$fromIndex, final e9 val$range) {
            this.f83520f = val$length;
            this.f83521g = val$fromIndex;
            this.f83522h = val$range;
            this.f83523i = this$0;
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return true;
        }

        @Override // com.google.common.collect.k6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public e9<C> get(int index) {
            com.google.common.base.j0.C(index, this.f83520f);
            return (index == 0 || index == this.f83520f + (-1)) ? ((e9) this.f83523i.f83518a.get(index + this.f83521g)).s(this.f83522h) : (e9) this.f83523i.f83518a.get(index + this.f83521g);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83520f;
        }
    }

    /* JADX INFO: compiled from: ImmutableRangeSet.java */
    private final class b extends i7<C> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final y3<C> f83524l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @z5.b
        @tb.a
        private transient Integer f83525m;

        /* JADX INFO: compiled from: ImmutableRangeSet.java */
        class a extends com.google.common.collect.c<C> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator<e9<C>> f83527c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Iterator<C> f83528d = o7.k.f83112d;

            a() {
                this.f83527c = x6.this.f83518a.iterator();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public C a() {
                while (!this.f83528d.hasNext()) {
                    if (!this.f83527c.hasNext()) {
                        b();
                        return null;
                    }
                    this.f83528d = r3.d1(this.f83527c.next(), b.this.f83524l).iterator();
                }
                return this.f83528d.next();
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.x6$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImmutableRangeSet.java */
        class C0882b extends com.google.common.collect.c<C> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator<e9<C>> f83530c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Iterator<C> f83531d = o7.k.f83112d;

            C0882b() {
                this.f83530c = x6.this.f83518a.f0().iterator();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public C a() {
                while (!this.f83531d.hasNext()) {
                    if (!this.f83530c.hasNext()) {
                        b();
                        return null;
                    }
                    this.f83531d = r3.d1(this.f83530c.next(), b.this.f83524l).descendingIterator();
                }
                return this.f83531d.next();
            }
        }

        b(y3<C> domain) {
            super(s8.f83305e);
            this.f83524l = domain;
        }

        @com.google.common.annotations.d
        private void m(ObjectInputStream stream) throws InvalidObjectException {
            throw new InvalidObjectException("Use SerializedForm");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.i7
        /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
        public i7<C> y0(C toElement, boolean inclusive) {
            return b1(e9.H(toElement, x.b(inclusive)));
        }

        i7<C> b1(e9<C> range) {
            return x6.this.k(range).v(this.f83524l);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.i7
        /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
        public i7<C> S0(C fromElement, boolean fromInclusive, C toElement, boolean toInclusive) {
            return (fromInclusive || toInclusive || e9.h(fromElement, toElement) != 0) ? b1(e9.B(fromElement, x.b(fromInclusive), toElement, x.b(toInclusive))) : q9.f83236m;
        }

        @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            if (o10 == null) {
                return false;
            }
            try {
                return x6.this.b((Comparable) o10);
            } catch (ClassCastException unused) {
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.i7
        /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
        public i7<C> V0(C fromElement, boolean inclusive) {
            return b1(e9.l(fromElement, x.b(inclusive)));
        }

        @Override // com.google.common.collect.i7, java.util.NavigableSet
        @com.google.common.annotations.c("NavigableSet")
        public Iterator descendingIterator() {
            return new C0882b();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.i7
        int indexOf(@tb.a Object target) {
            if (!contains(target)) {
                return -1;
            }
            Objects.requireNonNull(target);
            Comparable comparable = (Comparable) target;
            mb it = x6.this.f83518a.iterator();
            long size = 0;
            while (it.hasNext()) {
                e9 e9Var = (e9) it.next();
                if (e9Var.i(comparable)) {
                    return com.google.common.primitives.l.A(size + ((long) r3.d1(e9Var, this.f83524l).indexOf(comparable)));
                }
                size += (long) r3.d1(e9Var, this.f83524l).size();
            }
            throw new AssertionError("impossible");
        }

        @Override // com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
        public Iterator iterator() {
            return new a();
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return x6.this.f83518a.j();
        }

        @Override // com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6
        /* JADX INFO: renamed from: l */
        public mb<C> iterator() {
            return new a();
        }

        @Override // com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6
        @com.google.common.annotations.d
        Object n() {
            return new c(x6.this.f83518a, this.f83524l);
        }

        @Override // com.google.common.collect.i7
        i7<C> q0() {
            return new w3(this);
        }

        @Override // com.google.common.collect.i7
        @com.google.common.annotations.c("NavigableSet")
        /* JADX INFO: renamed from: r0 */
        public mb<C> descendingIterator() {
            return new C0882b();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Integer numValueOf = this.f83525m;
            if (numValueOf == null) {
                mb it = x6.this.f83518a.iterator();
                long size = 0;
                while (it.hasNext()) {
                    size += (long) r3.d1((e9) it.next(), this.f83524l).size();
                    if (size >= 2147483647L) {
                        break;
                    }
                }
                numValueOf = Integer.valueOf(com.google.common.primitives.l.A(size));
                this.f83525m = numValueOf;
            }
            return numValueOf.intValue();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return x6.this.f83518a.toString();
        }
    }

    /* JADX INFO: compiled from: ImmutableRangeSet.java */
    private static class c<C extends Comparable> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k6<e9<C>> f83533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y3<C> f83534b;

        c(k6<e9<C>> ranges, y3<C> domain) {
            this.f83533a = ranges;
            this.f83534b = domain;
        }

        Object a() {
            return new x6(this.f83533a).v(this.f83534b);
        }
    }

    /* JADX INFO: compiled from: ImmutableRangeSet.java */
    public static class d<C extends Comparable<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<e9<C>> f83535a = new ArrayList();

        @y5.a
        public d<C> a(e9<C> range) {
            com.google.common.base.j0.u(!range.u(), "range must not be empty, but was %s", range);
            this.f83535a.add(range);
            return this;
        }

        @y5.a
        public d<C> b(h9<C> ranges) {
            return c(ranges.m());
        }

        @y5.a
        public d<C> c(Iterable<e9<C>> ranges) {
            Iterator<e9<C>> it = ranges.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }

        public x6<C> d() {
            k6.a aVar = new k6.a(this.f83535a.size());
            Collections.sort(this.f83535a, e9.C());
            b9 b9VarS = o7.S(this.f83535a.iterator());
            while (b9VarS.hasNext()) {
                e9 e9VarF = (e9) b9VarS.next();
                while (b9VarS.hasNext()) {
                    e9 e9Var = (e9) b9VarS.peek();
                    if (e9VarF.t(e9Var)) {
                        com.google.common.base.j0.y(e9VarF.s(e9Var).u(), "Overlapping ranges not permitted but found %s overlapping %s", e9VarF, e9Var);
                        e9VarF = e9VarF.F((e9) b9VarS.next());
                    }
                }
                aVar.j(e9VarF);
            }
            k6 k6VarE = aVar.l();
            return k6VarE.isEmpty() ? x6.E() : (k6VarE.size() == 1 && ((e9) o7.J(k6VarE.iterator())).equals(e9.a())) ? x6.s() : new x6<>(k6VarE);
        }

        @y5.a
        d<C> e(d<C> builder) {
            c(builder.f83535a);
            return this;
        }
    }

    /* JADX INFO: compiled from: ImmutableRangeSet.java */
    private final class e extends k6<e9<C>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f83536f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f83537g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f83538h;

        /* JADX WARN: Multi-variable type inference failed */
        e() {
            boolean zQ = ((e9) x6.this.f83518a.get(0)).q();
            this.f83536f = zQ;
            boolean zR = ((e9) n7.w(x6.this.f83518a)).r();
            this.f83537g = zR;
            int size = x6.this.f83518a.size();
            size = zQ ? size : size - 1;
            this.f83538h = zR ? size + 1 : size;
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return true;
        }

        @Override // com.google.common.collect.k6, com.google.common.collect.g6
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public e9<C> get(int i10) {
            com.google.common.base.j0.C(i10, this.f83538h);
            return e9.k(this.f83536f ? i10 == 0 ? t3.d.f83319c : ((e9) x6.this.f83518a.get(i10 - 1)).f82559b : ((e9) x6.this.f83518a.get(i10)).f82559b, (this.f83537g && i10 == this.f83538h + (-1)) ? t3.b.f83316c : ((e9) x6.this.f83518a.get(i10 + (!this.f83536f ? 1 : 0))).f82558a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83538h;
        }
    }

    /* JADX INFO: compiled from: ImmutableRangeSet.java */
    private static final class f<C extends Comparable> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k6<e9<C>> f83540a;

        f(k6<e9<C>> ranges) {
            this.f83540a = ranges;
        }

        Object a() {
            return this.f83540a.isEmpty() ? x6.E() : this.f83540a.equals(k6.J(e9.a())) ? x6.s() : new x6(this.f83540a);
        }
    }

    x6(k6<e9<C>> ranges) {
        this.f83518a = ranges;
    }

    private k6<e9<C>> B(final e9<C> range) {
        if (this.f83518a.isEmpty() || range.u()) {
            return k6.I();
        }
        if (range.n(c())) {
            return this.f83518a;
        }
        int iA = range.q() ? da.a(this.f83518a, new u6(), range.f82558a, da.c.FIRST_AFTER, da.b.NEXT_HIGHER) : 0;
        int iA2 = (range.r() ? da.a(this.f83518a, new v6(), range.f82559b, da.c.FIRST_PRESENT, da.b.NEXT_HIGHER) : this.f83518a.size()) - iA;
        return iA2 == 0 ? k6.I() : new a(this, iA2, iA, range);
    }

    public static <C extends Comparable> x6<C> E() {
        return f83516c;
    }

    public static <C extends Comparable> x6<C> F(e9<C> range) {
        range.getClass();
        return range.u() ? f83516c : range.equals(e9.a()) ? f83517d : new x6<>(k6.J(range));
    }

    @com.google.common.annotations.d
    private void G(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @c6
    public static <E extends Comparable<? super E>> Collector<e9<E>, ?, x6<E>> I() {
        return y2.R();
    }

    public static <C extends Comparable<?>> x6<C> K(Iterable<e9<C>> ranges) {
        return y(kb.u(ranges));
    }

    static <C extends Comparable> x6<C> s() {
        return f83517d;
    }

    public static <C extends Comparable<?>> d<C> w() {
        return new d<>();
    }

    public static <C extends Comparable> x6<C> y(h9<C> rangeSet) {
        rangeSet.getClass();
        if (rangeSet.isEmpty()) {
            return f83516c;
        }
        if (rangeSet.i(e9.a())) {
            return f83517d;
        }
        if (rangeSet instanceof x6) {
            x6<C> x6Var = (x6) rangeSet;
            if (!((x6) x6Var).f83518a.j()) {
                return x6Var;
            }
        }
        return new x6<>(k6.z(rangeSet.m()));
    }

    public static <C extends Comparable<?>> x6<C> z(Iterable<e9<C>> ranges) {
        d dVar = new d();
        dVar.c(ranges);
        return dVar.d();
    }

    public x6<C> A(h9<C> other) {
        kb kbVarT = kb.t(this);
        kbVarT.n(other);
        return y(kbVarT);
    }

    public x6<C> C(h9<C> other) {
        kb kbVarT = kb.t(this);
        kbVarT.n(other.d());
        return y(kbVarT);
    }

    boolean D() {
        return this.f83518a.j();
    }

    @Override // com.google.common.collect.h9
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public x6<C> k(e9<C> range) {
        if (!this.f83518a.isEmpty()) {
            e9<C> e9VarC = c();
            if (range.n(e9VarC)) {
                return this;
            }
            if (range.t(e9VarC)) {
                return new x6<>(B(range));
            }
        }
        return f83516c;
    }

    public x6<C> J(h9<C> other) {
        return K(r4.j(m(), other.m()));
    }

    @com.google.common.annotations.d
    Object L() {
        return new f(this.f83518a);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public void a(e9<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ boolean b(Comparable value) {
        return super.b(value);
    }

    @Override // com.google.common.collect.h9
    public e9<C> c() {
        if (this.f83518a.isEmpty()) {
            throw new NoSuchElementException();
        }
        return e9.k(this.f83518a.get(0).f82558a, this.f83518a.get(r1.size() - 1).f82559b);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public boolean e(e9<C> otherRange) {
        int iB = da.b(this.f83518a, new v6(), otherRange.f82558a, s8.f83305e, da.c.ANY_PRESENT, da.b.NEXT_HIGHER);
        if (iB < this.f83518a.size() && this.f83518a.get(iB).t(otherRange) && !this.f83518a.get(iB).s(otherRange).u()) {
            return true;
        }
        if (iB <= 0) {
            return false;
        }
        int i10 = iB - 1;
        return this.f83518a.get(i10).t(otherRange) && !this.f83518a.get(i10).s(otherRange).u();
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ boolean equals(@tb.a Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public void f(Iterable<e9<C>> other) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ boolean g(h9 other) {
        return super.g(other);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    @tb.a
    public e9<C> h(C value) {
        int iB = da.b(this.f83518a, new v6(), new t3.e(value), s8.f83305e, da.c.ANY_PRESENT, da.b.NEXT_LOWER);
        if (iB != -1) {
            e9<C> e9Var = this.f83518a.get(iB);
            if (e9Var.i(value)) {
                return e9Var;
            }
        }
        return null;
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public boolean i(e9<C> otherRange) {
        int iB = da.b(this.f83518a, new v6(), otherRange.f82558a, s8.f83305e, da.c.ANY_PRESENT, da.b.NEXT_LOWER);
        return iB != -1 && this.f83518a.get(iB).n(otherRange);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public boolean isEmpty() {
        return this.f83518a.isEmpty();
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ boolean j(Iterable ranges) {
        return super.j(ranges);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public void n(h9<C> other) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public void o(e9<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public void p(Iterable<e9<C>> other) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public void q(h9<C> other) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.h9
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public y6<e9<C>> l() {
        return this.f83518a.isEmpty() ? y6.J() : new q9(this.f83518a.f0(), e9.C().l0());
    }

    @Override // com.google.common.collect.h9
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public y6<e9<C>> m() {
        return this.f83518a.isEmpty() ? y6.J() : new q9(this.f83518a, e9.C());
    }

    public i7<C> v(y3<C> domain) {
        domain.getClass();
        if (this.f83518a.isEmpty()) {
            return i7.A0();
        }
        e9 e9VarE = c().e(domain);
        if (!e9VarE.q()) {
            throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
        }
        if (!e9VarE.r()) {
            try {
                domain.e();
            } catch (NoSuchElementException unused) {
                throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
            }
        }
        return new b(domain);
    }

    @Override // com.google.common.collect.h9
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public x6<C> d() {
        x6<C> x6Var = this.f83519b;
        if (x6Var != null) {
            return x6Var;
        }
        if (this.f83518a.isEmpty()) {
            x6<Comparable<?>> x6Var2 = f83517d;
            this.f83519b = x6Var2;
            return x6Var2;
        }
        if (this.f83518a.size() == 1 && this.f83518a.get(0).equals(e9.a())) {
            x6<Comparable<?>> x6Var3 = f83516c;
            this.f83519b = x6Var3;
            return x6Var3;
        }
        x6<C> x6Var4 = new x6<>(new e(), this);
        this.f83519b = x6Var4;
        return x6Var4;
    }

    private x6(k6<e9<C>> ranges, x6<C> complement) {
        this.f83518a = ranges;
        this.f83519b = complement;
    }
}