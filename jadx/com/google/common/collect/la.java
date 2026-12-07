package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.ab;
import com.google.common.collect.na;
import com.google.common.collect.o7;
import com.google.common.collect.y9;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: StandardTable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
class la<R, C, V> extends q<R, C, V> implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f82853h = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @v5
    final Map<R, Map<C, V>> f82854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @v5
    final com.google.common.base.s0<? extends Map<C, V>> f82855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Set<C> f82856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Map<R, Map<C, V>> f82857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient la<R, C, V>.f f82858g;

    /* JADX INFO: compiled from: StandardTable.java */
    private class b implements Iterator<na.a<R, C, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<Map.Entry<R, Map<C, V>>> f82859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        Map.Entry<R, Map<C, V>> f82860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Iterator<Map.Entry<C, V>> f82861c;

        private b() {
            this.f82859a = la.this.f82854c.entrySet().iterator();
            this.f82861c = o7.m.INSTANCE;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public na.a<R, C, V> next() {
            if (!this.f82861c.hasNext()) {
                Map.Entry<R, Map<C, V>> next = this.f82859a.next();
                this.f82860b = next;
                this.f82861c = next.getValue().entrySet().iterator();
            }
            Objects.requireNonNull(this.f82860b);
            Map.Entry<C, V> next2 = this.f82861c.next();
            return new ab.c(this.f82860b.getKey(), next2.getKey(), next2.getValue());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f82859a.hasNext() || this.f82861c.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f82861c.remove();
            Map.Entry<R, Map<C, V>> entry = this.f82860b;
            Objects.requireNonNull(entry);
            if (entry.getValue().isEmpty()) {
                this.f82859a.remove();
                this.f82860b = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: StandardTable.java */
    class c extends a8.r0<R, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final C f82863d;

        /* JADX INFO: compiled from: StandardTable.java */
        private class a extends y9.k<Map.Entry<R, V>> {
            private a() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                c.this.d(com.google.common.base.l0.c());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@tb.a Object o10) {
                if (!(o10 instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) o10;
                return la.this.h(entry.getKey(), c.this.f82863d, entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                c cVar = c.this;
                return !la.this.v0(cVar.f82863d);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, V>> iterator() {
                return new b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tb.a Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return la.this.m(entry.getKey(), c.this.f82863d, entry.getValue());
            }

            @Override // com.google.common.collect.y9.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> c10) {
                return c.this.d(com.google.common.base.l0.q(com.google.common.base.l0.n(c10)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                Iterator<Map<C, V>> it = la.this.f82854c.values().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    if (it.next().containsKey(c.this.f82863d)) {
                        i10++;
                    }
                }
                return i10;
            }
        }

        /* JADX INFO: compiled from: StandardTable.java */
        private class b extends com.google.common.collect.c<Map.Entry<R, V>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator<Map.Entry<R, Map<C, V>>> f82866c;

            /* JADX INFO: compiled from: StandardTable.java */
            class a extends com.google.common.collect.g<R, V> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Map.Entry f82868a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ b f82869b;

                a(final b this$2, final Map.Entry val$entry) {
                    this.f82868a = val$entry;
                    this.f82869b = this$2;
                }

                @Override // com.google.common.collect.g, java.util.Map.Entry
                public R getKey() {
                    return (R) this.f82868a.getKey();
                }

                @Override // com.google.common.collect.g, java.util.Map.Entry
                public V getValue() {
                    return (V) ((Map) this.f82868a.getValue()).get(c.this.f82863d);
                }

                @Override // com.google.common.collect.g, java.util.Map.Entry
                public V setValue(V v10) {
                    Map map = (Map) this.f82868a.getValue();
                    C c10 = c.this.f82863d;
                    v10.getClass();
                    return (V) map.put(c10, v10);
                }
            }

            private b() {
                this.f82866c = la.this.f82854c.entrySet().iterator();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<R, V> a() {
                while (this.f82866c.hasNext()) {
                    Map.Entry<R, Map<C, V>> next = this.f82866c.next();
                    if (next.getValue().containsKey(c.this.f82863d)) {
                        return new a(this, next);
                    }
                }
                b();
                return null;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.la$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: StandardTable.java */
        private class C0872c extends a8.b0<R, V> {
            C0872c() {
                super(c.this);
            }

            @Override // com.google.common.collect.a8.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@tb.a Object obj) {
                c cVar = c.this;
                return la.this.contains(obj, cVar.f82863d);
            }

            @Override // com.google.common.collect.a8.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tb.a Object obj) {
                c cVar = c.this;
                return la.this.remove(obj, cVar.f82863d) != null;
            }

            @Override // com.google.common.collect.y9.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(final Collection<?> c10) {
                return c.this.d(com.google.common.base.l0.h(com.google.common.base.l0.q(com.google.common.base.l0.n(c10)), a8.r.KEY));
            }
        }

        /* JADX INFO: compiled from: StandardTable.java */
        private class d extends a8.q0<R, V> {
            d() {
                super(c.this);
            }

            @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
            public boolean remove(@tb.a Object obj) {
                return obj != null && c.this.d(com.google.common.base.l0.h(com.google.common.base.l0.m(obj), a8.r.VALUE));
            }

            @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(final Collection<?> c10) {
                return c.this.d(com.google.common.base.l0.h(com.google.common.base.l0.n(c10), a8.r.VALUE));
            }

            @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(final Collection<?> c10) {
                return c.this.d(com.google.common.base.l0.h(com.google.common.base.l0.q(com.google.common.base.l0.n(c10)), a8.r.VALUE));
            }
        }

        c(C columnKey) {
            columnKey.getClass();
            this.f82863d = columnKey;
        }

        @Override // com.google.common.collect.a8.r0
        Set<Map.Entry<R, V>> a() {
            return new a();
        }

        @Override // com.google.common.collect.a8.r0
        /* JADX INFO: renamed from: b */
        Set<R> h() {
            return new C0872c();
        }

        @Override // com.google.common.collect.a8.r0
        Collection<V> c() {
            return new d();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return la.this.contains(key, this.f82863d);
        }

        @y5.a
        boolean d(com.google.common.base.k0<? super Map.Entry<R, V>> predicate) {
            Iterator<Map.Entry<R, Map<C, V>>> it = la.this.f82854c.entrySet().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map.Entry<R, Map<C, V>> next = it.next();
                Map<C, V> value = next.getValue();
                V v10 = value.get(this.f82863d);
                if (v10 != null && predicate.apply(new h6(next.getKey(), v10))) {
                    value.remove(this.f82863d);
                    if (value.isEmpty()) {
                        it.remove();
                    }
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V get(@tb.a Object obj) {
            return (V) la.this.get(obj, this.f82863d);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V put(R r10, V v10) {
            return (V) la.this.y1(r10, this.f82863d, v10);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V remove(@tb.a Object obj) {
            return (V) la.this.remove(obj, this.f82863d);
        }
    }

    /* JADX INFO: compiled from: StandardTable.java */
    private class d extends com.google.common.collect.c<C> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Map<C, V> f82872c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Iterator<Map<C, V>> f82873d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Iterator<Map.Entry<C, V>> f82874e;

        private d() {
            this.f82872c = (Map) la.this.f82855d.get();
            this.f82873d = la.this.f82854c.values().iterator();
            this.f82874e = o7.k.f83112d;
        }

        @Override // com.google.common.collect.c
        @tb.a
        protected C a() {
            while (true) {
                if (this.f82874e.hasNext()) {
                    Map.Entry<C, V> next = this.f82874e.next();
                    if (!this.f82872c.containsKey(next.getKey())) {
                        this.f82872c.put(next.getKey(), next.getValue());
                        return next.getKey();
                    }
                } else {
                    if (!this.f82873d.hasNext()) {
                        b();
                        return null;
                    }
                    this.f82874e = this.f82873d.next().entrySet().iterator();
                }
            }
        }
    }

    /* JADX INFO: compiled from: StandardTable.java */
    private class e extends la<R, C, V>.i<C> {
        private e() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object obj) {
            return la.this.v0(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<C> iterator() {
            return la.this.i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object obj) {
            boolean z10 = false;
            if (obj == null) {
                return false;
            }
            Iterator<Map<C, V>> it = la.this.f82854c.values().iterator();
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (next.keySet().remove(obj)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // com.google.common.collect.y9.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c10) {
            c10.getClass();
            Iterator<Map<C, V>> it = la.this.f82854c.values().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (o7.U(next.keySet().iterator(), c10)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // com.google.common.collect.y9.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> c10) {
            c10.getClass();
            Iterator<Map<C, V>> it = la.this.f82854c.values().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (next.keySet().retainAll(c10)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return o7.Y(iterator());
        }
    }

    /* JADX INFO: compiled from: StandardTable.java */
    private class f extends a8.r0<C, Map<R, V>> {

        /* JADX INFO: compiled from: StandardTable.java */
        private final class a extends la<R, C, V>.i<Map.Entry<C, Map<R, V>>> {

            /* JADX INFO: renamed from: com.google.common.collect.la$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: StandardTable.java */
            class C0873a implements com.google.common.base.t<C, Map<R, V>> {
                C0873a() {
                }

                @Override // com.google.common.base.t
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map<R, V> apply(C columnKey) {
                    return la.this.u1(columnKey);
                }
            }

            private a() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@tb.a Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!la.this.v0(entry.getKey())) {
                    return false;
                }
                Map<R, V> map = f.this.get(entry.getKey());
                Objects.requireNonNull(map);
                return map.equals(entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<C, Map<R, V>>> iterator() {
                Set<C> setU4 = la.this.u4();
                return new a8.g(setU4.iterator(), new C0873a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tb.a Object obj) {
                if (!contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                la.this.l(((Map.Entry) obj).getKey());
                return true;
            }

            @Override // com.google.common.collect.y9.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> c10) {
                c10.getClass();
                return y9.J(this, c10.iterator());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.y9.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> c10) {
                c10.getClass();
                ArrayList arrayListS = w7.s(la.this.u4().iterator());
                int size = arrayListS.size();
                boolean z10 = false;
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayListS.get(i10);
                    i10++;
                    if (!c10.contains(new h6(obj, la.this.u1(obj)))) {
                        la.this.l(obj);
                        z10 = true;
                    }
                }
                return z10;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return la.this.u4().size();
            }
        }

        /* JADX INFO: compiled from: StandardTable.java */
        private class b extends a8.q0<C, Map<R, V>> {
            b() {
                super(f.this);
            }

            @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
            public boolean remove(@tb.a Object obj) {
                for (Map.Entry entry : f.this.entrySet()) {
                    if (((Map) entry.getValue()).equals(obj)) {
                        la.this.l(entry.getKey());
                        return true;
                    }
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection<?> c10) {
                c10.getClass();
                ArrayList arrayListS = w7.s(la.this.u4().iterator());
                int size = arrayListS.size();
                boolean z10 = false;
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayListS.get(i10);
                    i10++;
                    if (c10.contains(la.this.u1(obj))) {
                        la.this.l(obj);
                        z10 = true;
                    }
                }
                return z10;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection<?> c10) {
                c10.getClass();
                ArrayList arrayListS = w7.s(la.this.u4().iterator());
                int size = arrayListS.size();
                boolean z10 = false;
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayListS.get(i10);
                    i10++;
                    if (!c10.contains(la.this.u1(obj))) {
                        la.this.l(obj);
                        z10 = true;
                    }
                }
                return z10;
            }
        }

        private f() {
        }

        @Override // com.google.common.collect.a8.r0
        public Set<Map.Entry<C, Map<R, V>>> a() {
            return new a();
        }

        @Override // com.google.common.collect.a8.r0
        Collection<Map<R, V>> c() {
            return new b();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return la.this.v0(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map<R, V> get(@tb.a Object key) {
            if (!la.this.v0(key)) {
                return null;
            }
            la laVar = la.this;
            Objects.requireNonNull(key);
            return laVar.u1(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map<R, V> remove(@tb.a Object key) {
            if (la.this.v0(key)) {
                return la.this.l(key);
            }
            return null;
        }

        @Override // com.google.common.collect.a8.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<C> keySet() {
            return la.this.u4();
        }
    }

    /* JADX INFO: compiled from: StandardTable.java */
    class g extends a8.a0<C, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final R f82881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        Map<C, V> f82882b;

        /* JADX INFO: compiled from: StandardTable.java */
        class a implements Iterator<Map.Entry<C, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Iterator f82884a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f82885b;

            a(final g this$1, final Iterator val$iterator) {
                this.f82884a = val$iterator;
                this.f82885b = this$1;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<C, V> next() {
                return this.f82885b.e((Map.Entry) this.f82884a.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f82884a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f82884a.remove();
                this.f82885b.c();
            }
        }

        /* JADX INFO: compiled from: StandardTable.java */
        class b extends g5<C, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Map.Entry f82886a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f82887b;

            b(final g this$1, final Map.Entry val$entry) {
                this.f82886a = val$entry;
                this.f82887b = this$1;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.g5, com.google.common.collect.l5
            public Map.Entry<C, V> P4() {
                return this.f82886a;
            }

            @Override // com.google.common.collect.g5, java.util.Map.Entry
            public boolean equals(@tb.a Object object) {
                return Q4(object);
            }

            @Override // com.google.common.collect.g5, java.util.Map.Entry
            public V setValue(V v10) {
                v10.getClass();
                return (V) super.setValue(v10);
            }
        }

        g(R rowKey) {
            rowKey.getClass();
            this.f82881a = rowKey;
        }

        @Override // com.google.common.collect.a8.a0
        Iterator<Map.Entry<C, V>> a() {
            d();
            Map<C, V> map = this.f82882b;
            return map == null ? o7.m.INSTANCE : new a(this, map.entrySet().iterator());
        }

        @tb.a
        Map<C, V> b() {
            return la.this.f82854c.get(this.f82881a);
        }

        void c() {
            d();
            Map<C, V> map = this.f82882b;
            if (map == null || !map.isEmpty()) {
                return;
            }
            la.this.f82854c.remove(this.f82881a);
            this.f82882b = null;
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public void clear() {
            d();
            Map<C, V> map = this.f82882b;
            if (map != null) {
                map.clear();
            }
            c();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            Map<C, V> map;
            d();
            return (key == null || (map = this.f82882b) == null || !a8.o0(map, key)) ? false : true;
        }

        final void d() {
            Map<C, V> map = this.f82882b;
            if (map == null || (map.isEmpty() && la.this.f82854c.containsKey(this.f82881a))) {
                this.f82882b = b();
            }
        }

        Map.Entry<C, V> e(final Map.Entry<C, V> entry) {
            return new b(this, entry);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V get(@tb.a Object obj) {
            Map<C, V> map;
            d();
            if (obj == null || (map = this.f82882b) == null) {
                return null;
            }
            return (V) a8.p0(map, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V put(C c10, V v10) {
            c10.getClass();
            v10.getClass();
            Map<C, V> map = this.f82882b;
            return (map == null || map.isEmpty()) ? (V) la.this.y1(this.f82881a, c10, v10) : this.f82882b.put(c10, v10);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V remove(@tb.a Object obj) {
            d();
            Map<C, V> map = this.f82882b;
            if (map == null) {
                return null;
            }
            V v10 = (V) a8.q0(map, obj);
            c();
            return v10;
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            d();
            Map<C, V> map = this.f82882b;
            if (map == null) {
                return 0;
            }
            return map.size();
        }
    }

    /* JADX INFO: compiled from: StandardTable.java */
    class h extends a8.r0<R, Map<C, V>> {

        /* JADX INFO: compiled from: StandardTable.java */
        private final class a extends la<R, C, V>.i<Map.Entry<R, Map<C, V>>> {

            /* JADX INFO: renamed from: com.google.common.collect.la$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: StandardTable.java */
            class C0874a implements com.google.common.base.t<R, Map<C, V>> {
                C0874a() {
                }

                @Override // com.google.common.base.t
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map<C, V> apply(R rowKey) {
                    return la.this.I4(rowKey);
                }
            }

            private a() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@tb.a Object obj) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() != null && (entry.getValue() instanceof Map) && b3.j(la.this.f82854c.entrySet(), entry)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, Map<C, V>>> iterator() {
                return a8.m(la.this.f82854c.keySet(), new C0874a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tb.a Object obj) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() != null && (entry.getValue() instanceof Map) && la.this.f82854c.entrySet().remove(entry)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return la.this.f82854c.size();
            }
        }

        h() {
        }

        @Override // com.google.common.collect.a8.r0
        protected Set<Map.Entry<R, Map<C, V>>> a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return la.this.w4(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map<C, V> get(@tb.a Object key) {
            if (!la.this.w4(key)) {
                return null;
            }
            la laVar = la.this;
            Objects.requireNonNull(key);
            return laVar.I4(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map<C, V> remove(@tb.a Object key) {
            if (key == null) {
                return null;
            }
            return la.this.f82854c.remove(key);
        }
    }

    /* JADX INFO: compiled from: StandardTable.java */
    private abstract class i<T> extends y9.k<T> {
        private i() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            la.this.f82854c.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return la.this.f82854c.isEmpty();
        }
    }

    la(Map<R, Map<C, V>> backingMap, com.google.common.base.s0<? extends Map<C, V>> factory) {
        this.f82854c = backingMap;
        this.f82855d = factory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(@tb.a Object rowKey, @tb.a Object columnKey, @tb.a Object value) {
        return value != null && value.equals(get(rowKey, columnKey));
    }

    private Map<C, V> k(R rowKey) {
        Map<C, V> map = this.f82854c.get(rowKey);
        if (map != null) {
            return map;
        }
        Map<C, V> map2 = (Map) this.f82855d.get();
        this.f82854c.put(rowKey, map2);
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @y5.a
    public Map<R, V> l(@tb.a Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<R, Map<C, V>>> it = this.f82854c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<R, Map<C, V>> next = it.next();
            V vRemove = next.getValue().remove(obj);
            if (vRemove != null) {
                linkedHashMap.put(next.getKey(), vRemove);
                if (next.getValue().isEmpty()) {
                    it.remove();
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m(@tb.a Object rowKey, @tb.a Object columnKey, @tb.a Object value) {
        if (!h(rowKey, columnKey, value)) {
            return false;
        }
        remove(rowKey, columnKey);
        return true;
    }

    @Override // com.google.common.collect.na
    public Map<C, V> I4(R rowKey) {
        return new g(rowKey);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public Set<na.a<R, C, V>> U3() {
        return super.U3();
    }

    @Override // com.google.common.collect.q
    Iterator<na.a<R, C, V>> a() {
        return new b();
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public void clear() {
        this.f82854c.clear();
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean contains(@tb.a Object rowKey, @tb.a Object columnKey) {
        return (rowKey == null || columnKey == null || !super.contains(rowKey, columnKey)) ? false : true;
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean containsValue(@tb.a Object value) {
        return value != null && super.containsValue(value);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    @tb.a
    public V get(@tb.a Object obj, @tb.a Object obj2) {
        if (obj == null || obj2 == null) {
            return null;
        }
        return (V) super.get(obj, obj2);
    }

    Iterator<C> i() {
        return new d();
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean isEmpty() {
        return this.f82854c.isEmpty();
    }

    Map<R, Map<C, V>> j() {
        return new h();
    }

    @Override // com.google.common.collect.na
    public Map<C, Map<R, V>> m1() {
        la<R, C, V>.f fVar = this.f82858g;
        if (fVar != null) {
            return fVar;
        }
        la<R, C, V>.f fVar2 = new f();
        this.f82858g = fVar2;
        return fVar2;
    }

    @Override // com.google.common.collect.na
    public Map<R, Map<C, V>> o() {
        Map<R, Map<C, V>> map = this.f82857f;
        if (map != null) {
            return map;
        }
        Map<R, Map<C, V>> mapJ = j();
        this.f82857f = mapJ;
        return mapJ;
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    @tb.a
    @y5.a
    public V remove(@tb.a Object obj, @tb.a Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) a8.p0(this.f82854c, obj)) == null) {
            return null;
        }
        V v10 = (V) map.remove(obj2);
        if (map.isEmpty()) {
            this.f82854c.remove(obj);
        }
        return v10;
    }

    @Override // com.google.common.collect.na
    public int size() {
        Iterator<Map<C, V>> it = this.f82854c.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public Set<R> t() {
        return o().keySet();
    }

    @Override // com.google.common.collect.na
    public Map<R, V> u1(C columnKey) {
        return new c(columnKey);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public Set<C> u4() {
        Set<C> set = this.f82856e;
        if (set != null) {
            return set;
        }
        e eVar = new e();
        this.f82856e = eVar;
        return eVar;
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean v0(@tb.a Object columnKey) {
        if (columnKey == null) {
            return false;
        }
        Iterator<Map<C, V>> it = this.f82854c.values().iterator();
        while (it.hasNext()) {
            if (a8.o0(it.next(), columnKey)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public Collection<V> values() {
        return super.values();
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean w4(@tb.a Object rowKey) {
        return rowKey != null && a8.o0(this.f82854c, rowKey);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    @tb.a
    @y5.a
    public V y1(R rowKey, C columnKey, V value) {
        rowKey.getClass();
        columnKey.getClass();
        value.getClass();
        return k(rowKey).put(columnKey, value);
    }
}