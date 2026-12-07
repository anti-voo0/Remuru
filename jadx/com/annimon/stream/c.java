package com.annimon.stream;

import com.annimon.stream.function.q;
import com.annimon.stream.function.s1;
import com.annimon.stream.function.t1;
import com.annimon.stream.function.u1;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: ComparatorCompat.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c<T> implements Comparator<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c<Comparable<Object>> f72996b = new c<>(new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c<Comparable<Object>> f72997c = new c<>(Collections.reverseOrder());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparator<? super T> f72998a;

    /* JADX INFO: compiled from: ComparatorCompat.java */
    static class a implements Comparator<Comparable<Object>> {
        a() {
        }

        public int a(Comparable<Object> comparable, Comparable<Object> comparable2) {
            return comparable.compareTo(comparable2);
        }

        @Override // java.util.Comparator
        public int compare(Comparable<Object> comparable, Comparable<Object> comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: compiled from: ComparatorCompat.java */
    static class b implements Comparator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f72999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Comparator f73000b;

        b(Comparator comparator, Comparator comparator2) {
            this.f72999a = comparator;
            this.f73000b = comparator2;
        }

        @Override // java.util.Comparator
        public int compare(T t10, T t11) {
            int iCompare = this.f72999a.compare(t10, t11);
            return iCompare != 0 ? iCompare : this.f73000b.compare(t10, t11);
        }
    }

    /* JADX INFO: renamed from: com.annimon.stream.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ComparatorCompat.java */
    static class C0734c implements Comparator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f73001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Comparator f73002b;

        C0734c(q qVar, Comparator comparator) {
            this.f73001a = qVar;
            this.f73002b = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public int compare(T t10, T t11) {
            return this.f73002b.compare(this.f73001a.apply(t10), this.f73001a.apply(t11));
        }
    }

    /* JADX INFO: compiled from: ComparatorCompat.java */
    static class d implements Comparator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f73003a;

        d(q qVar) {
            this.f73003a = qVar;
        }

        @Override // java.util.Comparator
        public int compare(T t10, T t11) {
            return ((Comparable) this.f73003a.apply(t10)).compareTo((Comparable) this.f73003a.apply(t11));
        }
    }

    /* JADX INFO: compiled from: ComparatorCompat.java */
    static class e implements Comparator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t1 f73004a;

        e(t1 t1Var) {
            this.f73004a = t1Var;
        }

        @Override // java.util.Comparator
        public int compare(T t10, T t11) {
            return com.annimon.stream.i.b(this.f73004a.applyAsInt(t10), this.f73004a.applyAsInt(t11));
        }
    }

    /* JADX INFO: compiled from: ComparatorCompat.java */
    static class f implements Comparator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u1 f73005a;

        f(u1 u1Var) {
            this.f73005a = u1Var;
        }

        @Override // java.util.Comparator
        public int compare(T t10, T t11) {
            return com.annimon.stream.i.c(this.f73005a.a(t10), this.f73005a.a(t11));
        }
    }

    /* JADX INFO: compiled from: ComparatorCompat.java */
    static class g implements Comparator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s1 f73006a;

        g(s1 s1Var) {
            this.f73006a = s1Var;
        }

        @Override // java.util.Comparator
        public int compare(T t10, T t11) {
            return Double.compare(this.f73006a.a(t10), this.f73006a.a(t11));
        }
    }

    /* JADX INFO: compiled from: ComparatorCompat.java */
    static class h implements Comparator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f73007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Comparator f73008b;

        h(boolean z10, Comparator comparator) {
            this.f73007a = z10;
            this.f73008b = comparator;
        }

        @Override // java.util.Comparator
        public int compare(T t10, T t11) {
            if (t10 == null) {
                if (t11 == null) {
                    return 0;
                }
                return this.f73007a ? -1 : 1;
            }
            if (t11 == null) {
                return this.f73007a ? 1 : -1;
            }
            Comparator comparator = this.f73008b;
            if (comparator == null) {
                return 0;
            }
            return comparator.compare(t10, t11);
        }
    }

    /* JADX INFO: compiled from: ComparatorCompat.java */
    class i implements Comparator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f73009a;

        i(Comparator comparator) {
            this.f73009a = comparator;
        }

        @Override // java.util.Comparator
        public int compare(T t10, T t11) {
            int iCompare = c.this.f72998a.compare(t10, t11);
            return iCompare != 0 ? iCompare : this.f73009a.compare(t10, t11);
        }
    }

    public c(Comparator<? super T> comparator) {
        this.f72998a = comparator;
    }

    public static <T> c<T> A() {
        return y(true, null);
    }

    public static <T> c<T> C(Comparator<? super T> comparator) {
        return y(true, comparator);
    }

    public static <T> c<T> D() {
        return y(false, null);
    }

    public static <T> c<T> H(Comparator<? super T> comparator) {
        return y(false, comparator);
    }

    public static <T extends Comparable<? super T>> c<T> K() {
        return (c<T>) f72997c;
    }

    public static <T> Comparator<T> N(Comparator<T> comparator) {
        return Collections.reverseOrder(comparator);
    }

    public static <T> Comparator<T> V(Comparator<? super T> comparator, Comparator<? super T> comparator2) {
        comparator.getClass();
        comparator2.getClass();
        return new b(comparator, comparator2);
    }

    public static <T> c<T> d(Comparator<T> comparator) {
        return new c<>(comparator);
    }

    public static <T, U extends Comparable<? super U>> c<T> h(q<? super T, ? extends U> qVar) {
        qVar.getClass();
        return new c<>(new d(qVar));
    }

    public static <T, U> c<T> k(q<? super T, ? extends U> qVar, Comparator<? super U> comparator) {
        qVar.getClass();
        comparator.getClass();
        return new c<>(new C0734c(qVar, comparator));
    }

    public static <T> c<T> p(s1<? super T> s1Var) {
        s1Var.getClass();
        return new c<>(new g(s1Var));
    }

    public static <T> c<T> r(t1<? super T> t1Var) {
        t1Var.getClass();
        return new c<>(new e(t1Var));
    }

    public static <T> c<T> u(u1<? super T> u1Var) {
        u1Var.getClass();
        return new c<>(new f(u1Var));
    }

    public static <T extends Comparable<? super T>> c<T> v() {
        return (c<T>) f72996b;
    }

    private static <T> c<T> y(boolean z10, Comparator<? super T> comparator) {
        return new c<>(new h(z10, comparator));
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public c<T> reversed() {
        return new c<>(Collections.reverseOrder(this.f72998a));
    }

    public <U extends Comparable<? super U>> c<T> P(q<? super T, ? extends U> qVar) {
        return thenComparing(h(qVar));
    }

    public <U> c<T> Q(q<? super T, ? extends U> qVar, Comparator<? super U> comparator) {
        return thenComparing(k(qVar, comparator));
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public c<T> thenComparing(Comparator<? super T> comparator) {
        comparator.getClass();
        return new c<>(new i(comparator));
    }

    public c<T> W(s1<? super T> s1Var) {
        return thenComparing(p(s1Var));
    }

    public c<T> Z(t1<? super T> t1Var) {
        return thenComparing(r(t1Var));
    }

    public c<T> a0(u1<? super T> u1Var) {
        return thenComparing(u(u1Var));
    }

    @Override // java.util.Comparator
    public int compare(T t10, T t11) {
        return this.f72998a.compare(t10, t11);
    }

    public Comparator<T> g() {
        return this.f72998a;
    }
}