package com.google.common.collect;

import com.google.common.collect.p8;
import com.google.common.collect.q8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: TreeMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public final class ib<E> extends o<E> implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final long f82700h = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient g<f<E>> f82701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient u5<E> f82702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient f<E> f82703g;

    /* JADX INFO: compiled from: TreeMultiset.java */
    class a extends q8.f<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f82704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ib f82705b;

        a(final ib this$0, final f val$baseEntry) {
            this.f82704a = val$baseEntry;
            this.f82705b = this$0;
        }

        @Override // com.google.common.collect.p8.a
        @a9
        public E a() {
            return (E) this.f82704a.x();
        }

        @Override // com.google.common.collect.p8.a
        public int getCount() {
            int iW = this.f82704a.w();
            return iW == 0 ? this.f82705b.o4(a()) : iW;
        }
    }

    /* JADX INFO: compiled from: TreeMultiset.java */
    class b implements Iterator<p8.a<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        f<E> f82706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        p8.a<E> f82707b;

        b() {
            this.f82706a = ib.this.M();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public p8.a<E> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            ib ibVar = ib.this;
            f<E> fVar = this.f82706a;
            Objects.requireNonNull(fVar);
            p8.a<E> aVarQ = ib.q(ibVar, fVar);
            this.f82707b = aVarQ;
            if (f.l(this.f82706a) == ib.this.f82703g) {
                this.f82706a = null;
                return aVarQ;
            }
            this.f82706a = f.l(this.f82706a);
            return aVarQ;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f82706a == null) {
                return false;
            }
            if (!ib.this.f82702f.p(this.f82706a.x())) {
                return true;
            }
            this.f82706a = null;
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.base.j0.h0(this.f82707b != null, "no calls to next() since the last call to remove()");
            ib.this.P2(this.f82707b.a(), 0);
            this.f82707b = null;
        }
    }

    /* JADX INFO: compiled from: TreeMultiset.java */
    class c implements Iterator<p8.a<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        f<E> f82709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        p8.a<E> f82710b = null;

        c() {
            this.f82709a = ib.this.O();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public p8.a<E> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Objects.requireNonNull(this.f82709a);
            p8.a<E> aVarQ = ib.q(ib.this, this.f82709a);
            this.f82710b = aVarQ;
            if (f.c(this.f82709a) == ib.this.f82703g) {
                this.f82709a = null;
                return aVarQ;
            }
            this.f82709a = f.c(this.f82709a);
            return aVarQ;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f82709a == null) {
                return false;
            }
            if (!ib.this.f82702f.q(this.f82709a.x())) {
                return true;
            }
            this.f82709a = null;
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.base.j0.h0(this.f82710b != null, "no calls to next() since the last call to remove()");
            ib.this.P2(this.f82710b.a(), 0);
            this.f82710b = null;
        }
    }

    /* JADX INFO: compiled from: TreeMultiset.java */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f82712a;

        static {
            int[] iArr = new int[x.values().length];
            f82712a = iArr;
            try {
                iArr[x.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82712a[x.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TreeMultiset.java */
    private static abstract class e {
        public static final e SIZE = new a("SIZE", 0);
        public static final e DISTINCT = new b("DISTINCT", 1);
        private static final /* synthetic */ e[] $VALUES = a();

        /* JADX INFO: compiled from: TreeMultiset.java */
        enum a extends e {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.collect.ib.e
            int b(f<?> node) {
                return ((f) node).f82714b;
            }

            @Override // com.google.common.collect.ib.e
            long c(@tb.a f<?> root) {
                if (root == null) {
                    return 0L;
                }
                return ((f) root).f82716d;
            }
        }

        /* JADX INFO: compiled from: TreeMultiset.java */
        enum b extends e {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.collect.ib.e
            int b(f<?> node) {
                return 1;
            }

            @Override // com.google.common.collect.ib.e
            long c(@tb.a f<?> root) {
                if (root == null) {
                    return 0L;
                }
                return ((f) root).f82715c;
            }
        }

        private e(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ e[] a() {
            return new e[]{SIZE, DISTINCT};
        }

        public static e valueOf(String name) {
            return (e) Enum.valueOf(e.class, name);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }

        abstract int b(f<?> node);

        abstract long c(@tb.a f<?> root);

        e(String str, int i10, a aVar) {
        }
    }

    /* JADX INFO: compiled from: TreeMultiset.java */
    private static final class g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        private T f82722a;

        private g() {
        }

        public void a(@tb.a T expected, @tb.a T newValue) {
            if (this.f82722a != expected) {
                throw new ConcurrentModificationException();
            }
            this.f82722a = newValue;
        }

        void b() {
            this.f82722a = null;
        }

        @tb.a
        public T c() {
            return this.f82722a;
        }

        g(a aVar) {
        }
    }

    ib(g<f<E>> rootReference, u5<E> range, f<E> endLink) {
        super(range.b());
        this.f82701e = rootReference;
        this.f82702f = range;
        this.f82703g = endLink;
    }

    private long B(e eVar, @tb.a f<E> fVar) {
        long jC;
        long jB;
        if (fVar == null) {
            return 0L;
        }
        int iCompare = this.f83085c.compare(this.f82702f.g(), fVar.x());
        if (iCompare < 0) {
            return B(eVar, ((f) fVar).f82718f);
        }
        if (iCompare == 0) {
            int i10 = d.f82712a[this.f82702f.f().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    return eVar.c(((f) fVar).f82718f);
                }
                throw new AssertionError();
            }
            jC = eVar.b(fVar);
            jB = eVar.c(((f) fVar).f82718f);
        } else {
            jC = eVar.c(((f) fVar).f82718f) + ((long) eVar.b(fVar));
            jB = B(eVar, ((f) fVar).f82719g);
        }
        return jC + jB;
    }

    private long E(e aggr) {
        f<E> fVarC = this.f82701e.c();
        long jC = aggr.c(fVarC);
        if (this.f82702f.j()) {
            jC -= B(aggr, fVarC);
        }
        return this.f82702f.k() ? jC - z(aggr, fVarC) : jC;
    }

    public static <E extends Comparable> ib<E> F() {
        return new ib<>(s8.f83305e);
    }

    public static <E extends Comparable> ib<E> G(Iterable<? extends E> elements) {
        ib<E> ibVarF = F();
        n7.a(ibVarF, elements);
        return ibVarF;
    }

    public static <E> ib<E> I(@tb.a Comparator<? super E> comparator) {
        return comparator == null ? new ib<>(s8.f83305e) : new ib<>(comparator);
    }

    static int J(@tb.a f<?> node) {
        if (node == null) {
            return 0;
        }
        return ((f) node).f82715c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tb.a
    public f<E> M() {
        f<E> fVarL;
        f<E> fVarC = this.f82701e.c();
        if (fVarC == null) {
            return null;
        }
        if (this.f82702f.j()) {
            E eG = this.f82702f.g();
            fVarL = fVarC.s(this.f83085c, eG);
            if (fVarL == null) {
                return null;
            }
            if (this.f82702f.f() == x.OPEN && this.f83085c.compare(eG, fVarL.x()) == 0) {
                fVarL = f.l(fVarL);
            }
        } else {
            fVarL = f.l(this.f82703g);
        }
        if (fVarL == this.f82703g || !this.f82702f.c(fVarL.x())) {
            return null;
        }
        return fVarL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tb.a
    public f<E> O() {
        f<E> fVarC;
        f<E> fVarC2 = this.f82701e.c();
        if (fVarC2 == null) {
            return null;
        }
        if (this.f82702f.k()) {
            E eI = this.f82702f.i();
            fVarC = fVarC2.v(this.f83085c, eI);
            if (fVarC == null) {
                return null;
            }
            if (this.f82702f.h() == x.OPEN && this.f83085c.compare(eI, fVarC.x()) == 0) {
                fVarC = f.c(fVarC);
            }
        } else {
            fVarC = f.c(this.f82703g);
        }
        if (fVarC == this.f82703g || !this.f82702f.c(fVarC.x())) {
            return null;
        }
        return fVarC;
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void Q(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Object object = stream.readObject();
        Objects.requireNonNull(object);
        Comparator comparator = (Comparator) object;
        w9.a(o.class, "comparator").b(this, comparator);
        w9.a(ib.class, "range").b(this, u5.a(comparator));
        w9.a(ib.class, "rootReference").b(this, new g());
        f fVar = new f();
        w9.a(ib.class, "header").b(this, fVar);
        fVar.f82721i = fVar;
        fVar.f82720h = fVar;
        w9.g(this, stream, stream.readInt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void S(f<T> a10, f<T> b10) {
        ((f) a10).f82721i = b10;
        ((f) b10).f82720h = a10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void T(f<T> a10, f<T> b10, f<T> c10) {
        S(a10, b10);
        ((f) b10).f82721i = c10;
        ((f) c10).f82720h = b10;
    }

    private p8.a<E> U(final f<E> baseEntry) {
        return new a(this, baseEntry);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void X(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(super.d().comparator());
        w9.k(this, stream);
    }

    static p8.a q(ib ibVar, f fVar) {
        ibVar.getClass();
        return new a(ibVar, fVar);
    }

    private long z(e eVar, @tb.a f<E> fVar) {
        long jC;
        long jZ;
        if (fVar == null) {
            return 0L;
        }
        int iCompare = this.f83085c.compare(this.f82702f.i(), fVar.x());
        if (iCompare > 0) {
            return z(eVar, ((f) fVar).f82719g);
        }
        if (iCompare == 0) {
            int i10 = d.f82712a[this.f82702f.h().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    return eVar.c(((f) fVar).f82719g);
                }
                throw new AssertionError();
            }
            jC = eVar.b(fVar);
            jZ = eVar.c(((f) fVar).f82719g);
        } else {
            jC = eVar.c(((f) fVar).f82719g) + ((long) eVar.b(fVar));
            jZ = z(eVar, ((f) fVar).f82718f);
        }
        return jC + jZ;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    public int F1(@a9 E element, int occurrences) {
        a3.b(occurrences, "occurrences");
        if (occurrences == 0) {
            return o4(element);
        }
        com.google.common.base.j0.d(this.f82702f.c(element));
        f<E> fVarC = this.f82701e.c();
        if (fVarC != null) {
            int[] iArr = new int[1];
            this.f82701e.a(fVarC, fVarC.o(this.f83085c, element, occurrences, iArr));
            return iArr[0];
        }
        this.f83085c.compare(element, element);
        f<E> fVar = new f<>(element, occurrences);
        f<E> fVar2 = this.f82703g;
        T(fVar2, fVar, fVar2);
        this.f82701e.a(fVarC, fVar);
        return 0;
    }

    @Override // com.google.common.collect.o, com.google.common.collect.fa
    public /* bridge */ /* synthetic */ fa K1() {
        return super.K1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.o, com.google.common.collect.fa
    public /* bridge */ /* synthetic */ fa N3(@a9 Object fromElement, x fromBoundType, @a9 Object toElement, x toBoundType) {
        return super.N3(fromElement, fromBoundType, toElement, toBoundType);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    public int P2(@a9 E element, int count) {
        a3.b(count, "count");
        if (!this.f82702f.c(element)) {
            com.google.common.base.j0.d(count == 0);
            return 0;
        }
        f<E> fVarC = this.f82701e.c();
        if (fVarC == null) {
            if (count > 0) {
                F1(element, count);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.f82701e.a(fVarC, fVarC.K(this.f83085c, element, count, iArr));
        return iArr[0];
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    public int P3(@tb.a Object element, int occurrences) {
        a3.b(occurrences, "occurrences");
        if (occurrences == 0) {
            return o4(element);
        }
        f<E> fVarC = this.f82701e.c();
        int[] iArr = new int[1];
        try {
            if (this.f82702f.c(element) && fVarC != null) {
                this.f82701e.a(fVarC, fVarC.E(this.f83085c, element, occurrences, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    @y5.a
    public boolean U1(@a9 E element, int oldCount, int newCount) {
        a3.b(newCount, "newCount");
        a3.b(oldCount, "oldCount");
        com.google.common.base.j0.d(this.f82702f.c(element));
        f<E> fVarC = this.f82701e.c();
        if (fVarC != null) {
            int[] iArr = new int[1];
            this.f82701e.a(fVarC, fVarC.J(this.f83085c, element, oldCount, newCount, iArr));
            return iArr[0] == oldCount;
        }
        if (oldCount != 0) {
            return false;
        }
        if (newCount > 0) {
            F1(element, newCount);
        }
        return true;
    }

    @Override // com.google.common.collect.fa
    public fa<E> a2(@a9 E upperBound, x boundType) {
        return new ib(this.f82701e, this.f82702f.l(u5.r(this.f83085c, upperBound, boundType)), this.f82703g);
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.f82702f.j() || this.f82702f.k()) {
            o7.g(new b());
            return;
        }
        f<E> fVarL = f.l(this.f82703g);
        while (true) {
            f<E> fVar = this.f82703g;
            if (fVarL == fVar) {
                S(fVar, fVar);
                this.f82701e.b();
                return;
            }
            f<E> fVarL2 = f.l(fVarL);
            ((f) fVarL).f82714b = 0;
            ((f) fVarL).f82718f = null;
            ((f) fVarL).f82719g = null;
            ((f) fVarL).f82720h = null;
            ((f) fVarL).f82721i = null;
            fVarL = fVarL2;
        }
    }

    @Override // com.google.common.collect.o, com.google.common.collect.fa, com.google.common.collect.ba
    public Comparator comparator() {
        return this.f83085c;
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    public /* bridge */ /* synthetic */ boolean contains(@tb.a Object element) {
        return super.contains(element);
    }

    @Override // com.google.common.collect.o, com.google.common.collect.i, com.google.common.collect.p8
    public /* bridge */ /* synthetic */ NavigableSet d() {
        return super.d();
    }

    @Override // com.google.common.collect.i
    int e() {
        return com.google.common.primitives.l.A(E(e.DISTINCT));
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.i
    Iterator<E> f() {
        return new q8.e(new b());
    }

    @Override // com.google.common.collect.o, com.google.common.collect.fa
    @tb.a
    public /* bridge */ /* synthetic */ p8.a firstEntry() {
        return super.firstEntry();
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

    @Override // com.google.common.collect.o, com.google.common.collect.fa
    @tb.a
    public /* bridge */ /* synthetic */ p8.a lastEntry() {
        return super.lastEntry();
    }

    @Override // com.google.common.collect.o
    Iterator<p8.a<E>> m() {
        return new c();
    }

    @Override // com.google.common.collect.p8
    public int o4(@tb.a Object element) {
        try {
            f<E> fVarC = this.f82701e.c();
            if (this.f82702f.c(element) && fVarC != null) {
                return fVarC.t(this.f83085c, element);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.o, com.google.common.collect.fa
    @tb.a
    public /* bridge */ /* synthetic */ p8.a pollFirstEntry() {
        return super.pollFirstEntry();
    }

    @Override // com.google.common.collect.o, com.google.common.collect.fa
    @tb.a
    public /* bridge */ /* synthetic */ p8.a pollLastEntry() {
        return super.pollLastEntry();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    public int size() {
        return com.google.common.primitives.l.A(E(e.SIZE));
    }

    @Override // com.google.common.collect.fa
    public fa<E> t4(@a9 E lowerBound, x boundType) {
        return new ib(this.f82701e, this.f82702f.l(u5.d(this.f83085c, lowerBound, boundType)), this.f82703g);
    }

    ib(Comparator<? super E> comparator) {
        super(comparator);
        this.f82702f = u5.a(comparator);
        f<E> fVar = new f<>();
        this.f82703g = fVar;
        S(fVar, fVar);
        this.f82701e = new g<>();
    }

    /* JADX INFO: compiled from: TreeMultiset.java */
    private static final class f<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        private final E f82713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f82714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f82715c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f82716d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f82717e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.a
        private f<E> f82718f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @tb.a
        private f<E> f82719g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @tb.a
        private f<E> f82720h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @tb.a
        private f<E> f82721i;

        f(@a9 E elem, int elemCount) {
            com.google.common.base.j0.d(elemCount > 0);
            this.f82713a = elem;
            this.f82714b = elemCount;
            this.f82716d = elemCount;
            this.f82715c = 1;
            this.f82717e = 1;
            this.f82718f = null;
            this.f82719g = null;
        }

        private f<E> A() {
            int iR = r();
            if (iR == -2) {
                Objects.requireNonNull(this.f82719g);
                if (this.f82719g.r() > 0) {
                    this.f82719g = this.f82719g.I();
                }
                return H();
            }
            if (iR != 2) {
                C();
                return this;
            }
            Objects.requireNonNull(this.f82718f);
            if (this.f82718f.r() < 0) {
                this.f82718f = this.f82718f.H();
            }
            return I();
        }

        private void B() {
            D();
            C();
        }

        private void C() {
            f<E> fVar = this.f82718f;
            int i10 = fVar == null ? 0 : fVar.f82717e;
            f<E> fVar2 = this.f82719g;
            this.f82717e = Math.max(i10, fVar2 != null ? fVar2.f82717e : 0) + 1;
        }

        private void D() {
            this.f82715c = ib.J(this.f82718f) + 1 + ib.J(this.f82719g);
            this.f82716d = ((long) this.f82714b) + M(this.f82718f) + M(this.f82719g);
        }

        @tb.a
        private f<E> F(f<E> node) {
            f<E> fVar = this.f82719g;
            if (fVar == null) {
                return this.f82718f;
            }
            this.f82719g = fVar.F(node);
            this.f82715c--;
            this.f82716d -= (long) node.f82714b;
            return A();
        }

        @tb.a
        private f<E> G(f<E> node) {
            f<E> fVar = this.f82718f;
            if (fVar == null) {
                return this.f82719g;
            }
            this.f82718f = fVar.G(node);
            this.f82715c--;
            this.f82716d -= (long) node.f82714b;
            return A();
        }

        private f<E> H() {
            com.google.common.base.j0.g0(this.f82719g != null);
            f<E> fVar = this.f82719g;
            this.f82719g = fVar.f82718f;
            fVar.f82718f = this;
            fVar.f82716d = this.f82716d;
            fVar.f82715c = this.f82715c;
            B();
            fVar.C();
            return fVar;
        }

        private f<E> I() {
            com.google.common.base.j0.g0(this.f82718f != null);
            f<E> fVar = this.f82718f;
            this.f82718f = fVar.f82719g;
            fVar.f82719g = this;
            fVar.f82716d = this.f82716d;
            fVar.f82715c = this.f82715c;
            B();
            fVar.C();
            return fVar;
        }

        private f<E> L() {
            f<E> fVar = this.f82721i;
            Objects.requireNonNull(fVar);
            return fVar;
        }

        private static long M(@tb.a f<?> node) {
            if (node == null) {
                return 0L;
            }
            return ((f) node).f82716d;
        }

        static f c(f fVar) {
            f<E> fVar2 = fVar.f82720h;
            Objects.requireNonNull(fVar2);
            return fVar2;
        }

        static f l(f fVar) {
            f<E> fVar2 = fVar.f82721i;
            Objects.requireNonNull(fVar2);
            return fVar2;
        }

        private f<E> p(@a9 E e10, int count) {
            this.f82718f = new f<>(e10, count);
            f<E> fVar = this.f82720h;
            Objects.requireNonNull(fVar);
            ib.T(fVar, this.f82718f, this);
            this.f82717e = Math.max(2, this.f82717e);
            this.f82715c++;
            this.f82716d += (long) count;
            return this;
        }

        private f<E> q(@a9 E e10, int count) {
            f<E> fVar = new f<>(e10, count);
            this.f82719g = fVar;
            f<E> fVar2 = this.f82721i;
            Objects.requireNonNull(fVar2);
            ib.T(this, fVar, fVar2);
            this.f82717e = Math.max(2, this.f82717e);
            this.f82715c++;
            this.f82716d += (long) count;
            return this;
        }

        private int r() {
            f<E> fVar = this.f82718f;
            int i10 = fVar == null ? 0 : fVar.f82717e;
            f<E> fVar2 = this.f82719g;
            return i10 - (fVar2 != null ? fVar2.f82717e : 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        @tb.a
        public f<E> s(Comparator<? super E> comparator, @a9 E e10) {
            int iCompare = comparator.compare(e10, this.f82713a);
            if (iCompare < 0) {
                f<E> fVar = this.f82718f;
                if (fVar != null) {
                    return (f) com.google.common.base.b0.a(fVar.s(comparator, e10), this);
                }
            } else if (iCompare != 0) {
                f<E> fVar2 = this.f82719g;
                if (fVar2 == null) {
                    return null;
                }
                return fVar2.s(comparator, e10);
            }
            return this;
        }

        @tb.a
        private f<E> u() {
            int i10 = this.f82714b;
            this.f82714b = 0;
            f<E> fVar = this.f82720h;
            Objects.requireNonNull(fVar);
            f<E> fVar2 = this.f82721i;
            Objects.requireNonNull(fVar2);
            ib.S(fVar, fVar2);
            f<E> fVar3 = this.f82718f;
            if (fVar3 == null) {
                return this.f82719g;
            }
            f<E> fVar4 = this.f82719g;
            if (fVar4 == null) {
                return fVar3;
            }
            if (fVar3.f82717e >= fVar4.f82717e) {
                f<E> fVar5 = this.f82720h;
                Objects.requireNonNull(fVar5);
                fVar5.f82718f = this.f82718f.F(fVar5);
                fVar5.f82719g = this.f82719g;
                fVar5.f82715c = this.f82715c - 1;
                fVar5.f82716d = this.f82716d - ((long) i10);
                return fVar5.A();
            }
            f<E> fVar6 = this.f82721i;
            Objects.requireNonNull(fVar6);
            fVar6.f82719g = this.f82719g.G(fVar6);
            fVar6.f82718f = this.f82718f;
            fVar6.f82715c = this.f82715c - 1;
            fVar6.f82716d = this.f82716d - ((long) i10);
            return fVar6.A();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        @tb.a
        public f<E> v(Comparator<? super E> comparator, @a9 E e10) {
            int iCompare = comparator.compare(e10, this.f82713a);
            if (iCompare > 0) {
                f<E> fVar = this.f82719g;
                if (fVar != null) {
                    return (f) com.google.common.base.b0.a(fVar.v(comparator, e10), this);
                }
            } else if (iCompare != 0) {
                f<E> fVar2 = this.f82718f;
                if (fVar2 == null) {
                    return null;
                }
                return fVar2.v(comparator, e10);
            }
            return this;
        }

        private static int y(@tb.a f<?> node) {
            if (node == null) {
                return 0;
            }
            return ((f) node).f82717e;
        }

        private f<E> z() {
            f<E> fVar = this.f82720h;
            Objects.requireNonNull(fVar);
            return fVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @tb.a
        f<E> E(Comparator<? super E> comparator, @a9 E e10, int i10, int[] iArr) {
            int iCompare = comparator.compare(e10, this.f82713a);
            if (iCompare < 0) {
                f<E> fVar = this.f82718f;
                if (fVar == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f82718f = fVar.E(comparator, e10, i10, iArr);
                int i11 = iArr[0];
                if (i11 > 0) {
                    if (i10 >= i11) {
                        this.f82715c--;
                        this.f82716d -= (long) i11;
                    } else {
                        this.f82716d -= (long) i10;
                    }
                }
                return i11 == 0 ? this : A();
            }
            if (iCompare <= 0) {
                int i12 = this.f82714b;
                iArr[0] = i12;
                if (i10 >= i12) {
                    return u();
                }
                this.f82714b = i12 - i10;
                this.f82716d -= (long) i10;
                return this;
            }
            f<E> fVar2 = this.f82719g;
            if (fVar2 == null) {
                iArr[0] = 0;
                return this;
            }
            this.f82719g = fVar2.E(comparator, e10, i10, iArr);
            int i13 = iArr[0];
            if (i13 > 0) {
                if (i10 >= i13) {
                    this.f82715c--;
                    this.f82716d -= (long) i13;
                } else {
                    this.f82716d -= (long) i10;
                }
            }
            return A();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @tb.a
        f<E> J(Comparator<? super E> comparator, @a9 E e10, int i10, int i11, int[] iArr) {
            int iCompare = comparator.compare(e10, this.f82713a);
            if (iCompare < 0) {
                f<E> fVar = this.f82718f;
                if (fVar != null) {
                    this.f82718f = fVar.J(comparator, e10, i10, i11, iArr);
                    int i12 = iArr[0];
                    if (i12 == i10) {
                        if (i11 == 0 && i12 != 0) {
                            this.f82715c--;
                        } else if (i11 > 0 && i12 == 0) {
                            this.f82715c++;
                        }
                        this.f82716d += (long) (i11 - i12);
                    }
                    return A();
                }
                iArr[0] = 0;
                if (i10 == 0 && i11 > 0) {
                    p(e10, i11);
                    return this;
                }
            } else if (iCompare > 0) {
                f<E> fVar2 = this.f82719g;
                if (fVar2 != null) {
                    this.f82719g = fVar2.J(comparator, e10, i10, i11, iArr);
                    int i13 = iArr[0];
                    if (i13 == i10) {
                        if (i11 == 0 && i13 != 0) {
                            this.f82715c--;
                        } else if (i11 > 0 && i13 == 0) {
                            this.f82715c++;
                        }
                        this.f82716d += (long) (i11 - i13);
                    }
                    return A();
                }
                iArr[0] = 0;
                if (i10 == 0 && i11 > 0) {
                    q(e10, i11);
                    return this;
                }
            } else {
                int i14 = this.f82714b;
                iArr[0] = i14;
                if (i10 == i14) {
                    if (i11 == 0) {
                        return u();
                    }
                    this.f82716d += (long) (i11 - i14);
                    this.f82714b = i11;
                }
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @tb.a
        f<E> K(Comparator<? super E> comparator, @a9 E e10, int i10, int[] iArr) {
            int iCompare = comparator.compare(e10, this.f82713a);
            if (iCompare < 0) {
                f<E> fVar = this.f82718f;
                if (fVar != null) {
                    this.f82718f = fVar.K(comparator, e10, i10, iArr);
                    if (i10 == 0 && iArr[0] != 0) {
                        this.f82715c--;
                    } else if (i10 > 0 && iArr[0] == 0) {
                        this.f82715c++;
                    }
                    this.f82716d += (long) (i10 - iArr[0]);
                    return A();
                }
                iArr[0] = 0;
                if (i10 > 0) {
                    p(e10, i10);
                    return this;
                }
            } else {
                if (iCompare <= 0) {
                    int i11 = this.f82714b;
                    iArr[0] = i11;
                    if (i10 == 0) {
                        return u();
                    }
                    this.f82716d += (long) (i10 - i11);
                    this.f82714b = i10;
                    return this;
                }
                f<E> fVar2 = this.f82719g;
                if (fVar2 != null) {
                    this.f82719g = fVar2.K(comparator, e10, i10, iArr);
                    if (i10 == 0 && iArr[0] != 0) {
                        this.f82715c--;
                    } else if (i10 > 0 && iArr[0] == 0) {
                        this.f82715c++;
                    }
                    this.f82716d += (long) (i10 - iArr[0]);
                    return A();
                }
                iArr[0] = 0;
                if (i10 > 0) {
                    q(e10, i10);
                }
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        f<E> o(Comparator<? super E> comparator, @a9 E e10, int i10, int[] iArr) {
            int iCompare = comparator.compare(e10, this.f82713a);
            if (iCompare < 0) {
                f<E> fVar = this.f82718f;
                if (fVar == null) {
                    iArr[0] = 0;
                    p(e10, i10);
                    return this;
                }
                int i11 = fVar.f82717e;
                f<E> fVarO = fVar.o(comparator, e10, i10, iArr);
                this.f82718f = fVarO;
                if (iArr[0] == 0) {
                    this.f82715c++;
                }
                this.f82716d += (long) i10;
                if (fVarO.f82717e != i11) {
                    return A();
                }
            } else {
                if (iCompare <= 0) {
                    int i12 = this.f82714b;
                    iArr[0] = i12;
                    long j10 = i10;
                    com.google.common.base.j0.d(((long) i12) + j10 <= 2147483647L);
                    this.f82714b += i10;
                    this.f82716d += j10;
                    return this;
                }
                f<E> fVar2 = this.f82719g;
                if (fVar2 == null) {
                    iArr[0] = 0;
                    q(e10, i10);
                    return this;
                }
                int i13 = fVar2.f82717e;
                f<E> fVarO2 = fVar2.o(comparator, e10, i10, iArr);
                this.f82719g = fVarO2;
                if (iArr[0] == 0) {
                    this.f82715c++;
                }
                this.f82716d += (long) i10;
                if (fVarO2.f82717e != i13) {
                    return A();
                }
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        int t(Comparator<? super E> comparator, @a9 E e10) {
            int iCompare = comparator.compare(e10, this.f82713a);
            if (iCompare < 0) {
                f<E> fVar = this.f82718f;
                if (fVar == null) {
                    return 0;
                }
                return fVar.t(comparator, e10);
            }
            if (iCompare <= 0) {
                return this.f82714b;
            }
            f<E> fVar2 = this.f82719g;
            if (fVar2 == null) {
                return 0;
            }
            return fVar2.t(comparator, e10);
        }

        public String toString() {
            return new q8.k(this.f82713a, this.f82714b).toString();
        }

        int w() {
            return this.f82714b;
        }

        @a9
        E x() {
            return this.f82713a;
        }

        f() {
            this.f82713a = null;
            this.f82714b = 1;
        }
    }
}