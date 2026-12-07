package com.google.common.collect;

import com.google.common.collect.o7;
import com.google.common.collect.t3;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: TreeRangeSet.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
public class kb<C extends Comparable<?>> extends k<C> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.google.common.annotations.e
    final NavigableMap<t3<C>, e9<C>> f82811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Set<e9<C>> f82812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Set<e9<C>> f82813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient h9<C> f82814d;

    /* JADX INFO: compiled from: TreeRangeSet.java */
    final class b extends u4<e9<C>> implements Set<e9<C>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Collection<e9<C>> f82815a;

        b(Collection<e9<C>> delegate) {
            this.f82815a = delegate;
        }

        @Override // com.google.common.collect.u4, com.google.common.collect.l5
        /* JADX INFO: renamed from: O4 */
        protected Object P4() {
            return this.f82815a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.u4
        /* JADX INFO: renamed from: P4 */
        public Collection<e9<C>> b5() {
            return this.f82815a;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@tb.a Object o10) {
            return y9.g(this, o10);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return y9.k(this);
        }
    }

    /* JADX INFO: compiled from: TreeRangeSet.java */
    private final class c extends kb<C> {
        c() {
            super(new d(kb.this.f82811a));
        }

        @Override // com.google.common.collect.kb, com.google.common.collect.k, com.google.common.collect.h9
        public void a(e9<C> rangeToRemove) {
            kb.this.o(rangeToRemove);
        }

        @Override // com.google.common.collect.kb, com.google.common.collect.k, com.google.common.collect.h9
        public boolean b(C value) {
            return !kb.this.b(value);
        }

        @Override // com.google.common.collect.kb, com.google.common.collect.h9
        public h9<C> d() {
            return kb.this;
        }

        @Override // com.google.common.collect.kb, com.google.common.collect.k, com.google.common.collect.h9
        public void o(e9<C> rangeToAdd) {
            kb.this.a(rangeToAdd);
        }
    }

    /* JADX INFO: compiled from: TreeRangeSet.java */
    private static final class d<C extends Comparable<?>> extends j<t3<C>, e9<C>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final NavigableMap<t3<C>, e9<C>> f82818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final NavigableMap<t3<C>, e9<C>> f82819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e9<t3<C>> f82820c;

        /* JADX INFO: compiled from: TreeRangeSet.java */
        class a extends com.google.common.collect.c<Map.Entry<t3<C>, e9<C>>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            t3<C> f82821c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ t3 f82822d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b9 f82823e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ d f82824f;

            a(final d this$0, final t3 val$firstComplementRangeLowerBound, final b9 val$positiveItr) {
                this.f82822d = val$firstComplementRangeLowerBound;
                this.f82823e = val$positiveItr;
                this.f82824f = this$0;
                this.f82821c = val$firstComplementRangeLowerBound;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<t3<C>, e9<C>> a() {
                e9 e9VarK;
                if (this.f82824f.f82820c.f82559b.k(this.f82821c) || this.f82821c == t3.b.f83316c) {
                    b();
                    return null;
                }
                if (this.f82823e.hasNext()) {
                    e9 e9Var = (e9) this.f82823e.next();
                    e9VarK = e9.k(this.f82821c, e9Var.f82558a);
                    this.f82821c = e9Var.f82559b;
                } else {
                    e9VarK = e9.k(this.f82821c, t3.b.f83316c);
                    this.f82821c = t3.b.f83316c;
                }
                return new h6(e9VarK.f82558a, e9VarK);
            }
        }

        /* JADX INFO: compiled from: TreeRangeSet.java */
        class b extends com.google.common.collect.c<Map.Entry<t3<C>, e9<C>>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            t3<C> f82825c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ t3 f82826d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b9 f82827e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ d f82828f;

            b(final d this$0, final t3 val$firstComplementRangeUpperBound, final b9 val$positiveItr) {
                this.f82826d = val$firstComplementRangeUpperBound;
                this.f82827e = val$positiveItr;
                this.f82828f = this$0;
                this.f82825c = val$firstComplementRangeUpperBound;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<t3<C>, e9<C>> a() {
                if (this.f82825c == t3.d.f83319c) {
                    b();
                    return null;
                }
                if (this.f82827e.hasNext()) {
                    e9 e9Var = (e9) this.f82827e.next();
                    e9 e9VarK = e9.k(e9Var.f82559b, this.f82825c);
                    this.f82825c = e9Var.f82558a;
                    if (this.f82828f.f82820c.f82558a.k(e9VarK.f82558a)) {
                        return new h6(e9VarK.f82558a, e9VarK);
                    }
                } else if (this.f82828f.f82820c.f82558a.k(t3.d.f83319c)) {
                    e9 e9VarK2 = e9.k(t3.d.f83319c, this.f82825c);
                    this.f82825c = t3.d.f83319c;
                    return new h6(t3.d.f83319c, e9VarK2);
                }
                b();
                return null;
            }
        }

        d(NavigableMap<t3<C>, e9<C>> positiveRangesByLowerBound) {
            this(positiveRangesByLowerBound, e9.a());
        }

        private NavigableMap<t3<C>, e9<C>> h(e9<t3<C>> subWindow) {
            if (!this.f82820c.t(subWindow)) {
                return b7.k0();
            }
            return new d(this.f82818a, subWindow.s(this.f82820c));
        }

        @Override // com.google.common.collect.a8.a0
        Iterator<Map.Entry<t3<C>, e9<C>>> a() {
            Collection<e9<C>> collectionValues;
            t3 t3Var;
            if (this.f82820c.q()) {
                collectionValues = this.f82819b.tailMap((t3) this.f82820c.f82558a.i(), this.f82820c.f82558a.m() == x.CLOSED).values();
            } else {
                collectionValues = this.f82819b.values();
            }
            b9 b9VarS = o7.S(collectionValues.iterator());
            if (this.f82820c.i(t3.d.f83319c) && (!b9VarS.hasNext() || ((e9) b9VarS.peek()).f82558a != t3.d.f83319c)) {
                t3Var = t3.d.f83319c;
            } else {
                if (!b9VarS.hasNext()) {
                    return o7.k.f83112d;
                }
                t3Var = ((e9) b9VarS.next()).f82559b;
            }
            return new a(this, t3Var, b9VarS);
        }

        @Override // com.google.common.collect.j
        Iterator<Map.Entry<t3<C>, e9<C>>> b() {
            t3<C> t3VarHigherKey;
            b9 b9VarS = o7.S(this.f82819b.headMap(this.f82820c.r() ? (t3) this.f82820c.f82559b.i() : t3.b.f83316c, this.f82820c.r() && this.f82820c.f82559b.n() == x.CLOSED).descendingMap().values().iterator());
            if (b9VarS.hasNext()) {
                t3VarHigherKey = ((e9) b9VarS.peek()).f82559b == t3.b.f83316c ? ((e9) b9VarS.next()).f82558a : this.f82818a.higherKey(((e9) b9VarS.peek()).f82559b);
            } else {
                if (!this.f82820c.i(t3.d.f83319c) || this.f82818a.containsKey(t3.d.f83319c)) {
                    return o7.k.f83112d;
                }
                t3VarHigherKey = this.f82818a.higherKey(t3.d.f83319c);
            }
            return new b(this, (t3) com.google.common.base.b0.a(t3VarHigherKey, t3.b.f83316c), b9VarS);
        }

        @Override // java.util.SortedMap
        public Comparator<? super t3<C>> comparator() {
            return s8.f83305e;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return get(key) != null;
        }

        @Override // com.google.common.collect.j, java.util.AbstractMap, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public e9<C> get(@tb.a Object key) {
            if (key instanceof t3) {
                try {
                    t3<C> t3Var = (t3) key;
                    Map.Entry<t3<C>, e9<C>> entryFirstEntry = tailMap(t3Var, true).firstEntry();
                    if (entryFirstEntry != null && entryFirstEntry.getKey().equals(t3Var)) {
                        return entryFirstEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public NavigableMap<t3<C>, e9<C>> headMap(t3<C> toKey, boolean inclusive) {
            return h(e9.H(toKey, x.b(inclusive)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap<t3<C>, e9<C>> subMap(t3<C> fromKey, boolean fromInclusive, t3<C> toKey, boolean toInclusive) {
            return h(e9.B(fromKey, x.b(fromInclusive), toKey, x.b(toInclusive)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableMap<t3<C>, e9<C>> tailMap(t3<C> fromKey, boolean inclusive) {
            return h(e9.l(fromKey, x.b(inclusive)));
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return o7.Y(a());
        }

        private d(NavigableMap<t3<C>, e9<C>> positiveRangesByLowerBound, e9<t3<C>> window) {
            this.f82818a = positiveRangesByLowerBound;
            this.f82819b = new e(positiveRangesByLowerBound);
            this.f82820c = window;
        }
    }

    /* JADX INFO: compiled from: TreeRangeSet.java */
    private final class f extends kb<C> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final e9<C> f82835e;

        /* JADX WARN: Illegal instructions before constructor call */
        f(e9<C> restriction) {
            super(new g(e9.a(), restriction, kb.this.f82811a));
            this.f82835e = restriction;
        }

        @Override // com.google.common.collect.kb, com.google.common.collect.k, com.google.common.collect.h9
        public void a(e9<C> rangeToRemove) {
            if (rangeToRemove.t(this.f82835e)) {
                kb.this.a(rangeToRemove.s(this.f82835e));
            }
        }

        @Override // com.google.common.collect.kb, com.google.common.collect.k, com.google.common.collect.h9
        public boolean b(C value) {
            return this.f82835e.i(value) && kb.this.b(value);
        }

        @Override // com.google.common.collect.kb, com.google.common.collect.k, com.google.common.collect.h9
        public void clear() {
            kb.this.a(this.f82835e);
        }

        @Override // com.google.common.collect.kb, com.google.common.collect.k, com.google.common.collect.h9
        @tb.a
        public e9<C> h(C value) {
            e9<C> e9VarH;
            if (this.f82835e.i(value) && (e9VarH = kb.this.h(value)) != null) {
                return e9VarH.s(this.f82835e);
            }
            return null;
        }

        @Override // com.google.common.collect.kb, com.google.common.collect.k, com.google.common.collect.h9
        public boolean i(e9<C> range) {
            e9 e9VarV;
            return (this.f82835e.u() || !this.f82835e.n(range) || (e9VarV = kb.this.v(range)) == null || e9VarV.s(this.f82835e).u()) ? false : true;
        }

        @Override // com.google.common.collect.kb, com.google.common.collect.h9
        public h9<C> k(e9<C> view) {
            return view.n(this.f82835e) ? this : view.t(this.f82835e) ? new f(this.f82835e.s(view)) : x6.E();
        }

        @Override // com.google.common.collect.kb, com.google.common.collect.k, com.google.common.collect.h9
        public void o(e9<C> rangeToAdd) {
            com.google.common.base.j0.y(this.f82835e.n(rangeToAdd), "Cannot add range %s to subRangeSet(%s)", rangeToAdd, this.f82835e);
            kb.this.o(rangeToAdd);
        }
    }

    /* JADX INFO: compiled from: TreeRangeSet.java */
    private static final class g<C extends Comparable<?>> extends j<t3<C>, e9<C>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e9<t3<C>> f82837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e9<C> f82838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final NavigableMap<t3<C>, e9<C>> f82839c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final NavigableMap<t3<C>, e9<C>> f82840d;

        /* JADX INFO: compiled from: TreeRangeSet.java */
        class a extends com.google.common.collect.c<Map.Entry<t3<C>, e9<C>>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f82841c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ t3 f82842d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ g f82843e;

            a(final g this$0, final Iterator val$completeRangeItr, final t3 val$upperBoundOnLowerBounds) {
                this.f82841c = val$completeRangeItr;
                this.f82842d = val$upperBoundOnLowerBounds;
                this.f82843e = this$0;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<t3<C>, e9<C>> a() {
                if (!this.f82841c.hasNext()) {
                    b();
                    return null;
                }
                e9 e9Var = (e9) this.f82841c.next();
                if (this.f82842d.k(e9Var.f82558a)) {
                    b();
                    return null;
                }
                e9 e9VarS = e9Var.s(this.f82843e.f82838b);
                return new h6(e9VarS.f82558a, e9VarS);
            }
        }

        /* JADX INFO: compiled from: TreeRangeSet.java */
        class b extends com.google.common.collect.c<Map.Entry<t3<C>, e9<C>>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f82844c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ g f82845d;

            b(final g this$0, final Iterator val$completeRangeItr) {
                this.f82844c = val$completeRangeItr;
                this.f82845d = this$0;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<t3<C>, e9<C>> a() {
                if (!this.f82844c.hasNext()) {
                    b();
                    return null;
                }
                e9 e9Var = (e9) this.f82844c.next();
                if (this.f82845d.f82838b.f82558a.compareTo(e9Var.f82559b) >= 0) {
                    b();
                    return null;
                }
                e9 e9VarS = e9Var.s(this.f82845d.f82838b);
                if (this.f82845d.f82837a.i(e9VarS.f82558a)) {
                    return new h6(e9VarS.f82558a, e9VarS);
                }
                b();
                return null;
            }
        }

        private NavigableMap<t3<C>, e9<C>> i(e9<t3<C>> window) {
            return !window.t(this.f82837a) ? b7.k0() : new g(this.f82837a.s(window), this.f82838b, this.f82839c);
        }

        @Override // com.google.common.collect.a8.a0
        Iterator<Map.Entry<t3<C>, e9<C>>> a() {
            Iterator<e9<C>> it;
            if (this.f82838b.u()) {
                return o7.k.f83112d;
            }
            if (this.f82837a.f82559b.k(this.f82838b.f82558a)) {
                return o7.k.f83112d;
            }
            if (this.f82837a.f82558a.k(this.f82838b.f82558a)) {
                it = this.f82840d.tailMap(this.f82838b.f82558a, false).values().iterator();
            } else {
                it = this.f82839c.tailMap((t3) this.f82837a.f82558a.i(), this.f82837a.f82558a.m() == x.CLOSED).values().iterator();
            }
            return new a(this, it, (t3) s8.f83305e.Z(this.f82837a.f82559b, new t3.e(this.f82838b.f82559b)));
        }

        @Override // com.google.common.collect.j
        Iterator<Map.Entry<t3<C>, e9<C>>> b() {
            if (this.f82838b.u()) {
                return o7.k.f83112d;
            }
            t3 t3Var = (t3) s8.f83305e.Z(this.f82837a.f82559b, new t3.e(this.f82838b.f82559b));
            return new b(this, this.f82839c.headMap((t3) t3Var.i(), t3Var.n() == x.CLOSED).descendingMap().values().iterator());
        }

        @Override // java.util.SortedMap
        public Comparator<? super t3<C>> comparator() {
            return s8.f83305e;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return get(key) != null;
        }

        @Override // com.google.common.collect.j, java.util.AbstractMap, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public e9<C> get(@tb.a Object key) {
            if (key instanceof t3) {
                try {
                    t3<C> t3Var = (t3) key;
                    if (this.f82837a.i(t3Var) && t3Var.compareTo(this.f82838b.f82558a) >= 0 && t3Var.compareTo(this.f82838b.f82559b) < 0) {
                        if (t3Var.equals(this.f82838b.f82558a)) {
                            e9 e9Var = (e9) a8.S0(this.f82839c.floorEntry(t3Var));
                            if (e9Var != null && e9Var.f82559b.compareTo(this.f82838b.f82558a) > 0) {
                                return e9Var.s(this.f82838b);
                            }
                        } else {
                            e9<C> e9Var2 = this.f82839c.get(t3Var);
                            if (e9Var2 != null) {
                                return e9Var2.s(this.f82838b);
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap<t3<C>, e9<C>> headMap(t3<C> toKey, boolean inclusive) {
            return i(e9.H(toKey, x.b(inclusive)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public NavigableMap<t3<C>, e9<C>> subMap(t3<C> fromKey, boolean fromInclusive, t3<C> toKey, boolean toInclusive) {
            return i(e9.B(fromKey, x.b(fromInclusive), toKey, x.b(toInclusive)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableMap<t3<C>, e9<C>> tailMap(t3<C> fromKey, boolean inclusive) {
            return i(e9.l(fromKey, x.b(inclusive)));
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return o7.Y(a());
        }

        private g(e9<t3<C>> lowerBoundWindow, e9<C> restriction, NavigableMap<t3<C>, e9<C>> rangesByLowerBound) {
            lowerBoundWindow.getClass();
            this.f82837a = lowerBoundWindow;
            restriction.getClass();
            this.f82838b = restriction;
            rangesByLowerBound.getClass();
            this.f82839c = rangesByLowerBound;
            this.f82840d = new e(rangesByLowerBound);
        }
    }

    private kb(NavigableMap<t3<C>, e9<C>> rangesByLowerCut) {
        this.f82811a = rangesByLowerCut;
    }

    public static <C extends Comparable<?>> kb<C> s() {
        return new kb<>(new TreeMap());
    }

    public static <C extends Comparable<?>> kb<C> t(h9<C> rangeSet) {
        kb<C> kbVarS = s();
        super.q(rangeSet);
        return kbVarS;
    }

    public static <C extends Comparable<?>> kb<C> u(Iterable<e9<C>> ranges) {
        kb<C> kbVarS = s();
        super.p(ranges);
        return kbVarS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tb.a
    public e9<C> v(e9<C> range) {
        range.getClass();
        Map.Entry<t3<C>, e9<C>> entryFloorEntry = this.f82811a.floorEntry(range.f82558a);
        if (entryFloorEntry == null || !entryFloorEntry.getValue().n(range)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    private void w(e9<C> range) {
        if (range.u()) {
            this.f82811a.remove(range.f82558a);
        } else {
            this.f82811a.put(range.f82558a, range);
        }
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public void a(e9<C> rangeToRemove) {
        rangeToRemove.getClass();
        if (rangeToRemove.u()) {
            return;
        }
        Map.Entry<t3<C>, e9<C>> entryLowerEntry = this.f82811a.lowerEntry(rangeToRemove.f82558a);
        if (entryLowerEntry != null) {
            e9<C> value = entryLowerEntry.getValue();
            if (value.f82559b.compareTo(rangeToRemove.f82558a) >= 0) {
                if (rangeToRemove.r() && value.f82559b.compareTo(rangeToRemove.f82559b) >= 0) {
                    w(e9.k(rangeToRemove.f82559b, value.f82559b));
                }
                w(e9.k(value.f82558a, rangeToRemove.f82558a));
            }
        }
        Map.Entry<t3<C>, e9<C>> entryFloorEntry = this.f82811a.floorEntry(rangeToRemove.f82559b);
        if (entryFloorEntry != null) {
            e9<C> value2 = entryFloorEntry.getValue();
            if (rangeToRemove.r() && value2.f82559b.compareTo(rangeToRemove.f82559b) >= 0) {
                w(e9.k(rangeToRemove.f82559b, value2.f82559b));
            }
        }
        this.f82811a.subMap(rangeToRemove.f82558a, rangeToRemove.f82559b).clear();
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ boolean b(Comparable value) {
        return super.b(value);
    }

    @Override // com.google.common.collect.h9
    public e9<C> c() {
        Map.Entry<t3<C>, e9<C>> entryFirstEntry = this.f82811a.firstEntry();
        Map.Entry<t3<C>, e9<C>> entryLastEntry = this.f82811a.lastEntry();
        if (entryFirstEntry == null || entryLastEntry == null) {
            throw new NoSuchElementException();
        }
        return e9.k(entryFirstEntry.getValue().f82558a, entryLastEntry.getValue().f82559b);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.h9
    public h9<C> d() {
        h9<C> h9Var = this.f82814d;
        if (h9Var != null) {
            return h9Var;
        }
        c cVar = new c();
        this.f82814d = cVar;
        return cVar;
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public boolean e(e9<C> range) {
        range.getClass();
        Map.Entry<t3<C>, e9<C>> entryCeilingEntry = this.f82811a.ceilingEntry(range.f82558a);
        if (entryCeilingEntry != null && entryCeilingEntry.getValue().t(range) && !entryCeilingEntry.getValue().s(range).u()) {
            return true;
        }
        Map.Entry<t3<C>, e9<C>> entryLowerEntry = this.f82811a.lowerEntry(range.f82558a);
        return (entryLowerEntry == null || !entryLowerEntry.getValue().t(range) || entryLowerEntry.getValue().s(range).u()) ? false : true;
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ boolean equals(@tb.a Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ void f(Iterable ranges) {
        super.f(ranges);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ boolean g(h9 other) {
        return super.g(other);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    @tb.a
    public e9<C> h(C value) {
        value.getClass();
        Map.Entry<t3<C>, e9<C>> entryFloorEntry = this.f82811a.floorEntry(new t3.e(value));
        if (entryFloorEntry == null || !entryFloorEntry.getValue().i(value)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public boolean i(e9<C> range) {
        range.getClass();
        Map.Entry<t3<C>, e9<C>> entryFloorEntry = this.f82811a.floorEntry(range.f82558a);
        return entryFloorEntry != null && entryFloorEntry.getValue().n(range);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ boolean j(Iterable ranges) {
        return super.j(ranges);
    }

    @Override // com.google.common.collect.h9
    public h9<C> k(e9<C> view) {
        return view.equals(e9.a()) ? this : new f(view);
    }

    @Override // com.google.common.collect.h9
    public Set<e9<C>> l() {
        Set<e9<C>> set = this.f82813c;
        if (set != null) {
            return set;
        }
        b bVar = new b(this.f82811a.descendingMap().values());
        this.f82813c = bVar;
        return bVar;
    }

    @Override // com.google.common.collect.h9
    public Set<e9<C>> m() {
        Set<e9<C>> set = this.f82812b;
        if (set != null) {
            return set;
        }
        b bVar = new b(this.f82811a.values());
        this.f82812b = bVar;
        return bVar;
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ void n(h9 other) {
        super.n(other);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public void o(e9<C> rangeToAdd) {
        rangeToAdd.getClass();
        if (rangeToAdd.u()) {
            return;
        }
        t3<C> t3Var = rangeToAdd.f82558a;
        t3<C> t3Var2 = rangeToAdd.f82559b;
        Map.Entry<t3<C>, e9<C>> entryLowerEntry = this.f82811a.lowerEntry(t3Var);
        if (entryLowerEntry != null) {
            e9<C> value = entryLowerEntry.getValue();
            if (value.f82559b.compareTo(t3Var) >= 0) {
                if (value.f82559b.compareTo(t3Var2) >= 0) {
                    t3Var2 = value.f82559b;
                }
                t3Var = value.f82558a;
            }
        }
        Map.Entry<t3<C>, e9<C>> entryFloorEntry = this.f82811a.floorEntry(t3Var2);
        if (entryFloorEntry != null) {
            e9<C> value2 = entryFloorEntry.getValue();
            if (value2.f82559b.compareTo(t3Var2) >= 0) {
                t3Var2 = value2.f82559b;
            }
        }
        this.f82811a.subMap(t3Var, t3Var2).clear();
        w(e9.k(t3Var, t3Var2));
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ void p(Iterable ranges) {
        super.p(ranges);
    }

    @Override // com.google.common.collect.k, com.google.common.collect.h9
    public /* bridge */ /* synthetic */ void q(h9 other) {
        super.q(other);
    }

    /* JADX INFO: compiled from: TreeRangeSet.java */
    @com.google.common.annotations.e
    static final class e<C extends Comparable<?>> extends j<t3<C>, e9<C>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final NavigableMap<t3<C>, e9<C>> f82829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e9<t3<C>> f82830b;

        /* JADX INFO: compiled from: TreeRangeSet.java */
        class a extends com.google.common.collect.c<Map.Entry<t3<C>, e9<C>>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Iterator f82831c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e f82832d;

            a(final e this$0, final Iterator val$backingItr) {
                this.f82831c = val$backingItr;
                this.f82832d = this$0;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<t3<C>, e9<C>> a() {
                if (!this.f82831c.hasNext()) {
                    b();
                    return null;
                }
                e9 e9Var = (e9) this.f82831c.next();
                if (!this.f82832d.f82830b.f82559b.k(e9Var.f82559b)) {
                    return new h6(e9Var.f82559b, e9Var);
                }
                b();
                return null;
            }
        }

        /* JADX INFO: compiled from: TreeRangeSet.java */
        class b extends com.google.common.collect.c<Map.Entry<t3<C>, e9<C>>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b9 f82833c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e f82834d;

            b(final e this$0, final b9 val$backingItr) {
                this.f82833c = val$backingItr;
                this.f82834d = this$0;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<t3<C>, e9<C>> a() {
                if (!this.f82833c.hasNext()) {
                    b();
                    return null;
                }
                e9 e9Var = (e9) this.f82833c.next();
                if (this.f82834d.f82830b.f82558a.k(e9Var.f82559b)) {
                    return new h6(e9Var.f82559b, e9Var);
                }
                b();
                return null;
            }
        }

        e(NavigableMap<t3<C>, e9<C>> rangesByLowerBound) {
            this.f82829a = rangesByLowerBound;
            this.f82830b = e9.a();
        }

        private NavigableMap<t3<C>, e9<C>> h(e9<t3<C>> window) {
            return window.t(this.f82830b) ? new e(this.f82829a, window.s(this.f82830b)) : b7.k0();
        }

        @Override // com.google.common.collect.a8.a0
        Iterator<Map.Entry<t3<C>, e9<C>>> a() {
            Map.Entry<t3<C>, e9<C>> entryLowerEntry;
            Iterator<e9<C>> it = (this.f82830b.q() && (entryLowerEntry = this.f82829a.lowerEntry((t3) this.f82830b.f82558a.i())) != null) ? this.f82830b.f82558a.k(entryLowerEntry.getValue().f82559b) ? this.f82829a.tailMap(entryLowerEntry.getKey(), true).values().iterator() : this.f82829a.tailMap((t3) this.f82830b.f82558a.i(), true).values().iterator() : this.f82829a.values().iterator();
            return new a(this, it);
        }

        @Override // com.google.common.collect.j
        Iterator<Map.Entry<t3<C>, e9<C>>> b() {
            b9 b9VarS = o7.S((this.f82830b.r() ? this.f82829a.headMap((t3) this.f82830b.f82559b.i(), false).descendingMap().values() : this.f82829a.descendingMap().values()).iterator());
            if (b9VarS.hasNext() && this.f82830b.f82559b.k(((e9) b9VarS.peek()).f82559b)) {
                b9VarS.next();
            }
            return new b(this, b9VarS);
        }

        @Override // java.util.SortedMap
        public Comparator<? super t3<C>> comparator() {
            return s8.f83305e;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return get(key) != null;
        }

        @Override // com.google.common.collect.j, java.util.AbstractMap, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public e9<C> get(@tb.a Object key) {
            Map.Entry<t3<C>, e9<C>> entryLowerEntry;
            if (key instanceof t3) {
                try {
                    t3<C> t3Var = (t3) key;
                    if (this.f82830b.i(t3Var) && (entryLowerEntry = this.f82829a.lowerEntry(t3Var)) != null && entryLowerEntry.getValue().f82559b.equals(t3Var)) {
                        return entryLowerEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public NavigableMap<t3<C>, e9<C>> headMap(t3<C> toKey, boolean inclusive) {
            return h(e9.H(toKey, x.b(inclusive)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap<t3<C>, e9<C>> subMap(t3<C> fromKey, boolean fromInclusive, t3<C> toKey, boolean toInclusive) {
            return h(e9.B(fromKey, x.b(fromInclusive), toKey, x.b(toInclusive)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableMap<t3<C>, e9<C>> tailMap(t3<C> fromKey, boolean inclusive) {
            return h(e9.l(fromKey, x.b(inclusive)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f82830b.equals(e9.a()) ? this.f82829a.isEmpty() : !((com.google.common.collect.c) a()).hasNext();
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f82830b.equals(e9.a()) ? this.f82829a.size() : o7.Y(a());
        }

        private e(NavigableMap<t3<C>, e9<C>> rangesByLowerBound, e9<t3<C>> upperBoundWindow) {
            this.f82829a = rangesByLowerBound;
            this.f82830b = upperBoundWindow;
        }
    }
}