package com.google.common.collect;

import com.google.common.collect.p8;
import com.google.common.collect.q8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: EnumMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.d
@com.google.common.annotations.b(emulated = true)
public final class f4<E extends Enum<E>> extends i<E> implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @com.google.common.annotations.c
    private static final long f82577h = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Class<E> f82578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient E[] f82579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int[] f82580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int f82581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient long f82582g;

    /* JADX INFO: compiled from: EnumMultiset.java */
    class a extends f4<E>.c<E> {
        a() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.f4.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public E a(int i10) {
            return (E) f4.this.f82579d[i10];
        }
    }

    /* JADX INFO: compiled from: EnumMultiset.java */
    class b extends f4<E>.c<p8.a<E>> {

        /* JADX INFO: compiled from: EnumMultiset.java */
        class a extends q8.f<E> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f82585a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f82586b;

            a(final b this$1, final int val$index) {
                this.f82585a = val$index;
                this.f82586b = this$1;
            }

            @Override // com.google.common.collect.p8.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public E a() {
                return (E) f4.this.f82579d[this.f82585a];
            }

            @Override // com.google.common.collect.p8.a
            public int getCount() {
                return f4.this.f82580e[this.f82585a];
            }
        }

        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.f4.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p8.a<E> a(final int index) {
            return new a(this, index);
        }
    }

    /* JADX INFO: compiled from: EnumMultiset.java */
    abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f82587a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f82588b = -1;

        c() {
        }

        abstract T a(int index);

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.f82587a < f4.this.f82579d.length) {
                int[] iArr = f4.this.f82580e;
                int i10 = this.f82587a;
                if (iArr[i10] > 0) {
                    return true;
                }
                this.f82587a = i10 + 1;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tA = a(this.f82587a);
            int i10 = this.f82587a;
            this.f82588b = i10;
            this.f82587a = i10 + 1;
            return tA;
        }

        @Override // java.util.Iterator
        public void remove() {
            a3.e(this.f82588b >= 0);
            if (f4.this.f82580e[this.f82588b] > 0) {
                f4.m(f4.this);
                f4.n(f4.this, r0.f82580e[this.f82588b]);
                f4.this.f82580e[this.f82588b] = 0;
            }
            this.f82588b = -1;
        }
    }

    private f4(Class<E> type) {
        this.f82578c = type;
        com.google.common.base.j0.d(type.isEnum());
        E[] enumConstants = type.getEnumConstants();
        this.f82579d = enumConstants;
        this.f82580e = new int[enumConstants.length];
    }

    @com.google.common.annotations.c
    private void E(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.f82578c);
        w9.k(this, stream);
    }

    static /* synthetic */ int m(f4 f4Var) {
        int i10 = f4Var.f82581f;
        f4Var.f82581f = i10 - 1;
        return i10;
    }

    static /* synthetic */ long n(f4 f4Var, long j10) {
        long j11 = f4Var.f82582g - j10;
        f4Var.f82582g = j11;
        return j11;
    }

    private void q(Object element) {
        element.getClass();
        if (x(element)) {
            return;
        }
        throw new ClassCastException("Expected an " + this.f82578c + " but got " + element);
    }

    public static <E extends Enum<E>> f4<E> s(Class<E> type) {
        return new f4<>(type);
    }

    public static <E extends Enum<E>> f4<E> t(Iterable<E> elements) {
        Iterator<E> it = elements.iterator();
        com.google.common.base.j0.e(it.hasNext(), "EnumMultiset constructor passed empty Iterable");
        f4<E> f4Var = new f4<>(it.next().getDeclaringClass());
        n7.a(f4Var, elements);
        return f4Var;
    }

    public static <E extends Enum<E>> f4<E> w(Iterable<E> elements, Class<E> type) {
        f4<E> f4Var = new f4<>(type);
        n7.a(f4Var, elements);
        return f4Var;
    }

    private boolean x(@tb.a Object o10) {
        if (o10 instanceof Enum) {
            Enum r52 = (Enum) o10;
            int iOrdinal = r52.ordinal();
            E[] eArr = this.f82579d;
            if (iOrdinal < eArr.length && eArr[iOrdinal] == r52) {
                return true;
            }
        }
        return false;
    }

    @com.google.common.annotations.c
    private void z(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Object object = stream.readObject();
        Objects.requireNonNull(object);
        Class<E> cls = (Class) object;
        this.f82578c = cls;
        E[] enumConstants = cls.getEnumConstants();
        this.f82579d = enumConstants;
        this.f82580e = new int[enumConstants.length];
        w9.g(this, stream, stream.readInt());
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int P2(E element, int count) {
        q(element);
        a3.b(count, "count");
        int iOrdinal = element.ordinal();
        int[] iArr = this.f82580e;
        int i10 = iArr[iOrdinal];
        iArr[iOrdinal] = count;
        this.f82582g += (long) (count - i10);
        if (i10 == 0 && count > 0) {
            this.f82581f++;
            return i10;
        }
        if (i10 > 0 && count == 0) {
            this.f82581f--;
        }
        return i10;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    public int P3(@tb.a Object element, int occurrences) {
        if (element == null || !x(element)) {
            return 0;
        }
        Enum r12 = (Enum) element;
        a3.b(occurrences, "occurrences");
        if (occurrences == 0) {
            return o4(element);
        }
        int iOrdinal = r12.ordinal();
        int[] iArr = this.f82580e;
        int i10 = iArr[iOrdinal];
        if (i10 == 0) {
            return 0;
        }
        if (i10 > occurrences) {
            iArr[iOrdinal] = i10 - occurrences;
            this.f82582g -= (long) occurrences;
            return i10;
        }
        iArr[iOrdinal] = 0;
        this.f82581f--;
        this.f82582g -= (long) i10;
        return i10;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    public boolean U1(@a9 Object element, int oldCount, int newCount) {
        return q8.w(this, element, oldCount, newCount);
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Arrays.fill(this.f82580e, 0);
        this.f82582g = 0L;
        this.f82581f = 0;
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
        return this.f82581f;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.i
    Iterator<E> f() {
        return new a();
    }

    @Override // com.google.common.collect.i
    Iterator<p8.a<E>> i() {
        return new b();
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.p8
    public Iterator<E> iterator() {
        return q8.n(this);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public int F1(E element, int occurrences) {
        q(element);
        a3.b(occurrences, "occurrences");
        if (occurrences == 0) {
            return o4(element);
        }
        int iOrdinal = element.ordinal();
        int i10 = this.f82580e[iOrdinal];
        long j10 = occurrences;
        long j11 = ((long) i10) + j10;
        com.google.common.base.j0.p(j11 <= 2147483647L, "too many occurrences: %s", j11);
        this.f82580e[iOrdinal] = (int) j11;
        if (i10 == 0) {
            this.f82581f++;
        }
        this.f82582g += j10;
        return i10;
    }

    @Override // com.google.common.collect.p8
    public int o4(@tb.a Object element) {
        if (element == null || !x(element)) {
            return 0;
        }
        return this.f82580e[((Enum) element).ordinal()];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    public int size() {
        return com.google.common.primitives.l.A(this.f82582g);
    }
}