package com.google.common.collect;

import com.google.common.collect.p8;
import com.google.common.collect.q8;
import com.google.common.collect.w9;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ConcurrentHashMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
@com.google.common.annotations.d
public final class p3<E> extends i<E> implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f83136d = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient ConcurrentMap<E, AtomicInteger> f83137c;

    /* JADX INFO: compiled from: ConcurrentHashMultiset.java */
    class a extends n5<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f83138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p3 f83139b;

        a(final p3 this$0, final Set val$delegate) {
            this.f83138a = val$delegate;
            this.f83139b = this$0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.n5, com.google.common.collect.u4
        /* JADX INFO: renamed from: b5, reason: merged with bridge method [inline-methods] */
        public Set<E> P4() {
            return this.f83138a;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object object) {
            return object != null && b3.j(this.f83138a, object);
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return T4(collection);
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object object) {
            return object != null && b3.k(this.f83138a, object);
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c10) {
            return W4(c10);
        }
    }

    /* JADX INFO: compiled from: ConcurrentHashMultiset.java */
    class b extends com.google.common.collect.c<p8.a<E>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Iterator<Map.Entry<E, AtomicInteger>> f83140c;

        b() {
            this.f83140c = p3.this.f83137c.entrySet().iterator();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.c
        @tb.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public p8.a<E> a() {
            while (this.f83140c.hasNext()) {
                Map.Entry<E, AtomicInteger> next = this.f83140c.next();
                int i10 = next.getValue().get();
                if (i10 != 0) {
                    return new q8.k(next.getKey(), i10);
                }
            }
            b();
            return null;
        }
    }

    /* JADX INFO: compiled from: ConcurrentHashMultiset.java */
    class c extends b5<p8.a<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        private p8.a<E> f83142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterator f83143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p3 f83144c;

        c(final p3 this$0, final Iterator val$readOnlyIterator) {
            this.f83143b = val$readOnlyIterator;
            this.f83144c = this$0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.b5, com.google.common.collect.l5
        public Iterator<p8.a<E>> P4() {
            return this.f83143b;
        }

        @Override // com.google.common.collect.b5, java.util.Iterator
        /* JADX INFO: renamed from: Q4, reason: merged with bridge method [inline-methods] */
        public p8.a<E> next() {
            p8.a<E> aVar = (p8.a) super.next();
            this.f83142a = aVar;
            return aVar;
        }

        @Override // com.google.common.collect.b5, java.util.Iterator
        public void remove() {
            com.google.common.base.j0.h0(this.f83142a != null, "no calls to next() since the last call to remove()");
            this.f83144c.P2(this.f83142a.a(), 0);
            this.f83142a = null;
        }
    }

    /* JADX INFO: compiled from: ConcurrentHashMultiset.java */
    private class d extends i<E>.b {
        private d() {
            super();
        }

        private List<p8.a<E>> l() {
            ArrayList arrayListV = w7.v(size());
            o7.a(arrayListV, iterator());
            return arrayListV;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.i.b, com.google.common.collect.q8.i
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public p3<E> i() {
            return p3.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return ((ArrayList) l()).toArray();
        }

        /* synthetic */ d(p3 p3Var, a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) ((ArrayList) l()).toArray(tArr);
        }
    }

    /* JADX INFO: compiled from: ConcurrentHashMultiset.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final w9.b<? super p3<?>> f83146a = w9.a(p3.class, "countMap");

        private e() {
        }
    }

    @com.google.common.annotations.e
    p3(ConcurrentMap<E, AtomicInteger> countMap) {
        com.google.common.base.j0.u(countMap.isEmpty(), "the backing map (%s) must be empty", countMap);
        this.f83137c = countMap;
    }

    public static <E> p3<E> l() {
        return new p3<>(new ConcurrentHashMap());
    }

    public static <E> p3<E> m(Iterable<? extends E> elements) {
        p3<E> p3VarL = l();
        n7.a(p3VarL, elements);
        return p3VarL;
    }

    public static <E> p3<E> n(ConcurrentMap<E, AtomicInteger> countMap) {
        return new p3<>(countMap);
    }

    @com.google.common.annotations.d
    private void o(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Object object = stream.readObject();
        Objects.requireNonNull(object);
        e.f83146a.b(this, (ConcurrentMap) object);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<E> s() {
        ArrayList arrayListV = w7.v(size());
        for (p8.a aVar : super.entrySet()) {
            Object objA = aVar.a();
            for (int count = aVar.getCount(); count > 0; count--) {
                arrayListV.add(objA);
            }
        }
        return arrayListV;
    }

    private void t(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.f83137c);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    public int F1(E element, int occurrences) {
        AtomicInteger atomicIntegerPutIfAbsent;
        int i10;
        AtomicInteger atomicInteger;
        element.getClass();
        if (occurrences == 0) {
            return o4(element);
        }
        a3.d(occurrences, "occurrences");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) a8.p0(this.f83137c, element);
            if (atomicIntegerPutIfAbsent == null && (atomicIntegerPutIfAbsent = this.f83137c.putIfAbsent(element, new AtomicInteger(occurrences))) == null) {
                return 0;
            }
            do {
                i10 = atomicIntegerPutIfAbsent.get();
                if (i10 == 0) {
                    atomicInteger = new AtomicInteger(occurrences);
                    if (this.f83137c.putIfAbsent(element, atomicInteger) == null) {
                        break;
                    }
                } else {
                    try {
                    } catch (ArithmeticException unused) {
                        throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Overflow adding ", occurrences, " occurrences to a count of ", i10));
                    }
                }
            } while (!atomicIntegerPutIfAbsent.compareAndSet(i10, com.google.common.math.f.c(i10, occurrences)));
            return i10;
        } while (!this.f83137c.replace(element, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    public int P2(E element, int count) {
        AtomicInteger atomicIntegerPutIfAbsent;
        int i10;
        AtomicInteger atomicInteger;
        element.getClass();
        a3.b(count, "count");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) a8.p0(this.f83137c, element);
            if (atomicIntegerPutIfAbsent == null && (count == 0 || (atomicIntegerPutIfAbsent = this.f83137c.putIfAbsent(element, new AtomicInteger(count))) == null)) {
                return 0;
            }
            do {
                i10 = atomicIntegerPutIfAbsent.get();
                if (i10 == 0) {
                    if (count != 0) {
                        atomicInteger = new AtomicInteger(count);
                        if (this.f83137c.putIfAbsent(element, atomicInteger) == null) {
                            break;
                        }
                    } else {
                        return 0;
                    }
                }
            } while (!atomicIntegerPutIfAbsent.compareAndSet(i10, count));
            if (count == 0) {
                this.f83137c.remove(element, atomicIntegerPutIfAbsent);
            }
            return i10;
        } while (!this.f83137c.replace(element, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    public int P3(@tb.a Object element, int occurrences) {
        int i10;
        int iMax;
        if (occurrences == 0) {
            return o4(element);
        }
        a3.d(occurrences, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) a8.p0(this.f83137c, element);
        if (atomicInteger == null) {
            return 0;
        }
        do {
            i10 = atomicInteger.get();
            if (i10 == 0) {
                return 0;
            }
            iMax = Math.max(0, i10 - occurrences);
        } while (!atomicInteger.compareAndSet(i10, iMax));
        if (iMax == 0) {
            this.f83137c.remove(element, atomicInteger);
        }
        return i10;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    public boolean U1(E element, int expectedOldCount, int newCount) {
        element.getClass();
        a3.b(expectedOldCount, "oldCount");
        a3.b(newCount, "newCount");
        AtomicInteger atomicInteger = (AtomicInteger) a8.p0(this.f83137c, element);
        if (atomicInteger == null) {
            if (expectedOldCount != 0) {
                return false;
            }
            return newCount == 0 || this.f83137c.putIfAbsent(element, new AtomicInteger(newCount)) == null;
        }
        int i10 = atomicInteger.get();
        if (i10 == expectedOldCount) {
            if (i10 == 0) {
                if (newCount == 0) {
                    this.f83137c.remove(element, atomicInteger);
                    return true;
                }
                AtomicInteger atomicInteger2 = new AtomicInteger(newCount);
                return this.f83137c.putIfAbsent(element, atomicInteger2) == null || this.f83137c.replace(element, atomicInteger, atomicInteger2);
            }
            if (atomicInteger.compareAndSet(i10, newCount)) {
                if (newCount == 0) {
                    this.f83137c.remove(element, atomicInteger);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.i
    Set<E> b() {
        return new a(this, this.f83137c.keySet());
    }

    @Override // com.google.common.collect.i
    @Deprecated
    public Set<p8.a<E>> c() {
        return new d(this, null);
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f83137c.clear();
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    public /* bridge */ /* synthetic */ boolean contains(@tb.a Object element) {
        return super.contains(element);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    public /* bridge */ /* synthetic */ Set d() {
        return super.d();
    }

    @Override // com.google.common.collect.i
    int e() {
        return this.f83137c.size();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.i
    Iterator<E> f() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.i
    Iterator<p8.a<E>> i() {
        return new c(this, new b());
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f83137c.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.p8
    public Iterator<E> iterator() {
        return q8.n(this);
    }

    @Override // com.google.common.collect.p8
    public int o4(@tb.a Object element) {
        AtomicInteger atomicInteger = (AtomicInteger) a8.p0(this.f83137c, element);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    @y5.a
    public boolean q(@tb.a Object element, int occurrences) {
        int i10;
        int i11;
        if (occurrences == 0) {
            return true;
        }
        a3.d(occurrences, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) a8.p0(this.f83137c, element);
        if (atomicInteger == null) {
            return false;
        }
        do {
            i10 = atomicInteger.get();
            if (i10 < occurrences) {
                return false;
            }
            i11 = i10 - occurrences;
        } while (!atomicInteger.compareAndSet(i10, i11));
        if (i11 == 0) {
            this.f83137c.remove(element, atomicInteger);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    public int size() {
        Iterator<AtomicInteger> it = this.f83137c.values().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            j10 += (long) it.next().get();
        }
        return com.google.common.primitives.l.A(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return ((ArrayList) s()).toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) ((ArrayList) s()).toArray(tArr);
    }
}