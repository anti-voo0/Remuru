package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.o7;
import com.google.common.collect.t3;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: TreeRangeMap.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
public final class jb<K extends Comparable, V> implements g9<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g9<Comparable<?>, Object> f82752b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NavigableMap<t3<K>, c<K, V>> f82753a = new TreeMap();

    /* JADX INFO: compiled from: TreeRangeMap.java */
    class a implements g9<Comparable<?>, Object> {
        a() {
        }

        @Override // com.google.common.collect.g9
        public void a(e9<Comparable<?>> range) {
            range.getClass();
        }

        @Override // com.google.common.collect.g9
        public e9<Comparable<?>> c() {
            throw new NoSuchElementException();
        }

        @Override // com.google.common.collect.g9
        public void clear() {
        }

        @Override // com.google.common.collect.g9
        public g9<Comparable<?>, Object> d(e9<Comparable<?>> range) {
            range.getClass();
            return this;
        }

        @Override // com.google.common.collect.g9
        public Map<e9<Comparable<?>>, Object> e() {
            return Collections.EMPTY_MAP;
        }

        @Override // com.google.common.collect.g9
        @tb.a
        public Map.Entry<e9<Comparable<?>>, Object> f(Comparable<?> key) {
            return null;
        }

        @Override // com.google.common.collect.g9
        public Map<e9<Comparable<?>>, Object> g() {
            return Collections.EMPTY_MAP;
        }

        @Override // com.google.common.collect.g9
        public void h(g9<Comparable<?>, ? extends Object> rangeMap) {
            if (!rangeMap.e().isEmpty()) {
                throw new IllegalArgumentException("Cannot putAll(nonEmptyRangeMap) into an empty subRangeMap");
            }
        }

        @Override // com.google.common.collect.g9
        public void i(e9<Comparable<?>> range, Object value) {
            range.getClass();
            throw new IllegalArgumentException("Cannot insert range " + range + " into an empty subRangeMap");
        }

        @Override // com.google.common.collect.g9
        @tb.a
        public Object j(Comparable<?> key) {
            return null;
        }

        @Override // com.google.common.collect.g9
        public void k(e9<Comparable<?>> range, Object value) {
            range.getClass();
            throw new IllegalArgumentException("Cannot insert range " + range + " into an empty subRangeMap");
        }
    }

    /* JADX INFO: compiled from: TreeRangeMap.java */
    private final class b extends a8.a0<e9<K>, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterable<Map.Entry<e9<K>, V>> f82754a;

        b(Iterable<c<K, V>> entryIterable) {
            this.f82754a = entryIterable;
        }

        @Override // com.google.common.collect.a8.a0
        Iterator<Map.Entry<e9<K>, V>> a() {
            return this.f82754a.iterator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return get(key) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V get(@tb.a Object obj) {
            if (!(obj instanceof e9)) {
                return null;
            }
            e9 e9Var = (e9) obj;
            c cVar = (c) jb.this.f82753a.get(e9Var.f82558a);
            if (cVar == null || !cVar.d().equals(e9Var)) {
                return null;
            }
            return (V) cVar.getValue();
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return jb.this.f82753a.size();
        }
    }

    /* JADX INFO: compiled from: TreeRangeMap.java */
    private class d implements g9<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e9<K> f82758a;

        /* JADX INFO: compiled from: TreeRangeMap.java */
        class a extends jb<K, V>.d.b {

            /* JADX INFO: renamed from: com.google.common.collect.jb$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TreeRangeMap.java */
            class C0869a extends com.google.common.collect.c<Map.Entry<e9<K>, V>> {

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Iterator f82761c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ a f82762d;

                C0869a(final a this$2, final Iterator val$backingItr) {
                    this.f82761c = val$backingItr;
                    this.f82762d = this$2;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.c
                @tb.a
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Map.Entry<e9<K>, V> a() {
                    if (!this.f82761c.hasNext()) {
                        b();
                        return null;
                    }
                    c cVar = (c) this.f82761c.next();
                    if (cVar.h().compareTo(d.this.f82758a.f82558a) > 0) {
                        return new h6(cVar.d().s(d.this.f82758a), cVar.getValue());
                    }
                    b();
                    return null;
                }
            }

            a() {
                super();
            }

            @Override // com.google.common.collect.jb.d.b
            Iterator<Map.Entry<e9<K>, V>> b() {
                return d.this.f82758a.u() ? o7.k.f83112d : new C0869a(this, jb.this.f82753a.headMap(d.this.f82758a.f82559b, false).descendingMap().values().iterator());
            }
        }

        /* JADX INFO: compiled from: TreeRangeMap.java */
        class b extends AbstractMap<e9<K>, V> {

            /* JADX INFO: compiled from: TreeRangeMap.java */
            class a extends a8.b0<e9<K>, V> {
                a(Map map) {
                    super(map);
                }

                @Override // com.google.common.collect.a8.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean remove(@tb.a Object o10) {
                    return b.this.remove(o10) != null;
                }

                @Override // com.google.common.collect.y9.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection<?> c10) {
                    return b.this.c(com.google.common.base.l0.h(com.google.common.base.l0.q(com.google.common.base.l0.n(c10)), a8.r.KEY));
                }
            }

            /* JADX INFO: renamed from: com.google.common.collect.jb$d$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TreeRangeMap.java */
            class C0870b extends a8.s<e9<K>, V> {
                C0870b() {
                }

                @Override // com.google.common.collect.a8.s
                Map<e9<K>, V> i() {
                    return b.this;
                }

                @Override // com.google.common.collect.a8.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean isEmpty() {
                    return !iterator().hasNext();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<Map.Entry<e9<K>, V>> iterator() {
                    return b.this.b();
                }

                @Override // com.google.common.collect.a8.s, com.google.common.collect.y9.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection<?> c10) {
                    return b.this.c(com.google.common.base.l0.q(com.google.common.base.l0.n(c10)));
                }

                @Override // com.google.common.collect.a8.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return o7.Y(iterator());
                }
            }

            /* JADX INFO: compiled from: TreeRangeMap.java */
            class c extends com.google.common.collect.c<Map.Entry<e9<K>, V>> {

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Iterator f82766c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ b f82767d;

                c(final b this$2, final Iterator val$backingItr) {
                    this.f82766c = val$backingItr;
                    this.f82767d = this$2;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.c
                @tb.a
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Map.Entry<e9<K>, V> a() {
                    while (this.f82766c.hasNext()) {
                        c cVar = (c) this.f82766c.next();
                        if (cVar.g().compareTo(d.this.f82758a.f82559b) >= 0) {
                            b();
                            return null;
                        }
                        if (cVar.h().compareTo(d.this.f82758a.f82558a) > 0) {
                            return new h6(cVar.d().s(d.this.f82758a), cVar.getValue());
                        }
                    }
                    b();
                    return null;
                }
            }

            /* JADX INFO: renamed from: com.google.common.collect.jb$d$b$d, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TreeRangeMap.java */
            class C0871d extends a8.q0<e9<K>, V> {
                C0871d(Map map) {
                    super(map);
                }

                @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
                public boolean removeAll(Collection<?> c10) {
                    return b.this.c(com.google.common.base.l0.h(com.google.common.base.l0.n(c10), a8.r.VALUE));
                }

                @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
                public boolean retainAll(Collection<?> c10) {
                    return b.this.c(com.google.common.base.l0.h(com.google.common.base.l0.q(com.google.common.base.l0.n(c10)), a8.r.VALUE));
                }
            }

            b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(com.google.common.base.k0<? super Map.Entry<e9<K>, V>> predicate) {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<e9<K>, V>> itB = b.this.b();
                while (itB.hasNext()) {
                    Map.Entry<e9<K>, V> next = itB.next();
                    if (predicate.apply(next)) {
                        arrayList.add(next.getKey());
                    }
                }
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    jb.this.a((e9) obj);
                }
                return !arrayList.isEmpty();
            }

            Iterator<Map.Entry<e9<K>, V>> b() {
                if (d.this.f82758a.u()) {
                    return o7.k.f83112d;
                }
                return new c(this, jb.this.f82753a.tailMap((t3) com.google.common.base.b0.a((t3) jb.this.f82753a.floorKey(d.this.f82758a.f82558a), d.this.f82758a.f82558a), true).values().iterator());
            }

            @Override // java.util.AbstractMap, java.util.Map
            public void clear() {
                d.this.clear();
            }

            @Override // java.util.AbstractMap, java.util.Map
            public boolean containsKey(@tb.a Object key) {
                return get(key) != null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Set<Map.Entry<e9<K>, V>> entrySet() {
                return new C0870b();
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.util.AbstractMap, java.util.Map
            @tb.a
            public V get(@tb.a Object obj) {
                c cVar;
                try {
                    if (obj instanceof e9) {
                        e9 e9Var = (e9) obj;
                        if (d.this.f82758a.n(e9Var) && !e9Var.u()) {
                            if (e9Var.f82558a.compareTo(d.this.f82758a.f82558a) == 0) {
                                Map.Entry entryFloorEntry = jb.this.f82753a.floorEntry(e9Var.f82558a);
                                cVar = entryFloorEntry != null ? (c) entryFloorEntry.getValue() : null;
                            } else {
                                cVar = (c) jb.this.f82753a.get(e9Var.f82558a);
                            }
                            if (cVar != null && cVar.d().t(d.this.f82758a) && cVar.d().s(d.this.f82758a).equals(e9Var)) {
                                return (V) cVar.getValue();
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
                return null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Set<e9<K>> keySet() {
                return new a(this);
            }

            @Override // java.util.AbstractMap, java.util.Map
            @tb.a
            public V remove(@tb.a Object obj) {
                V v10 = (V) get(obj);
                if (v10 == null) {
                    return null;
                }
                Objects.requireNonNull(obj);
                jb.this.a((e9) obj);
                return v10;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Collection<V> values() {
                return new C0871d(this);
            }
        }

        d(e9<K> subRange) {
            this.f82758a = subRange;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.g9
        public void a(e9<K> e9Var) {
            if (e9Var.t(this.f82758a)) {
                jb.this.a(e9Var.s(this.f82758a));
            }
        }

        @Override // com.google.common.collect.g9
        public e9<K> c() {
            t3 t3Var;
            Map.Entry entryFloorEntry = jb.this.f82753a.floorEntry(this.f82758a.f82558a);
            if (entryFloorEntry == null || ((c) entryFloorEntry.getValue()).h().compareTo(this.f82758a.f82558a) <= 0) {
                t3Var = (t3) jb.this.f82753a.ceilingKey(this.f82758a.f82558a);
                if (t3Var == null || t3Var.compareTo(this.f82758a.f82559b) >= 0) {
                    throw new NoSuchElementException();
                }
            } else {
                t3Var = this.f82758a.f82558a;
            }
            Map.Entry entryLowerEntry = jb.this.f82753a.lowerEntry(this.f82758a.f82559b);
            if (entryLowerEntry != null) {
                return e9.k(t3Var, ((c) entryLowerEntry.getValue()).h().compareTo(this.f82758a.f82559b) >= 0 ? this.f82758a.f82559b : ((c) entryLowerEntry.getValue()).h());
            }
            throw new NoSuchElementException();
        }

        @Override // com.google.common.collect.g9
        public void clear() {
            jb.this.a(this.f82758a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.google.common.collect.g9
        public g9<K, V> d(e9<K> e9Var) {
            return !e9Var.t(this.f82758a) ? jb.m(jb.this) : jb.this.d(e9Var.s(this.f82758a));
        }

        @Override // com.google.common.collect.g9
        public Map<e9<K>, V> e() {
            return new b();
        }

        @Override // com.google.common.collect.g9
        public boolean equals(@tb.a Object o10) {
            if (!(o10 instanceof g9)) {
                return false;
            }
            return ((AbstractMap) e()).equals(((g9) o10).e());
        }

        @Override // com.google.common.collect.g9
        @tb.a
        public Map.Entry<e9<K>, V> f(K k10) {
            Map.Entry<e9<K>, V> entryF;
            if (!this.f82758a.i(k10) || (entryF = jb.this.f(k10)) == null) {
                return null;
            }
            return new h6(entryF.getKey().s(this.f82758a), entryF.getValue());
        }

        @Override // com.google.common.collect.g9
        public Map<e9<K>, V> g() {
            return new a();
        }

        @Override // com.google.common.collect.g9
        public void h(g9<K, ? extends V> rangeMap) {
            if (rangeMap.e().isEmpty()) {
                return;
            }
            e9<K> e9VarC = rangeMap.c();
            com.google.common.base.j0.y(this.f82758a.n(e9VarC), "Cannot putAll rangeMap with span %s into a subRangeMap(%s)", e9VarC, this.f82758a);
            jb.this.h(rangeMap);
        }

        @Override // com.google.common.collect.g9
        public int hashCode() {
            return ((AbstractMap) e()).hashCode();
        }

        @Override // com.google.common.collect.g9
        public void i(e9<K> range, V value) {
            if (jb.this.f82753a.isEmpty() || !this.f82758a.n(range)) {
                k(range, value);
                return;
            }
            jb jbVar = jb.this;
            value.getClass();
            k(jbVar.o(range, value).s(this.f82758a), value);
        }

        @Override // com.google.common.collect.g9
        @tb.a
        public V j(K key) {
            Map.Entry<e9<K>, V> entryF;
            if (!this.f82758a.i(key) || (entryF = jb.this.f(key)) == null) {
                return null;
            }
            return entryF.getValue();
        }

        @Override // com.google.common.collect.g9
        public void k(e9<K> range, V value) {
            com.google.common.base.j0.y(this.f82758a.n(range), "Cannot put range %s into a subRangeMap(%s)", range, this.f82758a);
            jb.this.k(range, value);
        }

        @Override // com.google.common.collect.g9
        public String toString() {
            return e().toString();
        }
    }

    private jb() {
    }

    static g9 m(jb jbVar) {
        jbVar.getClass();
        return f82752b;
    }

    private static <K extends Comparable, V> e9<K> n(e9<K> e9Var, V v10, @tb.a Map.Entry<t3<K>, c<K, V>> entry) {
        return (entry != null && entry.getValue().d().t(e9Var) && entry.getValue().getValue().equals(v10)) ? (e9<K>) e9Var.F(entry.getValue().d()) : e9Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public e9<K> o(e9<K> e9Var, V v10) {
        return n(n(e9Var, v10, this.f82753a.lowerEntry((t3<K>) e9Var.f82558a)), v10, this.f82753a.floorEntry((t3<K>) e9Var.f82559b));
    }

    public static <K extends Comparable, V> jb<K, V> p() {
        return new jb<>();
    }

    private g9<K, V> q() {
        return f82752b;
    }

    private void r(t3<K> lowerBound, t3<K> upperBound, V value) {
        this.f82753a.put(lowerBound, new c<>(lowerBound, upperBound, value));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.common.collect.g9
    public void a(e9<K> e9Var) {
        if (e9Var.u()) {
            return;
        }
        Map.Entry<t3<K>, c<K, V>> entryLowerEntry = this.f82753a.lowerEntry((t3<K>) e9Var.f82558a);
        if (entryLowerEntry != null) {
            c<K, V> value = entryLowerEntry.getValue();
            if (value.h().compareTo(e9Var.f82558a) > 0) {
                if (value.h().compareTo(e9Var.f82559b) > 0) {
                    r(e9Var.f82559b, value.h(), entryLowerEntry.getValue().getValue());
                }
                r(value.g(), e9Var.f82558a, entryLowerEntry.getValue().getValue());
            }
        }
        Map.Entry<t3<K>, c<K, V>> entryLowerEntry2 = this.f82753a.lowerEntry((t3<K>) e9Var.f82559b);
        if (entryLowerEntry2 != null) {
            c<K, V> value2 = entryLowerEntry2.getValue();
            if (value2.h().compareTo(e9Var.f82559b) > 0) {
                r(e9Var.f82559b, value2.h(), entryLowerEntry2.getValue().getValue());
            }
        }
        this.f82753a.subMap((t3<K>) e9Var.f82558a, (t3<K>) e9Var.f82559b).clear();
    }

    @Override // com.google.common.collect.g9
    public e9<K> c() {
        Map.Entry<t3<K>, c<K, V>> entryFirstEntry = this.f82753a.firstEntry();
        Map.Entry<t3<K>, c<K, V>> entryLastEntry = this.f82753a.lastEntry();
        if (entryFirstEntry == null || entryLastEntry == null) {
            throw new NoSuchElementException();
        }
        return e9.k(entryFirstEntry.getValue().d().f82558a, entryLastEntry.getValue().d().f82559b);
    }

    @Override // com.google.common.collect.g9
    public void clear() {
        this.f82753a.clear();
    }

    @Override // com.google.common.collect.g9
    public g9<K, V> d(e9<K> subRange) {
        return subRange.equals(e9.a()) ? this : new d(subRange);
    }

    @Override // com.google.common.collect.g9
    public Map<e9<K>, V> e() {
        return new b(this.f82753a.values());
    }

    @Override // com.google.common.collect.g9
    public boolean equals(@tb.a Object o10) {
        if (!(o10 instanceof g9)) {
            return false;
        }
        return ((AbstractMap) e()).equals(((g9) o10).e());
    }

    @Override // com.google.common.collect.g9
    @tb.a
    public Map.Entry<e9<K>, V> f(K key) {
        Map.Entry<t3<K>, c<K, V>> entryFloorEntry = this.f82753a.floorEntry(new t3.e(key));
        if (entryFloorEntry == null || !entryFloorEntry.getValue().a(key)) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    @Override // com.google.common.collect.g9
    public Map<e9<K>, V> g() {
        return new b(this.f82753a.descendingMap().values());
    }

    @Override // com.google.common.collect.g9
    public void h(g9<K, ? extends V> rangeMap) {
        for (Map.Entry<e9<K>, ? extends V> entry : rangeMap.e().entrySet()) {
            k(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.collect.g9
    public int hashCode() {
        return ((AbstractMap) e()).hashCode();
    }

    @Override // com.google.common.collect.g9
    public void i(e9<K> range, V value) {
        if (this.f82753a.isEmpty()) {
            k(range, value);
        } else {
            value.getClass();
            k(o(range, value), value);
        }
    }

    @Override // com.google.common.collect.g9
    @tb.a
    public V j(K key) {
        Map.Entry<e9<K>, V> entryF = f(key);
        if (entryF == null) {
            return null;
        }
        return entryF.getValue();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.common.collect.g9
    public void k(e9<K> e9Var, V v10) {
        if (e9Var.u()) {
            return;
        }
        v10.getClass();
        a(e9Var);
        this.f82753a.put((t3<K>) e9Var.f82558a, new c<>(e9Var, v10));
    }

    @Override // com.google.common.collect.g9
    public String toString() {
        return this.f82753a.values().toString();
    }

    /* JADX INFO: compiled from: TreeRangeMap.java */
    private static final class c<K extends Comparable, V> extends g<e9<K>, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e9<K> f82756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final V f82757b;

        c(e9<K> range, V value) {
            this.f82756a = range;
            this.f82757b = value;
        }

        public boolean a(K value) {
            return this.f82756a.i(value);
        }

        public e9<K> d() {
            return this.f82756a;
        }

        t3<K> g() {
            return (t3<K>) this.f82756a.f82558a;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        public Object getKey() {
            return this.f82756a;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        public V getValue() {
            return this.f82757b;
        }

        t3<K> h() {
            return (t3<K>) this.f82756a.f82559b;
        }

        c(t3<K> lowerBound, t3<K> upperBound, V value) {
            this(e9.k(lowerBound, upperBound), value);
        }
    }
}